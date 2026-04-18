package SosyalMedya;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MainFrameFacade extends JFrame {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel cardPanel;
    public void init(ArrayList<Account> accounts, ArrayList<Community> communities){
        //ana windowun yaratılması
        frame = new JFrame("Sosyal medya");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000,800);

        //ekranın ortasında olması için
        frame.setLocationRelativeTo(null);

        //windowlar arası geçiş yapaılmek için cardlayout kullandık
        cardLayout = new CardLayout();
        //ana panel
        cardPanel = new JPanel(cardLayout);

        //panellerin üretilmesi
        HomePanel home = new HomePanel(cardLayout,cardPanel,accounts,communities);
        CreateAccountPanel registerPanel = new CreateAccountPanel(cardLayout,cardPanel,accounts,communities,home);
        CreateCommunityPanel createCommunityPanel = new CreateCommunityPanel(cardLayout,cardPanel,accounts,communities,home);

        //cardpanel bir nevi konteyner gibi sonradan bu ekranlar arasında geçiş yapacağız
        cardPanel.add(home.getHomePanel(),"home");

        cardPanel.add(registerPanel.getPanel(),"register");
        cardPanel.add(createCommunityPanel.getPanel(),"communityCreate");

        //cardlayout un ana windowa eklenmesi
        frame.add(cardPanel, BorderLayout.CENTER);

        frame.setVisible(true);



    }
}
