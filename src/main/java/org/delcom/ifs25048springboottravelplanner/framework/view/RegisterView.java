package org.delcom.ifs25048springboottravelplanner.framework.view;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;
import org.delcom.ifs25048springboottravelplanner.domain.exception.DomainException;
import org.delcom.ifs25048springboottravelplanner.framework.auth.AuthSession;
import org.delcom.ifs25048springboottravelplanner.usecase.AuthUseCase;

@Route("register")
@PageTitle("Create account | Green Explorer")
@StyleSheet("context://green-explorer-motion-v3.css")
@com.vaadin.flow.component.dependency.JsModule("./green-explorer-a11y-v8.js")
public class RegisterView extends VerticalLayout implements BeforeEnterObserver {
    private final transient AuthUseCase authUseCase;
    private final transient AuthSession authSession;
    private final TextField fullName = new TextField("Full name");
    private final TextField username = new TextField("Username");
    private final PasswordField password = new PasswordField("Password");
    private final PasswordField confirmPassword = new PasswordField("Confirm password");
    private final Button createAccount = new Button("Create my account");
    private final ProgressBar progress = AuthUi.progress("register-progress", "Creating account");

    public RegisterView(AuthUseCase authUseCase, AuthSession authSession) {
        getElement().setAttribute("role", "main");
        this.authUseCase = authUseCase;
        this.authSession = authSession;
        SharedViewUi.prepareAuthPage(this);

        H2 title = new H2("Make room for\nthe unexpected.");
        title.getElement().setAttribute("role", "heading");
        title.getElement().setAttribute("aria-level", "1");
        title.addClassName("ge-auth-hero-title");
        Span note = new Span("GOOD TRIPS BEGIN WITH A SINGLE STEP.");
        note.addClassName("ge-auth-side-note");
        Div visual = SharedViewUi.authVisual("A FRESH PAGE, A NEW PLACE", title,
                "Build a travel space that feels like yours. Start with one idea and let the journey take shape.", note);
        visual.addClassName("ge-auth-visual-register");

        VerticalLayout panel = buildForm();
        add(SharedViewUi.authShell(visual, panel));
    }

    private VerticalLayout buildForm() {
        VerticalLayout form = SharedViewUi.authForm("460px");

        SharedViewUi.addFormHeading(form, "JOIN THE EXPLORERS", "Create your account.", "A personal home for your travel plans, ideas, and next adventures.");

        fullName.setId("register-full-name");
        fullName.setPlaceholder("Your name");
        fullName.setMaxLength(200);
        fullName.setRequiredIndicatorVisible(true);
        fullName.setWidthFull();
        fullName.addClassName("ge-input");

        username.setId("register-username");
        username.setPlaceholder("Choose a username");
        username.setHelperText("3-100 characters: letters, numbers, _, . or -");
        username.setMaxLength(100);
        username.setRequiredIndicatorVisible(true);
        username.setWidthFull();
        username.addClassName("ge-input");

        password.setId("register-password");
        SharedViewUi.preparePassword(password, "At least 8 characters");

        confirmPassword.setId("register-confirm-password");
        SharedViewUi.preparePassword(confirmPassword, "Enter the password again");

        SharedViewUi.prepareSubmit(createAccount, progress, "register-submit");
        createAccount.addClickListener(event -> submitRegistration());

        HorizontalLayout footer = SharedViewUi.authFooter("Already have an account?",
                new RouterLink("Sign in", LoginView.class));

        Span privacy = new Span("Your account details are private and protected.");
        privacy.addClassName("ge-privacy-note");
        form.add(fullName, username, password, confirmPassword, createAccount, progress, footer, privacy);
        return SharedViewUi.authPanel(form);
    }

    private void submitRegistration() {
        if (fullName.getValue().isBlank() || username.getValue().isBlank()
                || password.getValue().isBlank() || confirmPassword.getValue().isBlank()) {
            Notification.show("Please complete all fields.");
            AuthUi.finish(progress);
            return;
        }
        if (!password.getValue().equals(confirmPassword.getValue())) {
            Notification.show("The passwords do not match.");
            confirmPassword.focus();
            AuthUi.finish(progress);
            return;
        }
        createAccount.setEnabled(false);
        createAccount.setText("Creating your account...");
        try {
            authUseCase.register(username.getValue(), fullName.getValue(), password.getValue());
            authSession.login(username.getValue(), password.getValue());
            Notification.show("Welcome to Green Explorer. Your account is ready!");
            UI.getCurrent().navigate(TripView.class);
        } catch (DomainException | IllegalStateException exception) {
            SharedViewUi.showAuthError(exception, "We couldn't create your account. Please try again.");
        } finally {
            SharedViewUi.finishSubmit(createAccount, progress, "Create my account");
        }
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        try {
            if (authSession.isLoggedIn()) event.forwardTo(TripView.class);
        } catch (DomainException ignored) {
            event.forwardTo(LoginView.class);
        }
    }
}
