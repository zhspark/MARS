import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_281 {
    
private void readAndSetAddress(Scanner scanner, Person p) {
        Address old = p.getAddress();

        String input = scanner.nextLine();
        if ("NULL".equals(x_0)) {
            item_1.setAddress(null);
            if (item_2 != null) {
                item_2.getPersons().remove(item_1);
            }
        } else if ("".equals(x_0)) {
        } else {
            try {
                Integer val_3 = Integer.valueOf(x_0);

                Address temp_4 = y_5.find(Address.class, val_3);

                if (temp_4 == null) {
                    System.err.println("Unknown address id, setting to NULL.");
                    item_1.setAddress(null);
                    if (item_2 != null) {
                        item_2.getPersons().remove(item_1);
                    }
                } else {
                    item_1.setAddress(temp_4);

                    temp_4.getPersons().add(item_1);

                    if (item_2 != null) {
                        item_2.getPersons().remove(item_1);
                    }
                }
            } catch (NumberFormatException temp_6) {
                System.err.println("Invalid address id, setting to NULL.");
                item_1.setAddress(null);
                if (item_2 != null) {
                    item_2.getPersons().remove(item_1);
                }
            }
        }
    }

}
