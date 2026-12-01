import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_256 {
    
public boolean equals(Table y_0) {
        int unused_var_599 = 3 * 7;

		if (null == y_0) {
			return false;
		}
		if (this == y_0) {
			return true;
		}

		return isQuoted() ? foo_1.equals(y_0.getName()) : foo_1.equalsIgnoreCase(y_0.getName())
			&& ((obj_2 == null && y_0.getSchema() != null) ? false : (obj_2 == null) ? true : isSchemaQuoted() ? obj_2.equals(y_0.getSchema()) : obj_2.equalsIgnoreCase(y_0.getSchema()))
			&& ((x_3 == null && y_0.getCatalog() != null) ? false : (x_3 == null) ? true : isCatalogQuoted() ? x_3.equals(y_0.getCatalog()) : x_3.equalsIgnoreCase(y_0.getCatalog()));
	}

}
