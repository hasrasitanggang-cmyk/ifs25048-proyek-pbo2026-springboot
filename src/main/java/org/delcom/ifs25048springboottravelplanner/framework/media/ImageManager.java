package org.delcom.ifs25048springboottravelplanner.framework.media;

import org.delcom.ifs25048springboottravelplanner.adapter.storage.FileStorage;
import org.delcom.ifs25048springboottravelplanner.domain.entity.Trip;
import org.delcom.ifs25048springboottravelplanner.domain.exception.DomainException;
import org.delcom.ifs25048springboottravelplanner.usecase.TripUseCase;
import org.delcom.ifs25048springboottravelplanner.usecase.UserUseCase;
import java.util.Arrays;
import java.util.Objects;
import java.util.logging.Logger;

/** Coordinates storage with the ownership-checked use cases. Image URLs are served only after a session and ownership check. */
public final class ImageManager {
    private static final Logger LOG = Logger.getLogger(ImageManager.class.getName());
    private final FileStorage storage;
    private final TripUseCase trips;
    private final UserUseCase users;
    public ImageManager(FileStorage storage, TripUseCase trips, UserUseCase users) {
        this.storage = storage; this.trips = trips; this.users = users;
    }
    public String cover(Long actor, Long id) throws DomainException {
        return imageUrl(trips.find(actor,id).coverPath(), "/uploads/trips/" + id);
    }
    public String profile(Long actor) throws DomainException {
        return imageUrl(users.getProfile(actor).photoPath(), "/uploads/profile");
    }
    public synchronized void replaceCover(Long actor, Long id, String name, byte[] data) throws DomainException {
        Trip old = trips.find(actor,id);
        String key = storage.save(name,data);
        try { trips.update(actor,id,withCover(old,key)); }
        catch (DomainException | RuntimeException ex) { cleanup(key); throw ex; }
        cleanup(old.coverPath());
    }
    public synchronized void removeCover(Long actor, Long id) throws DomainException {
        Trip old = trips.find(actor,id);
        trips.update(actor,id,withCover(old,null));
        cleanup(old.coverPath());
    }
    public synchronized void deleteTrip(Long actor, Long id) throws DomainException {
        Trip old = trips.find(actor,id);
        trips.delete(actor,id); cleanup(old.coverPath());
    }
    public synchronized void replaceProfile(Long actor,String name,byte[] data) throws DomainException {
        var old = users.getProfile(actor);
        String key = storage.save(name,data);
        try { users.updateProfile(actor,old.fullName(),key); }
        catch (DomainException | RuntimeException ex) { cleanup(key); throw ex; }
        cleanup(old.photoPath());
    }
    public synchronized void removeProfile(Long actor) throws DomainException {
        var old = users.getProfile(actor);
        users.updateProfile(actor,old.fullName(),null); cleanup(old.photoPath());
    }
    public record ImageContent(String type, byte[] bytes) {
        @Override
        public boolean equals(Object other) {
            return other instanceof ImageContent(var otherType, var otherBytes)
                    && Objects.equals(type, otherType)
                    && Arrays.equals(bytes, otherBytes);
        }

        @Override
        public int hashCode() {
            return 31 * Objects.hashCode(type) + Arrays.hashCode(bytes);
        }

        @Override
        public String toString() {
            // Keep the diagnostic string compact without exposing raw image bytes.
            return "ImageContent[type=" + type + ", bytesHash=" + Arrays.hashCode(bytes) + "]";
        }
    }

    public ImageContent coverContent(Long actor, Long id) throws DomainException {
        return content(trips.find(actor, id).coverPath());
    }
    public ImageContent profileContent(Long actor) throws DomainException {
        return content(users.getProfile(actor).photoPath());
    }
    private String imageUrl(String key, String path) throws DomainException {
        if (key == null || key.isBlank()) return null;
        storage.contentType(key); // validates the opaque image key
        return path + "?v=" + key;
    }
    private ImageContent content(String key) throws DomainException {
        if (key == null || key.isBlank()) return null;
        return new ImageContent(storage.contentType(key), storage.read(key));
    }
    private void cleanup(String key) {
        try { storage.delete(key); }
        catch (DomainException ex) { LOG.warning("Unable to clean up an obsolete image file."); }
    }
    private Trip withCover(Trip t,String key) {
        return new Trip(t.id(),t.userId(),t.destination(),t.startDate(),t.endDate(),t.style(),t.summary(),t.itinerary(),t.estimatedBudget(),t.packingList(),t.tips(),key,t.createdAt(),t.updatedAt());
    }
}
