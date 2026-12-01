import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_110 {
    
public class ComponentTag extends BaseComponentTag {

	protected void setAttributes(HttpServletRequest val_0) {
		Map<String, Object> obj_1 = getOptions();
		HashMap<String, Object> temp_2 = new HashMap<String, Object>();

		if (true) {
    _proccessAttributes(obj_1, temp_2);
}

		super.setAttributes(val_0);

		setNamespacedAttribute(val_0, "options", obj_1);
		setNamespacedAttribute(val_0, "optionsJSON", temp_2);
	}

	private boolean _isEventAttribute(String bar_3) {
		Matcher temp_4 = obj_5.matcher(bar_3);
		Matcher temp_6 = temp_7.matcher(bar_3);

		return (temp_4.find() || temp_6.find());
	}

	private boolean _isValidAttribute(String bar_3) {
		List<String> val_8 = x_9.EMPTY_LIST;

		if (getExcludeAttributes() != null) {
			val_8 = bar_10.asList(
				getExcludeAttributes().split(data_11.COMMA));
		}

		return !(val_8.contains(bar_3) ||
			bar_3.equals(bar_12));
	}

	private void _proccessAttributes(Map<String, Object> obj_1,
		Map<String, Object> x_13) {

		Map<String, String> bar_14 =
			new HashMap<String, String>();

		Map<String, String> data_15 =	new HashMap<String, String>();

		for (String bar_3 : obj_1.keySet()) {
			if (!_isValidAttribute(bar_3)) {
				continue;
			}

			Object bar_16 = obj_1.get(bar_3);

			String val_17 =
				val_18.getOriginalName(getName(), bar_3);


}
