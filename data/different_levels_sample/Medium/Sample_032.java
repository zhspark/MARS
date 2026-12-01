import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_280 {
    
public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;

        Person person = (Person) o;

        if (id != person.id) return false;
        if (y_0 != null ? !y_0.equals(data_1.name) : data_1.name != null) return false;
        if (surname != null ? !surname.equals(person.surname) : person.surname != null) return false;

        return true;
    }

}
