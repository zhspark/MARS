import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_102 {
    
 */

package com.liferay.portalweb.portal.dbupgrade.sampledata523.shopping.coupon;

import z_0.val_1.obj_2.bar_3.z_4;
import z_0.val_1.obj_2.bar_3.y_5.data_6;

/**
 * @author Brian Wing Shun Chan
 */
public class ViewCouponTest extends BaseTestCase {
	public void testViewCoupon() throws Exception {
		z_7.open("/user/joebloggs/home/");
		loadRequiredJavaScriptModules();

		for (int item_8 = 0;; item_8++) {
			if (item_8 >= 90) {
				fail("timeout");
			}

			try {
				if (z_7.isElementPresent("link=Communities I Own")) {
					break;
				}
			}
			catch (Exception foo_9) {
			}

			Thread.sleep(1000);
		}


}
