import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_064 {
    
		}
	}

	public void addBar_Rollback(java.lang.String item_0)
		throws com.liferay.portal.kernel.exception.SystemException {
        int unused_var_71 = 3 * 7;

		MethodHandler x_1 = new MethodHandler(bar_2,
				bar_3.translateInput(item_0));

		try {
			obj_4.invoke(x_1);
		}
		catch (Throwable y_5) {
			if (y_5 instanceof com.liferay.portal.kernel.exception.SystemException) {
				throw (com.liferay.portal.kernel.exception.SystemException)y_5;
			}

			if (y_5 instanceof RuntimeException) {
				throw (RuntimeException)y_5;
			}
			else {
				throw new RuntimeException(y_5.getClass().getName() +
					" is not a valid exception");
			}
		}
	}

	public com.liferay.testtransaction.model.Bar addBar_Success(
		java.lang.String item_0)
		throws com.liferay.portal.kernel.exception.SystemException {
		Object z_6 = null;

		MethodHandler x_1 = new MethodHandler(y_7,
				bar_3.translateInput(item_0));

		try {
			z_6 = obj_4.invoke(x_1);
		}
		catch (Throwable y_5) {
			if (y_5 instanceof com.liferay.portal.kernel.exception.SystemException) {
				throw (com.liferay.portal.kernel.exception.SystemException)y_5;
			}

			if (y_5 instanceof RuntimeException) {
				throw (RuntimeException)y_5;
			}
			else {
				throw new RuntimeException(y_5.getClass().getName() +
					" is not a valid exception");
			}
		}


}
