package org.delcom.ifs25048springboottravelplanner;

import com.github.mvysny.kaributesting.v10.MockVaadin;
import com.github.mvysny.kaributesting.v10.Routes;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.component.textfield.TextArea;
import org.delcom.ifs25048springboottravelplanner.framework.view.ImagePreviewDialog;
import org.delcom.ifs25048springboottravelplanner.framework.view.TripAiDialog;
import org.delcom.ifs25048springboottravelplanner.framework.auth.AuthSession;
import org.delcom.ifs25048springboottravelplanner.usecase.TripAiUseCase;
import org.delcom.ifs25048springboottravelplanner.usecase.TripUseCase;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/** Browserless tests of real Vaadin components; no external API or production DB. */
class AppTest {
    @BeforeEach void setup() { MockVaadin.setup(new Routes()); }
    @AfterEach void teardown() { MockVaadin.tearDown(); }

    @Test void imagePreviewZoomIsBoundedAndResettable() {
        var dialog = new ImagePreviewDialog("Test photo", "data:image/png;base64,AA==");
        UI.getCurrent().add(dialog);
        Image image = find(dialog, Image.class, "preview-image");
        var plus = findFooter(dialog, Button.class, "preview-zoom-in");
        var minus = findFooter(dialog, Button.class, "preview-zoom-out");
        var reset = findFooter(dialog, Button.class, "preview-zoom-reset");
        Span zoom = findFooter(dialog, Span.class, "preview-zoom-value");
        assertEquals("100%", image.getWidth());
        minus.click();
        assertEquals("100%", zoom.getText());
        for (int i = 0; i < 6; i++) plus.click();
        assertEquals("180%", image.getWidth());
        assertEquals("180%", zoom.getText());
        reset.click();
        assertEquals("100%", image.getWidth());
    }

    @Test void aiPresetPopulatesPromptAndDoesNotCallApi() {
        var auth = mock(AuthSession.class);
        var ai = mock(TripAiUseCase.class);
        var trips = mock(TripUseCase.class);
        var dialog = new TripAiDialog(auth, ai, trips, Runnable::run, () -> {});
        UI.getCurrent().add(dialog);
        var prompt = tree(dialog).filter(TextArea.class::isInstance).map(TextArea.class::cast).findFirst().orElseThrow();
        var preset = tree(dialog).filter(Button.class::isInstance).map(Button.class::cast)
                .filter(button -> button.getText().equals("Bali / Santai")).findFirst().orElseThrow();
        assertTrue(prompt.getValue().isBlank());
        preset.click();
        assertTrue(prompt.getValue().contains("Bali"));
        var progress = tree(dialog).filter(ProgressBar.class::isInstance).map(ProgressBar.class::cast).findFirst().orElseThrow();
        assertTrue(progress.isIndeterminate());
        assertFalse(progress.isVisible());
        verifyNoInteractions(auth, ai, trips);
    }

    private static <T extends Component> T findFooter(ImagePreviewDialog dialog, Class<T> type, String id) {
        return dialog.getFooter().getElement().getChildren()
                .flatMap(element -> element.getComponent().stream())
                .flatMap(AppTest::tree).filter(type::isInstance).map(type::cast)
                .filter(component -> component.getId().orElse("").equals(id)).findFirst().orElseThrow();
    }
    private static Stream<Component> tree(Component root) {
        return Stream.concat(Stream.of(root), root.getChildren().flatMap(AppTest::tree));
    }
    private static <T extends Component> T find(Component root, Class<T> type, String id) {
        return tree(root).filter(type::isInstance).map(type::cast)
                .filter(component -> component.getId().orElse("").equals(id)).findFirst().orElseThrow();
    }
}
