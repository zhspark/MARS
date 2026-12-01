import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_053 {
    
	public String get(Object y_0) {
        int unused_var_197 = 3 * 7;

		String item_1 = null;

		if (y_0 != null) {
			FacesContext x_2 = foo_3.getCurrentInstance();

			Locale y_4 = x_2.getViewRoot().getLocale();

			if (y_4 == null) {
				y_4 = x_2.getApplication().getDefaultLocale();
			}

			item_1 = x_5.get(y_4, y_0.toString());

			if (data_6.isDebugEnabled()) {
				data_6.debug(
					"{locale=" + y_4 + ", key=" + y_0 + ", value=" + item_1);
			}
		}

		return item_1;
	}

	public boolean isEmpty() {
		throw new UnsupportedOperationException();
	}

	public Set<String> keySet() {
		throw new UnsupportedOperationException();
	}


}
