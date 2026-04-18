package SosyalMedya;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class CommunityPanel {
    private Community currentCommunity;
    private DefaultListModel communityModelList;
    private JLabel communityName;
    private JLabel username;
    private JList list1;
    private JPanel communityJPanel;
    private JButton goBackToTheButton;
    private JButton followCommunityButton;
    private JButton unfollowCommunityButton;
    private JList tempComList;
    private Account currentUser;

    //community ekranı
    public CommunityPanel(CardLayout cardLayout, JPanel panel, String name, ArrayList<Account> accounts, ArrayList<Community> communities,HomePanel homePanel){

        currentUser = accounts.get(0);
        communityName.setText(name);
        username.setText(currentUser.getName());
        username.setIcon(new ImageIcon(Main.class.getResource(currentUser.getIcon())));

        for (int i = 0; i < communities.size();i++){
            if (communities.get(i).getName().compareTo(name) == 0){
                currentCommunity = communities.get(i);
                break;
            }
        }

        if (currentCommunity.getMembers().contains(currentUser)){
            followCommunityButton.setEnabled(false);
            followCommunityButton.setVisible(false);
            unfollowCommunityButton.setEnabled(true);
            unfollowCommunityButton.setVisible(true);
        }
        else {
            followCommunityButton.setVisible(true);
            followCommunityButton.setEnabled(true);
            unfollowCommunityButton.setVisible(false);
            unfollowCommunityButton.setEnabled(false);
        }

        communityModelList = new DefaultListModel<>();
        tempComList = new JList<>(communityModelList);

        for (int i = 0; i<currentCommunity.getMembers().size();i++){
            communityModelList.addElement(currentCommunity.getMembers().get(i).getName());
        }

        list1.setModel(tempComList.getModel());


        goBackToTheButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panel,"home");
                homePanel.updateShownInfo(accounts,communities);

            }
        });
        followCommunityButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentUser.followCom(currentCommunity);
                followCommunityButton.setVisible(false);
                followCommunityButton.setEnabled(false);
                unfollowCommunityButton.setVisible(true);
                unfollowCommunityButton.setEnabled(true);
                updateShownInfo();

            }
        });
        unfollowCommunityButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentUser.leaveCom(currentCommunity);
                unfollowCommunityButton.setVisible(false);
                unfollowCommunityButton.setEnabled(false);
                followCommunityButton.setEnabled(true);
                followCommunityButton.setVisible(true);
                updateShownInfo();
            }
        });
    }

    public JPanel getPanel(){
        return this.communityJPanel;
    }

    private void updateShownInfo(){
        communityModelList.clear();

        for (int i= 0; i < currentCommunity.getMembers().size();i++){
            communityModelList.addElement(currentCommunity.getMembers().get(i).getName());
        }
    }
}

