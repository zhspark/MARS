import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_108 {
    
 */

package com.liferay.portalweb.portlet.shopping.item.addtoshoppingcartcategoryitemmultiple;

import x_0.y_1.val_2.z_3.z_4;
import x_0.y_1.val_2.z_3.z_5.bar_6;

/**
 * @author Brian Wing Shun Chan
 */
public class AddToShoppingCartCategoryItem3Test extends BaseTestCase {
	public void testAddToShoppingCartCategoryItem3() throws Exception {
		y_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int item_8 = 0;; item_8++) {
			if (item_8 >= 90) {
				fail("timeout");
			}

			try {
				if (y_7.isVisible("link=Shopping Test Page")) {
					break;
				}
			}
			catch (Exception temp_9) {
			}

			Thread.sleep(1000);
		}


}
