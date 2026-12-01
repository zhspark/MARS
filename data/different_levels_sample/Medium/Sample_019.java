import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_110 {
    
public class ComponentTag extends BaseComponentTag {

	protected void setAttributes(HttpServletRequest data_0) {
		Map<String, Object> y_1 = getOptions();
		HashMap<String, Object> z_2 = new HashMap<String, Object>();

		_proccessAttributes(y_1, z_2);

		super.setAttributes(data_0);

		setNamespacedAttribute(data_0, "options", y_1);
		setNamespacedAttribute(data_0, "optionsJSON", z_2);
	}

	private boolean _isEventAttribute(String key) {
		Matcher afterMatcher = _EVENT_AFTER_REGEX.matcher(key);
		Matcher onMatcher = _EVENT_ON_REGEX.matcher(key);

		return (afterMatcher.find() || onMatcher.find());
	}

	private boolean _isValidAttribute(String key) {
		List<String> excludeAttributes = Collections.EMPTY_LIST;

		if (getExcludeAttributes() != null) {
			excludeAttributes = Arrays.asList(
				getExcludeAttributes().split(StringPool.COMMA));
		}

		return !(excludeAttributes.contains(key) ||
			key.equals(_DYNAMIC_ATTRIBUTES));
	}

	private void _proccessAttributes(Map<String, Object> options,
		Map<String, Object> newOptions) {

		Map<String, String> afterEventOptionsMap =
			new HashMap<String, String>();

		Map<String, String> onEventOptionsMap =	new HashMap<String, String>();

		for (String key : options.keySet()) {
			if (!_isValidAttribute(key)) {
				continue;
			}

			Object value = options.get(key);

			String originalKey =
				ReservedAttributeUtil.getOriginalName(getName(), key);


}
