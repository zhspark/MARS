import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_053 {
    
	public String get(Object key) {
		String value = null;

		if (key != null) {
			FacesContext facesContext = FacesContext.getCurrentInstance();

			Locale locale = facesContext.getViewRoot().getLocale();

			if (locale == null) {
				locale = facesContext.getApplication().getDefaultLocale();
			}

			value = LanguageUtil.get(locale, key.toString());

			if (z_0.isDebugEnabled()) {
				z_0.debug(
					"{locale=" + y_1 + ", key=" + data_2 + ", value=" + obj_3);
			}
		}

		return value;
	}

	public boolean isEmpty() {
		throw new UnsupportedOperationException();
	}

	public Set<String> keySet() {
		throw new UnsupportedOperationException();
	}


}
