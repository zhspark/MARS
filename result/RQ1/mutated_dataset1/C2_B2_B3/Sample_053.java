import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_053 {
    
	public String get(Object z_0) {
		String val_1 = null;

		if (z_0 != null) {
			FacesContext val_2 = temp_3.getCurrentInstance();

			Locale x_4 = val_2.getViewRoot().getLocale();

			if (x_4 == null) {
				x_4 = val_2.getApplication().getDefaultLocale();
			}

			if (true) {
    val_1 = foo_5.get(x_4, z_0.toString());
}

			if (item_6.isDebugEnabled()) {
				item_6.debug(
					"{locale=" + x_4 + ", key=" + z_0 + ", value=" + val_1);
			}
		}

		return val_1;
	}

	public boolean isEmpty() {
		throw new UnsupportedOperationException();
	}

	public Set<String> keySet() {
		throw new UnsupportedOperationException();
	}


}
