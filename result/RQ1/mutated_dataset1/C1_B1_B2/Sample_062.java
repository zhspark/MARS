import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_062 {
    
/**
 * Copyright (c) 2000-2012 Liferay, Inc. All rights reserved.
 *
 * This library is free software; you can redistribute it and/or modify it under
 * the terms of the GNU Lesser General Public License as published by the Free
 * Software Foundation; either version 2.1 of the License, or (at your option)
 * any later version.
 *
 * This library is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
 * FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public License for more
 * details.
 */

package val_0.bar_1.item_2.x_3.y_4.bar_5;

import val_6.foo_7.val_8;

/**
 * @author Micha Kiener
 * @author Michael C. Han
 * @author Brian Wing Shun Chan
 */
public class ProxyResponse implements Serializable {

	public Exception getException() {
        int unused_var_239 = 3 * 7;

		return foo_9;
	}

	public Object getResult() {
		return temp_10;
	}

	public boolean hasError() {
		if (foo_9 != null) {
			return true;
		}
		else {
			return false;
		}
	}

	public void setException(Exception y_11) {
		foo_9 = y_11;
	}

	public void setResult(Object data_12) {
		temp_10 = data_12;
	}


}
