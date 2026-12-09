package org.delcom.ifs25048springboottravelplanner.framework.media;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.delcom.ifs25048springboottravelplanner.domain.exception.DomainException;
import org.delcom.ifs25048springboottravelplanner.framework.auth.AuthSession;
import java.io.IOException;
import java.util.regex.Pattern;

/** Private image delivery. No directory listing or direct disk path access. */
public final class UploadServlet extends HttpServlet {
    private static final Pattern TRIP_PATH = Pattern.compile("/trips/([1-9]\\d{0,18})");
    private final transient AuthSession auth;
    private final transient ImageManager images;

    public UploadServlet(AuthSession auth, ImageManager images) {
        this.auth = auth;
        this.images = images;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setHeader("Cache-Control", "private, no-store");
        response.setHeader("X-Content-Type-Options", "nosniff");
        try {
            var user = auth.currentUser(request);
            if (user.isEmpty()) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
            String path = request.getPathInfo();
            if (path == null) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            Long actor = user.get().id();
            ImageManager.ImageContent content;
            if ("/profile".equals(path)) {
                content = images.profileContent(actor);
            } else {
                var matcher = TRIP_PATH.matcher(path);
                if (!matcher.matches()) {
                    response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }
                content = images.coverContent(actor, Long.parseLong(matcher.group(1)));
            }
            if (content == null) {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
                return;
            }
            response.setStatus(HttpServletResponse.SC_OK);
            response.setContentType(content.type());
            response.setContentLength(content.bytes().length);
            response.getOutputStream().write(content.bytes());
        } catch (DomainException | NumberFormatException _) {
            // Do not disclose whether another user's image exists.
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
