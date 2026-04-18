package SosyalMedya;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args)
    {
        //bütün hesapların listesi
        ArrayList<Account> accounts = new ArrayList<>();
        ListVisitor x = new ListVisitor();

        //bütün communitylerin listesi
        ArrayList<Community> communities = new ArrayList<>();

        //örnek hesaplar
        Account deneme1 = Builder.createAccount("Tarkan", 'm',21,accounts,false);
        Account deneme2 = Builder.createAccount("Elif", 'f',20,accounts,false);
        Community denemeCom = Builder.createCommunity("Basketbol Topluluğu",communities);
        Account currentAccount = Builder.createAccount("Bager Kurbanoğlu", 'm',25,accounts,false);
        //currentUser her zaman accounts listesinin 0.elemanıdır.
        accounts.get(0).addFriend(deneme1);
        accounts.get(0).addFriend(deneme2);
        accounts.get(0).followCom(denemeCom);
        deneme1.addFriend(deneme2);

        //programın ana kısmı için bir mainframe
        MainFrameFacade window = new MainFrameFacade();
        window.init(accounts,communities);
    }
}