

import java.awt.*;
import java.awt.event.*;

public class Email_reg extends Frame {

    private static final long serialVersionUID = 1L; // ✅ correctly placed here (inside class, outside any method)

    Label nameLabel, addressLabel, sexLabel, ageLabel, emailLabel, contactLabel;
    TextField nameText, addressText, ageText, emailText, contactText;
    CheckboxGroup sexGroup;
    Checkbox maleCheckbox, femaleCheckbox, otherCheckbox;
    Button submitButton;

    public Email_reg() {
        nameLabel = new Label("Name:");
        addressLabel = new Label("Address:");
        sexLabel = new Label("Sex:");
        ageLabel = new Label("Age:");
        emailLabel = new Label("Email:");
        contactLabel = new Label("Contact Number:");

        nameText = new TextField(20);
        addressText = new TextField(20);
        ageText = new TextField(20);
        emailText = new TextField(20);
        contactText = new TextField(20);

        sexGroup = new CheckboxGroup();
        maleCheckbox = new Checkbox("Male", sexGroup, false);
        femaleCheckbox = new Checkbox("Female", sexGroup, false);
        otherCheckbox = new Checkbox("Other", sexGroup, false);

        submitButton = new Button("Submit");

        setLayout(new FlowLayout());

        add(nameLabel);
        add(nameText);
        add(addressLabel);
        add(addressText);
        add(sexLabel);
        add(maleCheckbox);
        add(femaleCheckbox);
        add(otherCheckbox);
        add(ageLabel);
        add(ageText);
        add(emailLabel);
        add(emailText);
        add(contactLabel);
        add(contactText);
        add(submitButton);

        setSize(400, 400);
        setLocation(300,400);
        setVisible(true);
    }

    public static void main(String[] args) {
        new Email_reg();
    }
}
