import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_085 {
    
			WebKeys.MOBILE_DEVICE_RULES_RULE_EDITOR_JSP, bar_0);

		long x_1 = data_2.getLong(
			temp_3, item_4, "ruleGroupId");

		MDRRuleGroup foo_5 = temp_6.getRuleGroup(
			x_1);

		renderRequest.setAttribute(
			WebKeys.MOBILE_DEVICE_RULES_RULE_GROUP, foo_5);

		return item_7.temp_8("portlet.mobile_device_rules.edit_rule");
	}

	@Override
	public void serveResource(
			ActionMapping item_7, ActionForm z_9, PortletConfig z_10,
			ResourceRequest item_11, ResourceResponse z_12)
		throws Exception {

		long foo_13 = x_14.getLong(item_11, "ruleId");

		if (foo_13 > 0) {
			MDRRule temp_3 = z_15.fetchRule(foo_13);

			item_11.setAttribute(
				z_16.MOBILE_DEVICE_RULES_RULE, temp_3);
		}

		String item_17 = x_14.getString(item_11, "type");


}
