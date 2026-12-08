package org.delcom.ifs25048springboottravelplanner.framework.media;

import org.delcom.ifs25048springboottravelplanner.domain.entity.Role;
import org.delcom.ifs25048springboottravelplanner.domain.entity.User;
import org.delcom.ifs25048springboottravelplanner.domain.exception.DomainException;
import org.delcom.ifs25048springboottravelplanner.framework.auth.AuthSession;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UploadServletTest {
    private final AuthSession auth = mock(AuthSession.class);
    private final ImageManager images = mock(ImageManager.class);
    private final UploadServlet servlet = new UploadServlet(auth, images);
    private final User user = new User(1L, "alice", "hash", "Alice", Role.USER, null);

    private MockHttpServletResponse get(String path, boolean loggedIn) throws Exception {
        var request = new MockHttpServletRequest("GET", "/uploads" + (path == null ? "" : path));
        request.setPathInfo(path);
        when(auth.currentUser(request)).thenReturn(loggedIn ? Optional.of(user) : Optional.empty());
        var response = new MockHttpServletResponse();
        servlet.doGet(request, response);
        assertEquals("private, no-store", response.getHeader("Cache-Control"));
        assertEquals("nosniff", response.getHeader("X-Content-Type-Options"));
        return response;
    }

    @Test void refusesAnonymous() throws Exception {
        assertEquals(401, get("/trips/2", false).getStatus());
        verifyNoInteractions(images);
    }
    @Test void servesOwnedCoverAndProfile() throws Exception {
        byte[] bytes = {1, 2, 3};
        when(images.coverContent(1L, 2L)).thenReturn(new ImageManager.ImageContent("image/png", bytes));
        when(images.profileContent(1L)).thenReturn(new ImageManager.ImageContent("image/jpeg", bytes));
        var cover = get("/trips/2", true);
        assertEquals(200, cover.getStatus());
        assertEquals("image/png", cover.getContentType());
        assertArrayEquals(bytes, cover.getContentAsByteArray());
        var profile = get("/profile", true);
        assertEquals(200, profile.getStatus());
        assertEquals("image/jpeg", profile.getContentType());
        assertArrayEquals(bytes, profile.getContentAsByteArray());
    }
    @Test void missingAndUnauthorizedAreNotFound() throws Exception {
        assertEquals(404, get("/profile", true).getStatus());
        when(images.coverContent(1L, 2L)).thenThrow(new DomainException("Trip not found."));
        var denied = get("/trips/2", true);
        assertEquals(404, denied.getStatus());
        assertEquals(0, denied.getContentAsByteArray().length);
    }
    @Test void rejectsMalformedAndOverflowPaths() throws Exception {
        assertEquals(404, get(null, true).getStatus());
        assertEquals(404, get("/../secret", true).getStatus());
        assertEquals(404, get("/trips/0", true).getStatus());
        assertEquals(404, get("/trips/9999999999999999999", true).getStatus());
        verifyNoInteractions(images);
    }
}
