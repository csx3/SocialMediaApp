package SosyalMedya;

import java.util.ArrayList;
import java.util.Collections;

//accaount ve community üreten class
public class Builder {
    private static String femaleIconLocation = "/icons/femaleUser.png";
    private static String maleIconLocation = "/icons/maleUser.png";
    private static String femaleBigIconLocation = "/icons/femaleUserLarge.png";
    private static String maleBigIconLocation = "/icons/maleUserLarge.png";

    //account üretme
    public static Account createAccount(String name, char gender, int age, ArrayList accounts,boolean privateAccount){

        Account x = new Account();
        String location1 = "";
        String location2 = "";

        //cinsiyete göre icon belirleme
        if (gender == 'f'){
            location1 = femaleIconLocation;
            location2 = femaleBigIconLocation;

        } else if (gender == 'm') {
            location1 = maleIconLocation;
            location2 = maleBigIconLocation;
        }

        x.setName(name);
        x.setGender(gender);
        x.setAge(age);
        x.setIcon(location1);
        x.setBigIcon(location2);
        x.setWall("");
        x.setPrivateAccount(privateAccount);

        //accounts listesine ekleme
        accounts.add(x);

        //hesap yaratılınca default olarak current user olacak o nedenle 0. eleman yapıyoruz
        Collections.swap(accounts,0,accounts.indexOf(x));
        return x;
    }

    //community üretme
    public static Community createCommunity(String name,ArrayList communities){
        Community x = new Community();
        x.setName(name);
        communities.add(x);
        return x;
    }



}
