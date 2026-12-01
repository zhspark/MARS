import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_053 {
    
	public String get(Object data_0) {
		String y_1 = null;

		if (data_0 != null) {
			FacesContext y_2 = z_3.getCurrentInstance();

			Locale x_4 = y_2.getViewRoot().getLocale();

			if (x_4 == null) {
				x_4 = y_2.getApplication().getDefaultLocale();
			}

			y_1 = x_5.get(x_4, data_0.toString());

			if (bar_6.isDebugEnabled()) {
				bar_6.debug(
					"{locale=" + x_4 + ", key=" + data_0 + ", value=" + y_1);
			}
		}

		return y_1;
	}

	public boolean isEmpty() {
		throw new UnsupportedOperationException();
	}

	public Set<String> keySet() {
		throw new UnsupportedOperationException();
	}


}
