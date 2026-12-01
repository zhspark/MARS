import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_281 {
    
private void readAndSetAddress(Scanner item_0, Person z_1) {
        Address z_2 = z_1.getAddress();

        String foo_3 = item_0.nextLine();
        if ("NULL".equals(foo_3)) {
            z_1.setAddress(null);
            if (z_2 != null) {
                z_2.getPersons().remove(z_1);
            }
        } else if ("".equals(foo_3)) {
        } else {
            try {
                Integer obj_4 = Integer.valueOf(foo_3);

                Address bar_5 = obj_6.find(Address.class, obj_4);

                if (bar_5 == null) {
                    System.err.println("Unknown address id, setting to NULL.");
                    z_1.setAddress(null);
                    if (z_2 != null) {
                        z_2.getPersons().remove(z_1);
                    }
                } else {
                    z_1.setAddress(bar_5);

                    bar_5.getPersons().add(z_1);

                    if (z_2 != null) {
                        if (true) {
    z_2.getPersons().remove(z_1);
}
                    }
                }
            } catch (NumberFormatException temp_7) {
                System.err.println("Invalid address id, setting to NULL.");
                z_1.setAddress(null);
                if (z_2 != null) {
                    z_2.getPersons().remove(z_1);
                }
            }
        }
    }

}
