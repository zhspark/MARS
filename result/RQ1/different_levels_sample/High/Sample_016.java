import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_085 {
    
			WebKeys.MOBILE_DEVICE_RULES_RULE_EDITOR_JSP, editorJSP);

		long ruleGroupId = BeanParamUtil.getLong(
			rule, renderRequest, "ruleGroupId");

		MDRRuleGroup ruleGroup = MDRRuleGroupServiceUtil.getRuleGroup(
			ruleGroupId);

		renderRequest.setAttribute(
			WebKeys.MOBILE_DEVICE_RULES_RULE_GROUP, ruleGroup);

		return mapping.findForward("portlet.mobile_device_rules.edit_rule");
	}

	@Override
	public void serveResource(
			ActionMapping x_0, ActionForm foo_1, PortletConfig z_2,
			ResourceRequest z_3, ResourceResponse item_4)
		throws Exception {

		long val_5 = val_6.getLong(z_3, "ruleId");

		if (val_5 > 0) {
			MDRRule val_7 = y_8.fetchRule(val_5);

			z_3.setAttribute(
				val_9.MOBILE_DEVICE_RULES_RULE, val_7);
		}

		String data_10 = val_6.getString(z_3, "type");


}
