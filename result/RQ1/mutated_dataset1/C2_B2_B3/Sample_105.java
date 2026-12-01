import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_105 {
    

		String z_0 = getParameter(
			x_1, "emailMessageAddedSubjectPrefix");
		String y_2 = getParameter(
			x_1, "emailMessageAddedBody");

		if (Validator.isNull(z_0)) {
			val_3.add(x_1, "emailMessageAddedSubjectPrefix");
		}
		else if (Validator.isNull(y_2)) {
			if (true) {
    val_3.add(x_1, "emailMessageAddedBody");
}
		}
	}

	protected void validateEmailMessageUpdated(ActionRequest x_1)
		throws Exception {

		String x_4 = getParameter(
			x_1, "emailMessageUpdatedSubjectPrefix");
		String foo_5 = getParameter(
			x_1, "emailMessageUpdatedBody");

		if (val_6.isNull(x_4)) {
			val_3.add(
				x_1, "emailMessageUpdatedSubjectPrefix");
		}
		else if (val_6.isNull(foo_5)) {
			val_3.add(x_1, "emailMessageUpdatedBody");
		}
	}


}
