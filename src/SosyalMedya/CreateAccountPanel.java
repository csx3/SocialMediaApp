package SosyalMedya;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class CreateAccountPanel {
    private JTextField username;
    private JPanel registerPanel;
    private JButton registerButton;
    private JTextField password;
    private ButtonGroup genderButtonGroup;
    private ButtonGroup securityButtonGroup;
    private JRadioButton erkekRadioButton;
    private JRadioButton kadinRadioButton;
    private JTextField age;
    private JButton cancelButton;
    private JRadioButton publicRadioButton;
    private JRadioButton privateRadioButton;

    //hesap yaratma ekranı
    public CreateAccountPanel(CardLayout cardLayout, JPanel panel, ArrayList accounts,ArrayList communities, HomePanel home) {
        genderButtonGroup = new ButtonGroup();
        genderButtonGroup.add(erkekRadioButton);
        genderButtonGroup.add(kadinRadioButton);
        securityButtonGroup = new ButtonGroup();
        securityButtonGroup.add(publicRadioButton);
        securityButtonGroup.add(privateRadioButton);
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = username.getText();
                String sifre = password.getText();
                char gender = 'a';
                Account newUser = null;
                int yas = Integer.parseInt(age.getText());
                boolean isPrivate = false;

                if (erkekRadioButton.isSelected()){
                    gender = 'm';

                }
                else if (kadinRadioButton.isSelected()){
                    gender = 'f';
                }
                if (publicRadioButton.isSelected()) {
                    isPrivate = false;
                }
                else if (privateRadioButton.isSelected()){
                    isPrivate = true;
                }
                newUser = Builder.createAccount(name, gender, yas, accounts,isPrivate);
                home.updateShownInfo(accounts,communities);
                clearFields();
                cardLayout.show(panel,"home");


            }
        });
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panel,"home");
                clearFields();
            }
        });
    }

    public JPanel getPanel(){
        return this.registerPanel;
    }
    private void clearFields(){
        username.setText("");
        password.setText("");
        age.setText("");
        genderButtonGroup.clearSelection();
    }
}
