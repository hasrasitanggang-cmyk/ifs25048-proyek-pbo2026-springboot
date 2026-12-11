package org.delcom.ifs25048springboottravelplanner.framework.view;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.RouterLink;
import org.delcom.ifs25048springboottravelplanner.domain.exception.DomainException;
import org.delcom.ifs25048springboottravelplanner.framework.auth.AuthSession;

final class SharedViewUi {
    private SharedViewUi() {
    }

    static void prepareAuthPage(VerticalLayout page) {
        page.addClassName("ge-auth-page");
        page.setSizeFull();
        page.setPadding(false);
        page.setSpacing(false);
    }

    static HorizontalLayout authShell(Div visual, VerticalLayout panel) {
        HorizontalLayout shell = new HorizontalLayout(visual, panel);
        shell.addClassName("ge-auth-shell");
        shell.setSizeFull();
        shell.setPadding(false);
        shell.setSpacing(false);
        shell.setAlignItems(Alignment.STRETCH);
        return shell;
    }

    static VerticalLayout authForm(String maxWidth) {
        VerticalLayout form = new VerticalLayout();
        form.addClassName("ge-auth-form");
        form.setPadding(false);
        form.setSpacing(true);
        form.setWidthFull();
        form.setMaxWidth(maxWidth);
        return form;
    }

    static VerticalLayout authPanel(VerticalLayout form) {
        VerticalLayout panel = new VerticalLayout();
        panel.addClassName("ge-auth-panel");
        panel.setPadding(true);
        panel.setSpacing(false);
        panel.setAlignItems(Alignment.CENTER);
        panel.setJustifyContentMode(JustifyContentMode.CENTER);
        panel.add(form);
        return panel;
    }

    static Div authVisual(String eyebrowText, Component title, String copyText, Component extra) {
        Span brand = new Span("GREEN EXPLORER");
        brand.addClassName("ge-auth-brand");
        Span eyebrow = new Span(eyebrowText);
        eyebrow.addClassName("ge-auth-eyebrow");
        Paragraph copy = new Paragraph(copyText);
        copy.addClassName("ge-auth-hero-copy");
        Div content = new Div(brand, eyebrow, title, copy, extra);
        content.addClassName("ge-auth-visual-content");
        Div visual = new Div(content);
        visual.addClassName("ge-auth-visual");
        return visual;
    }

    static void addFormHeading(VerticalLayout form, String eyebrowText, String titleText, String copyText) {
        Span eyebrow = new Span(eyebrowText);
        eyebrow.addClassName("ge-form-eyebrow");
        H2 title = new H2(titleText);
        title.addClassName("ge-form-title");
        Paragraph copy = new Paragraph(copyText);
        copy.addClassName("ge-form-copy");
        form.add(eyebrow, title, copy);
    }

    static void preparePassword(PasswordField field, String placeholder) {
        field.setPlaceholder(placeholder);
        field.setRevealButtonVisible(true);
        field.setRequiredIndicatorVisible(true);
        field.setWidthFull();
        field.addClassName("ge-input");
    }

    static void prepareSubmit(Button button, ProgressBar progress, String id) {
        button.setId(id);
        button.addClassName("ge-primary-button");
        button.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        button.setWidthFull();
        AuthUi.bindProgress(button, progress);
    }

    static HorizontalLayout authFooter(String prompt, RouterLink link) {
        HorizontalLayout footer = new HorizontalLayout();
        footer.addClassName("ge-auth-footer");
        footer.setAlignItems(Alignment.CENTER);
        link.addClassName("ge-text-link");
        footer.add(new Span(prompt), link);
        return footer;
    }

    static void showAuthError(Exception exception, String fallback) {
        String message = exception.getMessage();
        Notification.show(message == null || message.isBlank() ? fallback : message);
    }

    static void finishSubmit(Button button, ProgressBar progress, String label) {
        AuthUi.finish(progress);
        button.setEnabled(true);
        button.setText(label);
    }

    static void prepareWorkspace(VerticalLayout page) {
        page.addClassName("ge-trip-page");
        page.setWidthFull();
        page.setPadding(false);
        page.setSpacing(false);
    }

    static Div workspaceHero(String eyebrowText, String title, String description) {
        Div hero = new Div();
        hero.addClassName("ge-admin-hero");
        Span eyebrow = new Span(eyebrowText);
        eyebrow.addClassName("ge-hero-eyebrow");
        H2 pageHeading = new H2(title);
        pageHeading.getElement().setAttribute("role", "heading");
        pageHeading.getElement().setAttribute("aria-level", "1");
        hero.add(eyebrow, pageHeading, new Paragraph(description));
        return hero;
    }

    static void enterWorkspace(BeforeEnterEvent event, AuthSession auth, Runnable onReady) {
        try {
            if (auth.currentUser().isEmpty()) {
                event.forwardTo(LoginView.class);
                return;
            }
            onReady.run();
        } catch (DomainException e) {
            event.forwardTo(LoginView.class);
        }
    }
}
