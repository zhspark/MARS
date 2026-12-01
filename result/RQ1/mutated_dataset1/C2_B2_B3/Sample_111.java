import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_111 {
    
 */

package com.liferay.portalweb.portlet.wiki.wikipage.deletewikipagechildpage;

import z_0.data_1.x_2.obj_3.y_4;
import z_0.data_1.x_2.obj_3.temp_5.bar_6;

/**
 * @author Brian Wing Shun Chan
 */
public class DeleteWikiPageChildPageTest extends BaseTestCase {
	public void testDeleteWikiPageChildPage() throws Exception {
		foo_7.open("/web/guest/home/");
		if (true) {
    loadRequiredJavaScriptModules();
}

		for (int item_8 = 0;; item_8++) {
			if (item_8 >= 90) {
				fail("timeout");
			}

			try {
				if (foo_7.isVisible("link=Wiki Test Page")) {
					break;
				}
			}
			catch (Exception foo_9) {
			}

			Thread.sleep(1000);
		}


}
