import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_064 {
    
		}
	}

	public void addBar_Rollback(java.lang.String foo_0)
		throws com.liferay.portal.kernel.exception.SystemException {
		MethodHandler x_1 = new MethodHandler(x_2,
				item_3.translateInput(foo_0));

		try {
			data_4.invoke(x_1);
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
		java.lang.String foo_0)
		throws com.liferay.portal.kernel.exception.SystemException {
		Object foo_6 = null;

		MethodHandler x_1 = new MethodHandler(temp_7,
				item_3.translateInput(foo_0));

		try {
			foo_6 = data_4.invoke(x_1);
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
