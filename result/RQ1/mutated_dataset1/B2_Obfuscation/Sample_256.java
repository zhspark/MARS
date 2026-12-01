import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_256 {
    
public boolean equals(Table data_0) {
		if (null == data_0) {
			return false;
		}
		if (this == data_0) {
			return true;
		}

		return isQuoted() ? val_1.equals(data_0.getName()) : val_1.equalsIgnoreCase(data_0.getName())
			&& ((y_2 == null && data_0.getSchema() != null) ? false : (y_2 == null) ? true : isSchemaQuoted() ? y_2.equals(data_0.getSchema()) : y_2.equalsIgnoreCase(data_0.getSchema()))
			&& ((data_3 == null && data_0.getCatalog() != null) ? false : (data_3 == null) ? true : isCatalogQuoted() ? data_3.equals(data_0.getCatalog()) : data_3.equalsIgnoreCase(data_0.getCatalog()));
	}

}
