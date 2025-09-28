package com.goodwill.useractivity.ui;

import com.goodwill.useractivity.UserDetailService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.EmailField;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "register", autoLayout = false)
@PageTitle("Register")
public class RegView extends VerticalLayout {
    private final UserDetailService userDetailService;

    RegView(UserDetailService userDetailService) {
        this.userDetailService = userDetailService;

        setSizeFull();
        H3 title = new H3("Register New Account");
        TextField firstName = new TextField("First name");
        TextField lastName = new TextField("Last name");
        EmailField email = new EmailField("Email address");
        PasswordField password = new PasswordField("Password");
        PasswordField confirmPassword = new PasswordField("Confirm password");
        Button submit = new Button("Submit");

        FormLayout formLayout = new FormLayout();
        formLayout.setAutoResponsive(true);
        formLayout.addFormRow(firstName, lastName);
        formLayout.addFormRow(email);
        formLayout.addFormRow(password, confirmPassword);
        formLayout.addFormRow(submit);

        HorizontalLayout verticalLayout = new HorizontalLayout(formLayout);
        verticalLayout.setJustifyContentMode(JustifyContentMode.CENTER);
        verticalLayout.setAlignItems(Alignment.CENTER);
        verticalLayout.setSizeUndefined();

        add(title, verticalLayout);
        submit.addClickListener(e -> {
            registerUser(firstName.getValue(), lastName.getValue(), email.getValue(), password.getValue(), confirmPassword.getValue());
            firstName.clear();
            lastName.clear();
            email.clear();
            password.clear();
            confirmPassword.clear();
        });
        setJustifyContentMode(JustifyContentMode.CENTER);
        setAlignItems(Alignment.CENTER);
    }

    private void registerUser(String firstname, String lastname, String email, String password, String confirmPassword) {
        if(password.equals(confirmPassword)) {
            userDetailService.registerUserDetail(firstname, lastname, email, password);
            Notification.show("Registered", 3000, Notification.Position.BOTTOM_END)
                    .addThemeVariants(NotificationVariant.LUMO_SUCCESS);
        } else {
            Notification.show("Password do not match", 3000, Notification.Position.BOTTOM_END)
                    .addThemeVariants(NotificationVariant.LUMO_ERROR);
        }
    }
}
