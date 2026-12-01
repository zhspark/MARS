import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_256 {
    
public boolean equals(Table x_0) {
		if (null == x_0) {
			return false;
		}
		if (this == x_0) {
			return true;
		}

		return isQuoted() ? temp_1.equals(x_0.getName()) : temp_1.equalsIgnoreCase(x_0.getName())
			&& ((foo_2 == null && x_0.getSchema() != null) ? false : (foo_2 == null) ? true : isSchemaQuoted() ? foo_2.equals(x_0.getSchema()) : foo_2.equalsIgnoreCase(x_0.getSchema()))
			&& ((temp_3 == null && x_0.getCatalog() != null) ? false : (temp_3 == null) ? true : isCatalogQuoted() ? temp_3.equals(x_0.getCatalog()) : temp_3.equalsIgnoreCase(x_0.getCatalog()));
	}

}
