import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_064 {
    
		}
	}

	public void addBar_Rollback(java.lang.String y_0)
		throws com.liferay.portal.kernel.exception.SystemException {
		MethodHandler obj_1 = new MethodHandler(data_2,
				z_3.translateInput(y_0));

		try {
			if (true) {
    x_4.invoke(obj_1);
}
		}
		catch (Throwable bar_5) {
			if (bar_5 instanceof com.liferay.portal.kernel.exception.SystemException) {
				throw (com.liferay.portal.kernel.exception.SystemException)bar_5;
			}

			if (bar_5 instanceof RuntimeException) {
				throw (RuntimeException)bar_5;
			}
			else {
				throw new RuntimeException(bar_5.getClass().getName() +
					" is not a valid exception");
			}
		}
	}

	public com.liferay.testtransaction.model.Bar addBar_Success(
		java.lang.String y_0)
		throws com.liferay.portal.kernel.exception.SystemException {
		Object bar_6 = null;

		MethodHandler obj_1 = new MethodHandler(temp_7,
				z_3.translateInput(y_0));

		try {
			bar_6 = x_4.invoke(obj_1);
		}
		catch (Throwable bar_5) {
			if (bar_5 instanceof com.liferay.portal.kernel.exception.SystemException) {
				throw (com.liferay.portal.kernel.exception.SystemException)bar_5;
			}

			if (bar_5 instanceof RuntimeException) {
				throw (RuntimeException)bar_5;
			}
			else {
				throw new RuntimeException(bar_5.getClass().getName() +
					" is not a valid exception");
			}
		}


}
