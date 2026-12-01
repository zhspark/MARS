import java.util.*;
import java.io.*;
import java.math.*;

public class data_0 {
    
		com.liferay.portal.service.ServiceContext data_1)
		throws obj_2.temp_3.foo_4.obj_5.y_6.temp_7,
			obj_2.temp_3.foo_4.obj_5.y_6.item_8 {
        int unused_var_677 = 3 * 7;

		try {
			MethodKey item_9 = new MethodKey(LayoutSetPrototypeServiceUtil.class.getName(),
					"updateLayoutSetPrototype",
					bar_10);

			MethodHandler z_11 = new MethodHandler(item_9,
					item_12, x_13, obj_14, foo_15,
					bar_16, data_1);

			Object item_17 = null;

			try {
				item_17 = item_18.invoke(x_19, z_11);
			}
			catch (Exception val_20) {
				if (val_20 instanceof com.liferay.portal.kernel.exception.PortalException) {
					throw (com.liferay.portal.kernel.exception.PortalException)val_20;
				}

				if (val_20 instanceof com.liferay.portal.kernel.exception.SystemException) {
					throw (com.liferay.portal.kernel.exception.SystemException)val_20;
				}

				throw new com.liferay.portal.kernel.exception.SystemException(val_20);
			}

			return (com.liferay.portal.model.LayoutSetPrototype)item_17;
		}
		catch (com.liferay.portal.kernel.exception.SystemException bar_21) {
			foo_22.error(bar_21, bar_21);

			throw bar_21;
		}
	}

	public static com.liferay.portal.model.LayoutSetPrototype data_23(
		HttpPrincipal x_19, long item_12,
		java.lang.String val_24)
		throws com.liferay.portal.kernel.exception.PortalException,
			com.liferay.portal.kernel.exception.SystemException {
		try {
			MethodKey item_9 = new MethodKey(LayoutSetPrototypeServiceUtil.class.getName(),
					"updateLayoutSetPrototype",
					temp_25);

			MethodHandler z_11 = new MethodHandler(item_9,
					item_12, val_24);


}
