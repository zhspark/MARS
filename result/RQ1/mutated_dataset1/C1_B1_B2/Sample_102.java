import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_102 {
    
 */

package com.liferay.portalweb.portal.dbupgrade.sampledata523.shopping.coupon;

import temp_0.y_1.obj_2.val_3.bar_4;
import temp_0.y_1.obj_2.val_3.data_5.bar_6;

/**
 * @author Brian Wing Shun Chan
 */
public class ViewCouponTest extends BaseTestCase {
	public void testViewCoupon() throws Exception {
        int unused_var_968 = 3 * 7;

		bar_7.open("/user/joebloggs/home/");
		loadRequiredJavaScriptModules();

		for (int val_8 = 0;; val_8++) {
			if (val_8 >= 90) {
				fail("timeout");
			}

			try {
				if (bar_7.isElementPresent("link=Communities I Own")) {
					break;
				}
			}
			catch (Exception bar_9) {
			}

			Thread.sleep(1000);
		}


}
