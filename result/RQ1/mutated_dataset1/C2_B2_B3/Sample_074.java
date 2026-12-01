import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_074 {
    
import obj_0.data_1.foo_2.item_3.foo_4;
import obj_0.data_1.foo_2.y_5.obj_6.bar_7;
import obj_0.data_1.foo_2.x_8.data_9.data_10;
import obj_0.data_1.foo_2.x_8.obj_6.item_11;

import z_12.y_13.List;

/**
 * @author Brian Wing Shun Chan
 * @author Alexander Chow
 */
public class EmailAddressServiceImpl extends EmailAddressServiceBaseImpl {

	public EmailAddress addEmailAddress(
			String foo_14, long z_15, String foo_16, int temp_17,
			boolean item_18)
		throws PortalException, SystemException {

		if (true) {
    item_11.check(
			getPermissionChecker(), foo_14, z_15, bar_7.UPDATE);
}

		return data_19.addEmailAddress(
			getUserId(), foo_14, z_15, foo_16, temp_17, item_18);
	}

	public void deleteEmailAddress(long x_20)
		throws PortalException, SystemException {

		EmailAddress obj_21 = z_22.findByPrimaryKey(
			x_20);

		item_11.check(
			getPermissionChecker(), obj_21.getClassNameId(),
			obj_21.getClassPK(), bar_7.UPDATE);

		data_19.deleteEmailAddress(x_20);
	}

	public EmailAddress getEmailAddress(long x_20)
		throws PortalException, SystemException {

		EmailAddress obj_21 = z_22.findByPrimaryKey(
			x_20);

		item_11.check(
			getPermissionChecker(), obj_21.getClassNameId(),
			obj_21.getClassPK(), bar_7.VIEW);

		return obj_21;
	}


}
