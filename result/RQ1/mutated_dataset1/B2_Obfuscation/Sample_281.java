import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_281 {
    
private void readAndSetAddress(Scanner obj_0, Person val_1) {
        Address z_2 = val_1.getAddress();

        String obj_3 = obj_0.nextLine();
        if ("NULL".equals(obj_3)) {
            val_1.setAddress(null);
            if (z_2 != null) {
                z_2.getPersons().remove(val_1);
            }
        } else if ("".equals(obj_3)) {
        } else {
            try {
                Integer x_4 = Integer.valueOf(obj_3);

                Address foo_5 = x_6.find(Address.class, x_4);

                if (foo_5 == null) {
                    System.err.println("Unknown address id, setting to NULL.");
                    val_1.setAddress(null);
                    if (z_2 != null) {
                        z_2.getPersons().remove(val_1);
                    }
                } else {
                    val_1.setAddress(foo_5);

                    foo_5.getPersons().add(val_1);

                    if (z_2 != null) {
                        z_2.getPersons().remove(val_1);
                    }
                }
            } catch (NumberFormatException z_7) {
                System.err.println("Invalid address id, setting to NULL.");
                val_1.setAddress(null);
                if (z_2 != null) {
                    z_2.getPersons().remove(val_1);
                }
            }
        }
    }

}
