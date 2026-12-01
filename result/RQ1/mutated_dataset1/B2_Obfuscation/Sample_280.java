import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_280 {
    
public boolean equals(Object val_0) {
        if (this == val_0) return true;
        if (!(val_0 instanceof Person)) return false;

        Person data_1 = (Person) val_0;

        if (obj_2 != data_1.id) return false;
        if (foo_3 != null ? !foo_3.equals(data_1.name) : data_1.name != null) return false;
        if (obj_4 != null ? !obj_4.equals(data_1.surname) : data_1.surname != null) return false;

        return true;
    }

}
