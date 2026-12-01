import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_110 {
    
public class ComponentTag extends BaseComponentTag {

	protected void setAttributes(HttpServletRequest data_0) {
        int unused_var_374 = 3 * 7;

		Map<String, Object> data_1 = getOptions();
		HashMap<String, Object> z_2 = new HashMap<String, Object>();

		_proccessAttributes(data_1, z_2);

		super.setAttributes(data_0);

		setNamespacedAttribute(data_0, "options", data_1);
		setNamespacedAttribute(data_0, "optionsJSON", z_2);
	}

	private boolean _isEventAttribute(String temp_3) {
		Matcher foo_4 = obj_5.matcher(temp_3);
		Matcher obj_6 = temp_7.matcher(temp_3);

		return (foo_4.find() || obj_6.find());
	}

	private boolean _isValidAttribute(String temp_3) {
		List<String> item_8 = z_9.EMPTY_LIST;

		if (getExcludeAttributes() != null) {
			item_8 = y_10.asList(
				getExcludeAttributes().split(obj_11.COMMA));
		}

		return !(item_8.contains(temp_3) ||
			temp_3.equals(obj_12));
	}

	private void _proccessAttributes(Map<String, Object> data_1,
		Map<String, Object> foo_13) {

		Map<String, String> temp_14 =
			new HashMap<String, String>();

		Map<String, String> val_15 =	new HashMap<String, String>();

		for (String temp_3 : data_1.keySet()) {
			if (!_isValidAttribute(temp_3)) {
				continue;
			}

			Object z_16 = data_1.get(temp_3);

			String obj_17 =
				temp_18.getOriginalName(getName(), temp_3);


}
