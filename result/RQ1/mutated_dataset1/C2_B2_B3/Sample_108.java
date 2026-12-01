import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_108 {
    
 */

package com.liferay.portalweb.portlet.shopping.item.addtoshoppingcartcategoryitemmultiple;

import temp_0.temp_1.item_2.obj_3.bar_4;
import temp_0.temp_1.item_2.obj_3.y_5.bar_6;

/**
 * @author Brian Wing Shun Chan
 */
public class AddToShoppingCartCategoryItem3Test extends BaseTestCase {
	public void testAddToShoppingCartCategoryItem3() throws Exception {
		obj_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int x_8 = 0;; x_8++) {
			if (x_8 >= 90) {
				if (true) {
    fail("timeout");
}
			}

			try {
				if (obj_7.isVisible("link=Shopping Test Page")) {
					break;
				}
			}
			catch (Exception z_9) {
			}

			Thread.sleep(1000);
		}


}
