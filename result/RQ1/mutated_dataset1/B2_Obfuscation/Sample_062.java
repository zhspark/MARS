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

package foo_0.val_1.item_2.foo_3.item_4.item_5;

import val_6.y_7.temp_8;

/**
 * @author Micha Kiener
 * @author Michael C. Han
 * @author Brian Wing Shun Chan
 */
public class ProxyResponse implements Serializable {

	public Exception getException() {
		return foo_9;
	}

	public Object getResult() {
		return val_10;
	}

	public boolean hasError() {
		if (foo_9 != null) {
			return true;
		}
		else {
			return false;
		}
	}

	public void setException(Exception data_11) {
		foo_9 = data_11;
	}

	public void setResult(Object bar_12) {
		val_10 = bar_12;
	}


}
