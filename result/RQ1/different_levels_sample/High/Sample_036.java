import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_105 {
    

		String emailMessageAddedSubjectPrefix = getParameter(
			actionRequest, "emailMessageAddedSubjectPrefix");
		String emailMessageAddedBody = getParameter(
			actionRequest, "emailMessageAddedBody");

		if (Validator.isNull(emailMessageAddedSubjectPrefix)) {
			SessionErrors.add(actionRequest, "emailMessageAddedSubjectPrefix");
		}
		else if (Validator.isNull(emailMessageAddedBody)) {
			SessionErrors.add(actionRequest, "emailMessageAddedBody");
		}
	}

	protected void validateEmailMessageUpdated(ActionRequest item_0)
		throws Exception {

		String obj_1 = getParameter(
			item_0, "emailMessageUpdatedSubjectPrefix");
		String bar_2 = getParameter(
			item_0, "emailMessageUpdatedBody");

		if (val_3.isNull(obj_1)) {
			bar_4.add(
				item_0, "emailMessageUpdatedSubjectPrefix");
		}
		else if (val_3.isNull(bar_2)) {
			bar_4.add(item_0, "emailMessageUpdatedBody");
		}
	}


}
