package SosyalMedya;

import java.util.ArrayList;
//account sınıfı
public class Account {
    private String name;
    private char gender;
    private int age;
    private String password;
    private String wall;
    private String icon;
    private String bigIcon;
    private boolean privateAccount;
    private ArrayList<Community> followedCommunities;
    private ArrayList<Account> friends;
    private ArrayList<Account> blockList;

    public Account() {
        followedCommunities = new ArrayList<>();
        friends = new ArrayList<>();
        blockList = new ArrayList<>();
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    //arkadaş ekleme, (iki taraflı ekliyor)
    public void addFriend(Account x){
        this.friends.add(x);
        x.friends.add(this);
    }

    //birden fazla arkadaş eklemek için
    public void copyFriendList(ArrayList<Account> x){         //array arraylist yapılmalı
        int length = x.size();
        for (int i = 0; i<length;i++){
            friends.add(x.get(i));
        }
    }

    //iki taraflı arkadaşlıktan çıkma
    public void deleteFriend(Account x){
        friends.remove(x);
        x.friends.remove(this);
    }

    //community e girmek
    public void followCom(Community x){
        followedCommunities.add(x);
        x.addMember(this);
    }
    public void copyCommunityList(ArrayList<Community> x){
        int length = x.size();
        for (int i=0;i<length;i++){
            followedCommunities.add(x.get(i));
        }
    }

    //communityden çıkmak
    public void leaveCom(Community x){
        followedCommunities.remove(x);
        x.removeMember(this);
    }

    //blocklamak için
    public void block(Account x){
        blockList.add(x);
        this.friends.remove(x);
        x.friends.remove(this);
    }
    public void copyblockList(ArrayList<Account> x){
        int length = x.size();
        for (int i=0; i<length; i++){
            blockList.add(x.get(i));
        }
    }
    public void unblock(Account x){blockList.remove(x);}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public char getGender() {
        return gender;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getWall() {
        return wall;
    }

    public void setWall(String wall) {
        this.wall = wall;
    }

    public String getIcon(){
        return icon;
    }

    public String getBigIcon() {
        return bigIcon;
    }

    public void setBigIcon(String bigIcon) {
        this.bigIcon = bigIcon;
    }

    public void setIcon(String icon){
        this.icon = icon;
    }

    //public ve private ayarlamak için
    public boolean isPrivateAccount() {
        return privateAccount;
    }

    public void setPrivateAccount(boolean privateAccount) {
        this.privateAccount = privateAccount;
    }

    public ArrayList<Community> getFollowedCommunities() {
        return followedCommunities;
    }

    public ArrayList<Account> getFriends() {
        return friends;
    }

    public ArrayList<Account> getblockList(){
        return blockList;
    }

}
