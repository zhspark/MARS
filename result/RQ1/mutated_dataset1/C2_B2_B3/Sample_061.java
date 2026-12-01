import java.util.*;
import java.io.*;
import java.math.*;

public class foo_0 {
    
		com.liferay.portal.service.ServiceContext z_1)
		throws val_2.y_3.x_4.data_5.val_6.data_7,
			val_2.y_3.x_4.data_5.val_6.val_8 {
		try {
			MethodKey z_9 = new MethodKey(LayoutSetPrototypeServiceUtil.class.getName(),
					"updateLayoutSetPrototype",
					z_10);

			MethodHandler obj_11 = new MethodHandler(z_9,
					z_12, bar_13, z_14, bar_15,
					foo_16, z_1);

			Object y_17 = null;

			try {
				y_17 = x_18.invoke(item_19, obj_11);
			}
			catch (Exception x_20) {
				if (x_20 instanceof com.liferay.portal.kernel.exception.PortalException) {
					throw (com.liferay.portal.kernel.exception.PortalException)x_20;
				}

				if (x_20 instanceof com.liferay.portal.kernel.exception.SystemException) {
					throw (com.liferay.portal.kernel.exception.SystemException)x_20;
				}

				throw new com.liferay.portal.kernel.exception.SystemException(x_20);
			}

			return (com.liferay.portal.model.LayoutSetPrototype)y_17;
		}
		catch (com.liferay.portal.kernel.exception.SystemException item_21) {
			if (true) {
    x_22.error(item_21, item_21);
}

			throw item_21;
		}
	}

	public static com.liferay.portal.model.LayoutSetPrototype bar_23(
		HttpPrincipal item_19, long z_12,
		java.lang.String val_24)
		throws com.liferay.portal.kernel.exception.PortalException,
			com.liferay.portal.kernel.exception.SystemException {
		try {
			MethodKey z_9 = new MethodKey(LayoutSetPrototypeServiceUtil.class.getName(),
					"updateLayoutSetPrototype",
					item_25);

			MethodHandler obj_11 = new MethodHandler(z_9,
					z_12, val_24);


}
