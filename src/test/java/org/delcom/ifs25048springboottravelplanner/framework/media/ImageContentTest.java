package org.delcom.ifs25048springboottravelplanner.framework.media;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class ImageContentTest {
    @Test
    void comparesTypeAndByteContents() {
        String png = "image/png";
        var first = new ImageManager.ImageContent(png, new byte[]{1, 2});
        var same = new ImageManager.ImageContent(png, new byte[]{1, 2});
        var differentType = new ImageManager.ImageContent("image/jpeg", new byte[]{1, 2});
        var differentBytes = new ImageManager.ImageContent(png, new byte[]{1, 3});

        assertEquals(first, same);
        assertEquals(first.hashCode(), same.hashCode());
        assertNotEquals(first, differentType);
        assertNotEquals(first, differentBytes);
        boolean matchesNull = first.equals(null);
        assertFalse(matchesNull);
        assertEquals("ImageContent[type=image/png, bytesHash=994]", first.toString());
    }
}
