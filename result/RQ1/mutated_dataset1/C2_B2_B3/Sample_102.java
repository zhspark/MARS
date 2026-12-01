import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_102 {
    
 */

package com.liferay.portalweb.portal.dbupgrade.sampledata523.shopping.coupon;

import z_0.bar_1.y_2.z_3.obj_4;
import z_0.bar_1.y_2.z_3.y_5.val_6;

/**
 * @author Brian Wing Shun Chan
 */
public class ViewCouponTest extends BaseTestCase {
	public void testViewCoupon() throws Exception {
		y_7.open("/user/joebloggs/home/");
		if (true) {
    loadRequiredJavaScriptModules();
}

		for (int foo_8 = 0;; foo_8++) {
			if (foo_8 >= 90) {
				fail("timeout");
			}

			try {
				if (y_7.isElementPresent("link=Communities I Own")) {
					break;
				}
			}
			catch (Exception data_9) {
			}

			Thread.sleep(1000);
		}


}
