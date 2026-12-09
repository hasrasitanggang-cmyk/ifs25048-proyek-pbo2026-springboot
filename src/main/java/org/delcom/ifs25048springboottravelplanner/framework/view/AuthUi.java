package org.delcom.ifs25048springboottravelplanner.framework.view;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.progressbar.ProgressBar;

/** Browser-only feedback; authentication itself remains server-side. */
final class AuthUi {
    private static final String NATIVE_INPUT_ID_SCRIPT = """
            const host = this;
            const assign = () => {
                const input = host.querySelector('input[slot="input"]') || host.inputElement;
                if (!input) return false;
                const previous = input.id;
                input.id = $0;
                const label = host.querySelector('label[slot="label"]');
                if (label && label.htmlFor === previous) label.htmlFor = $0;
                return true;
            };
            customElements.whenDefined(host.localName).then(() => {
                let attempts = 0;
                const findInput = () => {
                    if (!assign() && ++attempts < 30) requestAnimationFrame(findInput);
                };
                findInput();
            });
            """;

    private static final String PROGRESS_SCRIPT = """
            if (this.__geProgressListener) this.removeEventListener('click', this.__geProgressListener, true);
            this.__geProgressListener = () => {
                if (!this.disabled) $0.style.display = 'block';
            };
            this.addEventListener('click', this.__geProgressListener, true);
            """;

    private AuthUi() {}

    static void nativeInputId(Component field, String id) {
        field.setId(id + "-field");
        field.addAttachListener(event -> field.getElement().executeJs(NATIVE_INPUT_ID_SCRIPT, id));
    }

    static ProgressBar progress(String id, String label) {
        ProgressBar bar = new ProgressBar();
        bar.setId(id);
        bar.setIndeterminate(true);
        bar.setWidthFull();
        bar.getElement().setAttribute("aria-label", label);
        bar.getStyle().set("display", "none");
        return bar;
    }

    static void bindProgress(Button submit, ProgressBar bar) {
        submit.addAttachListener(event -> submit.getElement().executeJs(PROGRESS_SCRIPT, bar.getElement()));
    }

    static void finish(ProgressBar bar) {
        bar.getElement().executeJs("this.style.display = 'none'");
    }
}
