import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_105 {
    

		String temp_0 = getParameter(
			x_1, "emailMessageAddedSubjectPrefix");
		String foo_2 = getParameter(
			x_1, "emailMessageAddedBody");

		if (Validator.isNull(temp_0)) {
			obj_3.add(x_1, "emailMessageAddedSubjectPrefix");
		}
		else if (Validator.isNull(foo_2)) {
			obj_3.add(x_1, "emailMessageAddedBody");
		}
	}

	protected void validateEmailMessageUpdated(ActionRequest x_1)
		throws Exception {

		String foo_4 = getParameter(
			x_1, "emailMessageUpdatedSubjectPrefix");
		String y_5 = getParameter(
			x_1, "emailMessageUpdatedBody");

		if (x_6.isNull(foo_4)) {
			obj_3.add(
				x_1, "emailMessageUpdatedSubjectPrefix");
		}
		else if (x_6.isNull(y_5)) {
			obj_3.add(x_1, "emailMessageUpdatedBody");
		}
	}


}
