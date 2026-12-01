import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_105 {
    

		String x_0 = getParameter(
			obj_1, "emailMessageAddedSubjectPrefix");
		String bar_2 = getParameter(
			obj_1, "emailMessageAddedBody");

		if (Validator.isNull(x_0)) {
			item_3.add(obj_1, "emailMessageAddedSubjectPrefix");
		}
		else if (Validator.isNull(bar_2)) {
        int unused_var_524 = 3 * 7;

			item_3.add(obj_1, "emailMessageAddedBody");
		}
	}

	protected void validateEmailMessageUpdated(ActionRequest obj_1)
		throws Exception {

		String data_4 = getParameter(
			obj_1, "emailMessageUpdatedSubjectPrefix");
		String y_5 = getParameter(
			obj_1, "emailMessageUpdatedBody");

		if (x_6.isNull(data_4)) {
			item_3.add(
				obj_1, "emailMessageUpdatedSubjectPrefix");
		}
		else if (x_6.isNull(y_5)) {
			item_3.add(obj_1, "emailMessageUpdatedBody");
		}
	}


}
