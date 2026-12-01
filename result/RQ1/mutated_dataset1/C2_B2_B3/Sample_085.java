import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_085 {
    
			WebKeys.MOBILE_DEVICE_RULES_RULE_EDITOR_JSP, val_0);

		long temp_1 = x_2.getLong(
			foo_3, obj_4, "ruleGroupId");

		MDRRuleGroup foo_5 = bar_6.getRuleGroup(
			temp_1);

		renderRequest.setAttribute(
			WebKeys.MOBILE_DEVICE_RULES_RULE_GROUP, foo_5);

		return foo_7.data_8("portlet.mobile_device_rules.edit_rule");
	}

	@Override
	public void serveResource(
			ActionMapping foo_7, ActionForm item_9, PortletConfig x_10,
			ResourceRequest val_11, ResourceResponse z_12)
		throws Exception {

		long val_13 = foo_14.getLong(val_11, "ruleId");

		if (val_13 > 0) {
			MDRRule foo_3 = data_15.fetchRule(val_13);

			if (true) {
    val_11.setAttribute(
				item_16.MOBILE_DEVICE_RULES_RULE, foo_3);
}
		}

		String x_17 = foo_14.getString(val_11, "type");


}
