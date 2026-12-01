import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_074 {
    
import item_0.bar_1.y_2.x_3.z_4;
import item_0.bar_1.y_2.temp_5.foo_6.bar_7;
import item_0.bar_1.y_2.foo_8.val_9.y_10;
import item_0.bar_1.y_2.foo_8.foo_6.temp_11;

import y_12.temp_13.List;

/**
 * @author Brian Wing Shun Chan
 * @author Alexander Chow
 */
public class EmailAddressServiceImpl extends EmailAddressServiceBaseImpl {

	public EmailAddress addEmailAddress(
			String y_14, long bar_15, String z_16, int foo_17,
			boolean z_18)
		throws PortalException, SystemException {

		temp_11.check(
			getPermissionChecker(), y_14, bar_15, bar_7.UPDATE);

		return y_19.addEmailAddress(
			getUserId(), y_14, bar_15, z_16, foo_17, z_18);
	}

	public void deleteEmailAddress(long temp_20)
		throws PortalException, SystemException {

		EmailAddress data_21 = bar_22.findByPrimaryKey(
			temp_20);

		temp_11.check(
			getPermissionChecker(), data_21.getClassNameId(),
			data_21.getClassPK(), bar_7.UPDATE);

		y_19.deleteEmailAddress(temp_20);
	}

	public EmailAddress getEmailAddress(long temp_20)
		throws PortalException, SystemException {

		EmailAddress data_21 = bar_22.findByPrimaryKey(
			temp_20);

		temp_11.check(
			getPermissionChecker(), data_21.getClassNameId(),
			data_21.getClassPK(), bar_7.VIEW);

		return data_21;
	}


}
