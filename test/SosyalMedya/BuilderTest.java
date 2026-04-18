package SosyalMedya;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BuilderTest {

    @Test
    void createAccountNameTest() {
        String name = "deneme";
        char gender = 'f';
        String femaleIconLocation = "/icons/femaleUser.png";
        int age = 12;
        ArrayList<Account> accounts = new ArrayList<>();
        boolean isPrivate = false;


        Account testAccount = Builder.createAccount(name,gender,age,accounts,isPrivate);

        assertEquals(name,testAccount.getName());


    }
    @Test
    void createAccountAgeTest() {
        String name = "deneme";
        char gender = 'f';
        String femaleIconLocation = "/icons/femaleUser.png";
        int age = 12;
        ArrayList<Account> accounts = new ArrayList<>();
        boolean isPrivate = false;


        Account testAccount = Builder.createAccount(name,gender,age,accounts,isPrivate);


        assertEquals(age,testAccount.getAge());


    }
    @Test
    void createAccountGenderTest() {
        String name = "deneme";
        char gender = 'f';
        String femaleIconLocation = "/icons/femaleUser.png";
        int age = 12;
        ArrayList<Account> accounts = new ArrayList<>();
        boolean isPrivate = false;


        Account testAccount = Builder.createAccount(name,gender,age,accounts,isPrivate);


        assertEquals(gender,testAccount.getGender());


    }
    @Test
    void createAccountIconTest() {
        String name = "deneme";
        char gender = 'f';
        String femaleIconLocation = "/icons/femaleUser.png";
        int age = 12;
        ArrayList<Account> accounts = new ArrayList<>();
        boolean isPrivate = false;


        Account testAccount = Builder.createAccount(name,gender,age,accounts,isPrivate);


        assertEquals(femaleIconLocation,testAccount.getIcon());


    }
    @Test
    void createAccountPrivateTest() {
        String name = "deneme";
        char gender = 'f';
        String femaleIconLocation = "/icons/femaleUser.png";
        int age = 12;
        ArrayList<Account> accounts = new ArrayList<>();
        boolean isPrivate = false;


        Account testAccount = Builder.createAccount(name,gender,age,accounts,isPrivate);


        assertEquals(isPrivate,testAccount.isPrivateAccount());


    }


    @Test
    void createCommunityNameTest() {
        ArrayList<Community> communities = new ArrayList<>();
        String name = "denemeComName";
        Community denemeCom = Builder.createCommunity(name,communities);

        assertEquals(name,denemeCom.getName());
    }
    @Test
    void CommunityAddMemberTest() {
        ArrayList<Community> communities = new ArrayList<>();
        ArrayList<Account> accounts = new ArrayList<>();
        String name = "denemeComName";
        Community denemeCom = Builder.createCommunity(name,communities);
        Account denemeAccount = Builder.createAccount("deneme",'m',22,accounts,false);
        denemeCom.addMember(denemeAccount);

        assertEquals(denemeAccount,denemeCom.getMembers().get(0));
    }
    @Test
    void CommunityRemoveMemberTest() {
        ArrayList<Community> communities = new ArrayList<>();
        ArrayList<Account> accounts = new ArrayList<>();
        String name = "denemeComName";
        Community denemeCom = Builder.createCommunity(name,communities);
        Account denemeAccount = Builder.createAccount("deneme",'m',22,accounts,false);
        denemeCom.addMember(denemeAccount);
        denemeCom.removeMember(denemeAccount);
        assertTrue(denemeCom.getMembers().size() == 0);
    }
}