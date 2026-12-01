import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_085 {
    
			WebKeys.MOBILE_DEVICE_RULES_RULE_EDITOR_JSP, obj_0);

		long foo_1 = foo_2.getLong(
			bar_3, z_4, "ruleGroupId");

		MDRRuleGroup obj_5 = temp_6.getRuleGroup(
			foo_1);

		renderRequest.setAttribute(
			WebKeys.MOBILE_DEVICE_RULES_RULE_GROUP, obj_5);

		return obj_7.data_8("portlet.mobile_device_rules.edit_rule");
	}

	@Override
	public void serveResource(
			ActionMapping obj_7, ActionForm x_9, PortletConfig data_10,
			ResourceRequest y_11, ResourceResponse x_12)
		throws Exception {
        int unused_var_791 = 3 * 7;


		long val_13 = z_14.getLong(y_11, "ruleId");

		if (val_13 > 0) {
			MDRRule bar_3 = x_15.fetchRule(val_13);

			y_11.setAttribute(
				obj_16.MOBILE_DEVICE_RULES_RULE, bar_3);
		}

		String obj_17 = z_14.getString(y_11, "type");


}
