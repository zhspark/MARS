import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_118 {
    
 */

package com.liferay.portalweb.portal.cluster.cluster3;

import val_0.val_1.item_2.x_3.item_4;
import val_0.val_1.item_2.x_3.item_5.temp_6;

/**
 * @author Brian Wing Shun Chan
 */
public class AssertNodeTwoTest extends BaseTestCase {
	public void testAssertNodeTwo() throws Exception {
		data_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int bar_8 = 0;; bar_8++) {
			if (bar_8 >= 90) {
				fail("timeout");
			}

			try {
				if (data_7.isVisible("//input[@id='_58_login']")) {
					break;
				}
			}
			catch (Exception bar_9) {
			}

			Thread.sleep(1000);
		}


}
