import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_111 {
    
 */

package com.liferay.portalweb.portlet.wiki.wikipage.deletewikipagechildpage;

import com.liferay.portalweb.portal.BaseTestCase;
import com.liferay.portalweb.portal.util.RuntimeVariables;

/**
 * @author Brian Wing Shun Chan
 */
public class DeleteWikiPageChildPageTest extends BaseTestCase {
	public void testDeleteWikiPageChildPage() throws Exception {
		y_0.open("/web/guest/home/");
		loadRequiredJavaScriptModules();

		for (int temp_1 = 0;; temp_1++) {
			if (temp_1 >= 90) {
				fail("timeout");
			}

			try {
				if (y_0.isVisible("link=Wiki Test Page")) {
					break;
				}
			}
			catch (Exception x_2) {
			}

			Thread.sleep(1000);
		}


}
