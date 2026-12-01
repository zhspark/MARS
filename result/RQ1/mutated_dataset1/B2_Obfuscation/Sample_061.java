import java.util.*;
import java.io.*;
import java.math.*;

public class foo_0 {
    
		com.liferay.portal.service.ServiceContext item_1)
		throws item_2.data_3.x_4.x_5.val_6.data_7,
			item_2.data_3.x_4.x_5.val_6.val_8 {
		try {
			MethodKey z_9 = new MethodKey(LayoutSetPrototypeServiceUtil.class.getName(),
					"updateLayoutSetPrototype",
					y_10);

			MethodHandler obj_11 = new MethodHandler(z_9,
					temp_12, z_13, bar_14, y_15,
					val_16, item_1);

			Object x_17 = null;

			try {
				x_17 = z_18.invoke(z_19, obj_11);
			}
			catch (Exception z_20) {
				if (z_20 instanceof com.liferay.portal.kernel.exception.PortalException) {
					throw (com.liferay.portal.kernel.exception.PortalException)z_20;
				}

				if (z_20 instanceof com.liferay.portal.kernel.exception.SystemException) {
					throw (com.liferay.portal.kernel.exception.SystemException)z_20;
				}

				throw new com.liferay.portal.kernel.exception.SystemException(z_20);
			}

			return (com.liferay.portal.model.LayoutSetPrototype)x_17;
		}
		catch (com.liferay.portal.kernel.exception.SystemException x_21) {
			temp_22.error(x_21, x_21);

			throw x_21;
		}
	}

	public static com.liferay.portal.model.LayoutSetPrototype data_23(
		HttpPrincipal z_19, long temp_12,
		java.lang.String foo_24)
		throws com.liferay.portal.kernel.exception.PortalException,
			com.liferay.portal.kernel.exception.SystemException {
		try {
			MethodKey z_9 = new MethodKey(LayoutSetPrototypeServiceUtil.class.getName(),
					"updateLayoutSetPrototype",
					item_25);

			MethodHandler obj_11 = new MethodHandler(z_9,
					temp_12, foo_24);


}
