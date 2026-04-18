package SosyalMedya;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

//community yaratma ekranı
public class CreateCommunityPanel {
    private JTextField name;
    private JPanel createCommunityPanel;
    private JButton createButton;
    private JButton cancelButton;

    public CreateCommunityPanel(CardLayout cardLayout, JPanel panel, ArrayList<Account> accounts,ArrayList communities, HomePanel home) {
        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = CreateCommunityPanel.this.name.getText();
                Community com = Builder.createCommunity(name,communities);
                accounts.get(0).followCom(com);
                home.updateShownInfo(accounts,communities);

                cardLayout.show(panel,"home");

            }
        });
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
                cardLayout.show(panel,"home");
            }
        });
    }

    public JPanel getPanel(){
        return this.createCommunityPanel;
    }
    private void clearFields(){
        name.setText("");
    }
}
