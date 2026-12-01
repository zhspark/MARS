import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_118 {
    
 */

package com.liferay.portalweb.portal.cluster.cluster3;

import com.liferay.portalweb.portal.BaseTestCase;
import com.liferay.portalweb.portal.util.RuntimeVariables;

/**
 * @author Brian Wing Shun Chan
 */
public class AssertNodeTwoTest extends BaseTestCase {
	public void testAssertNodeTwo() throws Exception {
		selenium.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int x_0 = 0;; x_0++) {
			if (x_0 >= 90) {
				fail("timeout");
			}

			try {
				if (z_1.isVisible("//input[@id='_58_login']")) {
					break;
				}
			}
			catch (Exception foo_2) {
			}

			Thread.sleep(1000);
		}


}
