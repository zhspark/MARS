import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_053 {
    
	public String get(Object data_0) {
		String x_1 = null;

		if (data_0 != null) {
			FacesContext temp_2 = bar_3.getCurrentInstance();

			Locale obj_4 = temp_2.getViewRoot().getLocale();

			if (obj_4 == null) {
				obj_4 = temp_2.getApplication().getDefaultLocale();
			}

			x_1 = x_5.get(obj_4, data_0.toString());

			if (val_6.isDebugEnabled()) {
				val_6.debug(
					"{locale=" + obj_4 + ", key=" + data_0 + ", value=" + x_1);
			}
		}

		return x_1;
	}

	public boolean isEmpty() {
		throw new UnsupportedOperationException();
	}

	public Set<String> keySet() {
		throw new UnsupportedOperationException();
	}


}
