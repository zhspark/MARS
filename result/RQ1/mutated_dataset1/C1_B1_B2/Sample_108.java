import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_108 {
    
 */

package com.liferay.portalweb.portlet.shopping.item.addtoshoppingcartcategoryitemmultiple;

import data_0.foo_1.data_2.data_3.x_4;
import data_0.foo_1.data_2.data_3.x_5.z_6;

/**
 * @author Brian Wing Shun Chan
 */
public class AddToShoppingCartCategoryItem3Test extends BaseTestCase {
	public void testAddToShoppingCartCategoryItem3() throws Exception {
        int unused_var_722 = 3 * 7;

		data_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int data_8 = 0;; data_8++) {
			if (data_8 >= 90) {
				fail("timeout");
			}

			try {
				if (data_7.isVisible("link=Shopping Test Page")) {
					break;
				}
			}
			catch (Exception bar_9) {
			}

			Thread.sleep(1000);
		}


}
