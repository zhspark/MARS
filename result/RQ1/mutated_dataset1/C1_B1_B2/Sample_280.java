import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_280 {
    
public boolean equals(Object val_0) {
        int unused_var_320 = 3 * 7;

        if (this == val_0) return true;
        if (!(val_0 instanceof Person)) return false;

        Person z_1 = (Person) val_0;

        if (data_2 != z_1.id) return false;
        if (z_3 != null ? !z_3.equals(z_1.name) : z_1.name != null) return false;
        if (z_4 != null ? !z_4.equals(z_1.surname) : z_1.surname != null) return false;

        return true;
    }

}
