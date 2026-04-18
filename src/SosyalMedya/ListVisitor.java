package SosyalMedya;

import javax.swing.*;
import java.util.ArrayList;

public class ListVisitor implements Visitor{

    @Override
    public void visitAndWrite(ArrayList x, DefaultListModel list) {
        if (x.size() > 0) {
            String type = x.get(0).getClass().getName();
            if (type.compareTo("SosyalMedya.Account") == 0) {
                for (int i = 0; i < x.size(); i++) {
                    list.addElement(((Account) x.get(i)).getName());
                }
            } else if (type.compareTo("SosyalMedya.Community") == 0) {
                for (int i = 0; i < x.size(); i++) {
                    list.addElement(((Community) x.get(i)).getName());
                }
            }
        }

    }
}
