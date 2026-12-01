import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_111 {
    
 */

package com.liferay.portalweb.portlet.wiki.wikipage.deletewikipagechildpage;

import obj_0.z_1.data_2.x_3.z_4;
import obj_0.z_1.data_2.x_3.foo_5.val_6;

/**
 * @author Brian Wing Shun Chan
 */
public class DeleteWikiPageChildPageTest extends BaseTestCase {
	public void testDeleteWikiPageChildPage() throws Exception {
		foo_7.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int bar_8 = 0;; bar_8++) {
			if (bar_8 >= 90) {
				fail("timeout");
			}

			try {
				if (foo_7.isVisible("link=Wiki Test Page")) {
					break;
				}
			}
			catch (Exception obj_9) {
			}

			Thread.sleep(1000);
		}


}
