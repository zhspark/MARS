import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_280 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
public boolean equals(Object item_0) {
        if (this == item_0) return true;
        if (!(item_0 instanceof Person)) return false;

        Person data_1 = (Person) item_0;

        if (data_2 != data_1.id) return false;
        if (obj_3 != null ? !obj_3.equals(data_1.name) : data_1.name != null) return false;
        if (x_4 != null ? !x_4.equals(data_1.surname) : data_1.surname != null) return false;

        return true;
    }

}
