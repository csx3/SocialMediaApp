package SosyalMedya;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Collections;

public class HomePanel {
    private JPanel homePanel;
    private JButton createAccountButton;
    private JScrollPane scrollpane;
    private DefaultListModel friendModelList;
    private JList tempFriendList;
    private DefaultListModel communityModelList;
    private DefaultComboBoxModel comboBoxModel;
    private JList tempComList;

    private JList list1;
    private JList list2;
    private ImageIcon profileIcon;
    private JTextField searchName;
    private JButton searchButton;
    private JLabel Username;
    private JList list3;
    private JPanel searchPanel;
    private JButton clearSearchButton;
    private JButton CreateCommunityButton;
    private JButton addFriendButton;
    private JLabel currentProfileNameLabel;
    private JButton removeFriendButton;
    private JButton editButton;
    private JButton showProfileButton;
    private JPanel wallTextPanel;
    private JLabel wallTextLabel;
    private JButton saveChangesButton;
    private JEditorPane wallEditorPane;
    private JComboBox accountsComboBox;
    private JButton changeAccountButton;
    private JButton blockButton;
    private JButton unblockButton;
    private JLabel securityLabel;
    private JButton becomePrivateButton;
    private JButton becomePublicButton;

    private Account currentUser;
    private Account currentProfile;
    private CommunityPanel communityPanel;
    private ListVisitor listVisitor;

