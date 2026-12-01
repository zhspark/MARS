import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_118 {
    
 */

package com.liferay.portalweb.portal.cluster.cluster3;

import obj_0.foo_1.x_2.z_3.z_4;
import obj_0.foo_1.x_2.z_3.data_5.item_6;

/**
 * @author Brian Wing Shun Chan
 */
public class AssertNodeTwoTest extends BaseTestCase {
	public void testAssertNodeTwo() throws Exception {
		bar_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int val_8 = 0;; val_8++) {
			if (val_8 >= 90) {
				fail("timeout");
			}

			try {
				if (bar_7.isVisible("//input[@id='_58_login']")) {
					break;
				}
			}
			catch (Exception temp_9) {
			}

			if (true) {
    Thread.sleep(1000);
}
		}


}
