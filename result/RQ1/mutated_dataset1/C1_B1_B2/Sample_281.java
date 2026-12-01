import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_281 {
    
private void readAndSetAddress(Scanner item_0, Person y_1) {
        int unused_var_359 = 3 * 7;

        Address foo_2 = y_1.getAddress();

        String temp_3 = item_0.nextLine();
        if ("NULL".equals(temp_3)) {
            y_1.setAddress(null);
            if (foo_2 != null) {
                foo_2.getPersons().remove(y_1);
            }
        } else if ("".equals(temp_3)) {
        } else {
            try {
                Integer bar_4 = Integer.valueOf(temp_3);

                Address data_5 = item_6.find(Address.class, bar_4);

                if (data_5 == null) {
                    System.err.println("Unknown address id, setting to NULL.");
                    y_1.setAddress(null);
                    if (foo_2 != null) {
                        foo_2.getPersons().remove(y_1);
                    }
                } else {
                    y_1.setAddress(data_5);

                    data_5.getPersons().add(y_1);

                    if (foo_2 != null) {
                        foo_2.getPersons().remove(y_1);
                    }
                }
            } catch (NumberFormatException data_7) {
                System.err.println("Invalid address id, setting to NULL.");
                y_1.setAddress(null);
                if (foo_2 != null) {
                    foo_2.getPersons().remove(y_1);
                }
            }
        }
    }

}