    //ana profil ekranı
    public HomePanel(CardLayout cardLayout, JPanel panel, ArrayList<Account> accounts, ArrayList<Community> communities) {
        HomePanel currentHome = this;
        listVisitor = new ListVisitor();
        currentUser = accounts.get(0);
        searchPanel.setVisible(false);
        searchPanel.setEnabled(false);
        clearSearchButton.setVisible(false);
        clearSearchButton.setEnabled(false);
        saveChangesButton.setVisible(false);
        saveChangesButton.setEnabled(false);
        becomePublicButton.setVisible(false);
        becomePublicButton.setEnabled(false);

        friendModelList = new DefaultListModel<>();
        communityModelList = new DefaultListModel<>();




        tempFriendList = new JList<>(friendModelList);
        tempComList = new JList<>(communityModelList);
        list1.setModel(tempFriendList.getModel());
        list2.setModel(tempComList.getModel());

        currentProfile = currentUser;

        updateShownInfo(accounts, communities);

        createAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panel,"register");
            }
        });

        list1.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(!e.getValueIsAdjusting()){
                    String selectedFriendName = (String) list1.getSelectedValue();

                    if(selectedFriendName != null){

                        changeShownProfile(accounts,selectedFriendName);
                        updateShownInfo(accounts, communities);
                    }
                }
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                search(searchName.getText(),accounts,communities);
            }
        });
        clearSearchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchPanel.setVisible(false);
                searchPanel.setEnabled(false);
                clearSearchButton.setVisible(false);
                clearSearchButton.setEnabled(false);
            }
        });
        CreateCommunityButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(panel,"communityCreate");
            }
        });
        addFriendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentUser.addFriend(currentProfile);
                updateShownInfo(accounts,communities);
            }
        });
        removeFriendButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentUser.deleteFriend(currentProfile);
                updateShownInfo(accounts,communities);
            }
        });
        list3.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(!e.getValueIsAdjusting()){
                    String selectedName = (String) list3.getSelectedValue();
                    boolean found = false;

                    if(selectedName != null) {
                        for (int i = 0; i < accounts.size(); i++) {
                            if (accounts.get(i).getName().compareTo(selectedName) == 0) {
                                changeShownProfile(accounts, selectedName);
                                list3.clearSelection();
                                found = true;
                                updateShownInfo(accounts, communities);
                                break;

                            }
                        }
                        if (found == false) {
                            for (int i = 0; i < communities.size(); i++) {
                                if (communities.get(i).getName().compareTo(selectedName) == 0) {
                                    communityPanel = new CommunityPanel(cardLayout, panel, selectedName, accounts, communities,currentHome);
                                    panel.add(communityPanel.getPanel(), "community");
                                    cardLayout.show(panel, "community");
                                    list3.clearSelection();
                                    found = true;
                                    updateShownInfo(accounts, communities);
                                    break;
                                }


                            }
                        }
                    }
                }
            }

        });
        showProfileButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentProfile =currentUser;
                updateShownInfo(accounts,communities);
            }
        });
        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                wallEditorPane.setEditable(true);
                saveChangesButton.setVisible(true);
                saveChangesButton.setEnabled(true);
                editButton.setEnabled(false);
                editButton.setVisible(false);

            }
        });
        saveChangesButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentProfile.setWall(wallEditorPane.getText());
                editButton.setVisible(true);
                editButton.setEnabled(true);
                saveChangesButton.setVisible(false);
                saveChangesButton.setEnabled(false);

            }
        });
        changeAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                accountsComboBox.setVisible(true);
                accountsComboBox.setEnabled(true);
                changeAccountButton.setVisible(false);
                changeAccountButton.setEnabled(false);
                String[] x = new String[accounts.size()];
                for (int i = 0; i < accounts.size(); i++) {
                    x[i] = accounts.get(i).getName();
                }
                comboBoxModel = new DefaultComboBoxModel<>(x);
                accountsComboBox.setModel(comboBoxModel);


            }
        });
        accountsComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedName = (String) accountsComboBox.getSelectedItem();

                changeAccount(accounts,selectedName);
                accountsComboBox.setVisible(false);
                accountsComboBox.setEnabled(false);
                changeAccountButton.setVisible(true);
                changeAccountButton.setEnabled(true);
                updateShownInfo(accounts,communities);
            }
        });
        blockButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentUser.block(currentProfile);
                updateShownInfo(accounts,communities);
            }
        });
        unblockButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentUser.unblock(currentProfile);
                updateShownInfo(accounts,communities);
            }
        });
        list2.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(!e.getValueIsAdjusting()){
                    String selectedComName = (String) list2.getSelectedValue();
                    if(selectedComName != null){
                        communityPanel = new CommunityPanel(cardLayout,panel,selectedComName,accounts,communities,currentHome);
                        panel.add(communityPanel.getPanel(),"community");
                        cardLayout.show(panel,"community");
                        updateShownInfo(accounts,communities);


                    }
                }
            }
        });
        becomePublicButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentUser.setPrivateAccount(false);
                becomePublicButton.setVisible(false);
                becomePublicButton.setEnabled(false);
                becomePrivateButton.setEnabled(true);
                becomePrivateButton.setVisible(true);
                updateShownInfo(accounts,communities);
            }
        });
        becomePrivateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentUser.setPrivateAccount(true);
                becomePublicButton.setVisible(true);
                becomePublicButton.setEnabled(true);
                becomePrivateButton.setEnabled(false);
                becomePrivateButton.setVisible(false);
                updateShownInfo(accounts,communities);
            }
        });
    }

    public JPanel getHomePanel(){
        return this.homePanel;
    }

    public void updateShownInfo(ArrayList<Account> accounts, ArrayList<Community> communities){
        removeFriendButton.setVisible(false);
        removeFriendButton.setEnabled(false);
        addFriendButton.setVisible(false);
        addFriendButton.setEnabled(false);
        blockButton.setVisible(false);
        blockButton.setEnabled(false);
        unblockButton.setVisible(false);
        unblockButton.setEnabled(false);
        wallEditorPane.setEditable(false);
        editButton.setVisible(false);
        editButton.setEnabled(false);
        accountsComboBox.setVisible(false);
        accountsComboBox.setEnabled(false);
        changeAccountButton.setVisible(true);
        changeAccountButton.setEnabled(true);
        currentUser = accounts.get(0);

        //Kullanıcı ismini ayarlama
        this.Username.setText(currentUser.getName());
        this.Username.setIcon(new ImageIcon(Main.class.getResource(currentUser.getIcon())));

        currentProfileNameLabel.setText(currentProfile.getName());
        currentProfileNameLabel.setIcon(new ImageIcon(Main.class.getResource(currentProfile.getBigIcon())));

        wallEditorPane.setText(currentProfile.getWall());
        if (currentProfile.isPrivateAccount()){
            securityLabel.setText("Security:Private");
        }
        else {
            securityLabel.setText("Security:Public");
        }

        friendModelList.clear();
        communityModelList.clear();

        listVisitor.visitAndWrite(currentUser.getFriends(),friendModelList);
        listVisitor.visitAndWrite(currentUser.getFollowedCommunities(),communityModelList);

        if (!currentProfile.equals(currentUser)){
            if (currentUser.getblockList().contains(currentProfile)){
                unblockButton.setVisible(true);
                unblockButton.setEnabled(true);
            }
            else {
                blockButton.setVisible(true);
                blockButton.setEnabled(true);
            }

            if (currentUser.getFriends().contains(currentProfile)){
                removeFriendButton.setVisible(true);
                removeFriendButton.setEnabled(true);
            }
            else if (!currentUser.getblockList().contains(currentProfile) && !currentProfile.isPrivateAccount()){
                addFriendButton.setVisible(true);
                addFriendButton.setEnabled(true);
            }


            editButton.setEnabled(false);
            editButton.setVisible(false);
        }
        else{
            editButton.setVisible(true);
            editButton.setEnabled(true);
        }


    }
    private void changeShownProfile(ArrayList<Account> accounts, String name){
        for (int i = 0; i<accounts.size();i++){
            if (accounts.get(i).getName().compareTo(name) == 0){
                currentProfile = accounts.get(i);
                break;
            }
        }
    }
    private void changeAccount(ArrayList<Account> accounts, String name){
        for (int i = 0; i<accounts.size();i++){
            if (accounts.get(i).getName().compareTo(name) == 0){
                currentUser = accounts.get(i);
                Collections.swap(accounts,0,i);
                break;
            }
        }
    }

    private void search(String name, ArrayList<Account> accounts, ArrayList<Community> communities){
         DefaultListModel searchModelList = new DefaultListModel<>();
         JList searchJList = new JList<>(searchModelList);
         searchPanel.setEnabled(true);
         searchPanel.setVisible(true);
         clearSearchButton.setEnabled(true);
         clearSearchButton.setVisible(true);

        for (int i = 1; i< accounts.size();i++){
            int rightCharCount = 0;
            for (int j = 0;j<name.length(); j++){
                if (accounts.get(i).getName().toLowerCase().charAt(j) != name.toLowerCase().charAt(j)){
                    break;
                }
                else {
                    rightCharCount++;
                }
            }
            if (rightCharCount == name.length() && !accounts.get(i).isPrivateAccount()){
                searchModelList.addElement(accounts.get(i).getName());
            }

        }
        for (int i = 0; i< communities.size();i++){
            int rightCharCount = 0;
            for (int j = 0;j<name.length(); j++){
                if (communities.get(i).getName().toLowerCase().charAt(j) != name.toLowerCase().charAt(j)){
                    break;
                }
                else {
                    rightCharCount++;
                }
            }
            if (rightCharCount == name.length()){
                searchModelList.addElement(communities.get(i).getName());
            }

        }
        list3.setModel(searchJList.getModel());

    }


}
