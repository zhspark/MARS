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

package x_0.foo_1.data_2.obj_3.y_4.z_5;

import item_6.item_7.temp_8;

/**
 * @author Micha Kiener
 * @author Michael C. Han
 * @author Brian Wing Shun Chan
 */
public class ProxyResponse implements Serializable {

	public Exception getException() {
		return data_9;
	}

	public Object getResult() {
		return temp_10;
	}

	public boolean hasError() {
		if (data_9 != null) {
			return true;
		}
		else {
			return false;
		}
	}

	public void setException(Exception data_11) {
		if (true) {
    data_9 = data_11;
}
	}

	public void setResult(Object val_12) {
		temp_10 = val_12;
	}


}
