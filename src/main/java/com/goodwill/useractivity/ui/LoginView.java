package com.goodwill.useractivity.ui;

import com.goodwill.useractivity.UserDetail;
import com.goodwill.useractivity.UserDetailService;
import com.goodwill.useractivity.UserInfo;
import com.vaadin.flow.component.login.LoginForm;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "login", autoLayout = false)
@PageTitle("Login")
public class LoginView extends VerticalLayout {
    private final UserDetailService userDetailService;

    final LoginForm loginForm;

    LoginView(UserDetailService userDetailService) {
        this.userDetailService = userDetailService;

        setSizeFull();
        loginForm = new LoginForm();
        add(loginForm);
        loginForm.addLoginListener(e -> {
            String username = e.getUsername();
            String password = e.getPassword();

            authenticate(username, password);

        });
        setJustifyContentMode(JustifyContentMode.CENTER);
        setAlignItems(Alignment.CENTER);

    }

    private void authenticate(String username, String password) {
        UserInfo userInfo = userDetailService.authenticateUser(username, password);
        if (userInfo != null) {
            Notification.show("Authenticated", 3000, Notification.Position.BOTTOM_END)
                    .addThemeVariants(NotificationVariant.LUMO_SUCCESS);
        } else {
            Notification.show("Invalid username or password", 3000, Notification.Position.BOTTOM_END)
                    .addThemeVariants(NotificationVariant.LUMO_ERROR);
            loginForm.setError(true);
        }

    }
}
