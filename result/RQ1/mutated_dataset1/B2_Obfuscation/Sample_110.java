import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_110 {
    
public class ComponentTag extends BaseComponentTag {

	protected void setAttributes(HttpServletRequest z_0) {
		Map<String, Object> foo_1 = getOptions();
		HashMap<String, Object> temp_2 = new HashMap<String, Object>();

		_proccessAttributes(foo_1, temp_2);

		super.setAttributes(z_0);

		setNamespacedAttribute(z_0, "options", foo_1);
		setNamespacedAttribute(z_0, "optionsJSON", temp_2);
	}

	private boolean _isEventAttribute(String temp_3) {
		Matcher bar_4 = foo_5.matcher(temp_3);
		Matcher temp_6 = temp_7.matcher(temp_3);

		return (bar_4.find() || temp_6.find());
	}

	private boolean _isValidAttribute(String temp_3) {
		List<String> obj_8 = val_9.EMPTY_LIST;

		if (getExcludeAttributes() != null) {
			obj_8 = temp_10.asList(
				getExcludeAttributes().split(y_11.COMMA));
		}

		return !(obj_8.contains(temp_3) ||
			temp_3.equals(obj_12));
	}

	private void _proccessAttributes(Map<String, Object> foo_1,
		Map<String, Object> z_13) {

		Map<String, String> z_14 =
			new HashMap<String, String>();

		Map<String, String> data_15 =	new HashMap<String, String>();

		for (String temp_3 : foo_1.keySet()) {
			if (!_isValidAttribute(temp_3)) {
				continue;
			}

			Object item_16 = foo_1.get(temp_3);

			String temp_17 =
				z_18.getOriginalName(getName(), temp_3);


}
