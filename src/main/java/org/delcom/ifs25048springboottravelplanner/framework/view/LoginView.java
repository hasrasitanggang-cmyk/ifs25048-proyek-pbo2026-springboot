package org.delcom.ifs25048springboottravelplanner.framework.view;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.progressbar.ProgressBar;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.dom.Element;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;
import org.delcom.ifs25048springboottravelplanner.domain.exception.DomainException;
import org.delcom.ifs25048springboottravelplanner.framework.auth.AuthSession;

@JsModule("./green-explorer-login-v5.js")
@Route("login")
@PageTitle("Sign in | Green Explorer")
@StyleSheet("context://green-explorer-motion-v3.css")
@com.vaadin.flow.component.dependency.JsModule("./green-explorer-a11y-v8.js")
public class LoginView extends VerticalLayout implements BeforeEnterObserver {
    private final transient AuthSession authSession;
    private final TextField username = new TextField("Username");
    private final PasswordField password = new PasswordField("Password");
    private final Button signIn = new Button("Sign in to your studio");
    private final ProgressBar progress = AuthUi.progress("login-progress", "Signing in");

    public LoginView(AuthSession authSession) {
        getElement().setAttribute("role", "main");
        this.authSession = authSession;
        SharedViewUi.prepareAuthPage(this);
        addClassName("ge-login-v5");

        Div visual = buildVisual();
        VerticalLayout panel = buildForm();
        add(SharedViewUi.authShell(visual, panel));
    }

    private Div buildVisual() {
        H1 title = new H1("A little more wonder.\nA lot more meaning.");
        title.addClassName("ge-auth-hero-title");
        Div feature = new Div();
        feature.addClassName("ge-auth-feature");
        feature.getElement().appendChild(new Element("ge-login-roadtrip"));
        feature.add(new Span("01  /  PLAN WITH INTENTION"));
        feature.add(new Span("02  /  EXPLORE AT YOUR PACE"));
        feature.add(new Span("03  /  KEEP THE MEMORIES"));
        return SharedViewUi.authVisual("YOUR PERSONAL TRAVEL STUDIO", title,
                "A thoughtful space for the journeys you dream up, shape, and remember.", feature);
    }

    private VerticalLayout buildForm() {
        VerticalLayout form = SharedViewUi.authForm("440px");
        form.getElement().appendChild(new Element("ge-login-mascot"));

        SharedViewUi.addFormHeading(form, "WELCOME BACK", "Your next chapter awaits.", "Sign in to pick up where your travel ideas left off.");

        AuthUi.nativeInputId(username, "login-username");
        username.setPlaceholder("e.g. sara.explorer");
        username.setRequiredIndicatorVisible(true);
        username.setClearButtonVisible(true);
        username.setWidthFull();
        username.addClassName("ge-input");

        AuthUi.nativeInputId(password, "login-password");
        SharedViewUi.preparePassword(password, "Enter your password");

        SharedViewUi.prepareSubmit(signIn, progress, "login-submit");
        signIn.addClickListener(event -> submitLogin());

        HorizontalLayout footer = SharedViewUi.authFooter("New to Green Explorer?",
                new RouterLink("Create an account", RegisterView.class));

        Span privacy = new Span("Your account and travel plans stay yours.");
        privacy.addClassName("ge-privacy-note");
        form.add(username, password, signIn, progress, footer, privacy);
        return SharedViewUi.authPanel(form);
    }

    private void submitLogin() {
        if (username.getValue().isBlank() || password.getValue().isBlank()) {
            Notification.show("Please enter your username and password.");
            AuthUi.finish(progress);
            return;
        }
        signIn.setEnabled(false);
        signIn.setText("Signing you in...");
        try {
            authSession.login(username.getValue(), password.getValue());
            UI.getCurrent().navigate(TripView.class);
        } catch (DomainException | IllegalStateException exception) {
            SharedViewUi.showAuthError(exception, "Unable to sign in. Please check your details.");
        } finally {
            SharedViewUi.finishSubmit(signIn, progress, "Sign in to your studio");
        }
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        try {
            if (authSession.isLoggedIn()) event.forwardTo(TripView.class);
        } catch (DomainException exception) {
            Notification.show("We couldn't verify your current session. Please refresh and try again.");
        }
    }
}
