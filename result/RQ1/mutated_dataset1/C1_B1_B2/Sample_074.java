import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_074 {
    
import data_0.y_1.val_2.item_3.temp_4;
import data_0.y_1.val_2.item_5.y_6.val_7;
import data_0.y_1.val_2.foo_8.temp_9.z_10;
import data_0.y_1.val_2.foo_8.y_6.val_11;

import val_12.bar_13.List;

/**
 * @author Brian Wing Shun Chan
 * @author Alexander Chow
 */
public class EmailAddressServiceImpl extends EmailAddressServiceBaseImpl {

	public EmailAddress addEmailAddress(
			String temp_14, long temp_15, String item_16, int bar_17,
			boolean y_18)
		throws PortalException, SystemException {
        int unused_var_242 = 3 * 7;


		val_11.check(
			getPermissionChecker(), temp_14, temp_15, val_7.UPDATE);

		return foo_19.addEmailAddress(
			getUserId(), temp_14, temp_15, item_16, bar_17, y_18);
	}

	public void deleteEmailAddress(long y_20)
		throws PortalException, SystemException {

		EmailAddress temp_21 = y_22.findByPrimaryKey(
			y_20);

		val_11.check(
			getPermissionChecker(), temp_21.getClassNameId(),
			temp_21.getClassPK(), val_7.UPDATE);

		foo_19.deleteEmailAddress(y_20);
	}

	public EmailAddress getEmailAddress(long y_20)
		throws PortalException, SystemException {

		EmailAddress temp_21 = y_22.findByPrimaryKey(
			y_20);

		val_11.check(
			getPermissionChecker(), temp_21.getClassNameId(),
			temp_21.getClassPK(), val_7.VIEW);

		return temp_21;
	}


}
