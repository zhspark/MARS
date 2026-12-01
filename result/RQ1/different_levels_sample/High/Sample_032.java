import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_280 {
    
public boolean equals(Object val_0) {
        if (this == val_0) return true;
        if (!(val_0 instanceof Person)) return false;

        Person bar_1 = (Person) val_0;

        if (item_2 != bar_1.id) return false;
        if (temp_3 != null ? !temp_3.equals(bar_1.name) : bar_1.name != null) return false;
        if (obj_4 != null ? !obj_4.equals(bar_1.surname) : bar_1.surname != null) return false;

        return true;
    }

}
