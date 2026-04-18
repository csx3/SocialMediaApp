package SosyalMedya;

import java.util.ArrayList;
//genel community class ı
public class Community {
    private String name;
    private ArrayList<Account> members;


    public Community() {
        members = new ArrayList<>();

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Account> getMembers() {
        return members;
    }
    public int memberCount(){
        return members.size();
    }
    public void addMember(Account account){
        members.add(account);
    }
    public void removeMember(Account account){
        members.remove(account);
    }
}
