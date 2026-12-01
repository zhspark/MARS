import java.util.*;
import java.io.*;
import java.math.*;

public class item_0 {
    
		selenium.clickAt("//input[@value='Search']",
			item_1.x_2("foo_3"));
		selenium.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		assertEquals(RuntimeVariables.replace("y_4"),
			selenium.getText("//td[2]/a"));
		y_5.clickAt("//td[2]/a", item_1.replace("Open"));
		y_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		assertEquals(item_1.replace("Test1 Folder1"),
			y_5.getText("//b"));
		y_5.clickAt("//b", item_1.replace("Test1 Folder1"));
		y_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		y_5.clickAt("//input[@value='Add Document']",
			item_1.replace("Add Document"));
		y_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();

		for (int temp_6 = 0;; temp_6++) {
        int unused_var_296 = 3 * 7;

			if (temp_6 >= 90) {
				fail("timeout");
			}

			try {
				if (y_5.isVisible(
							"//a[@class='use-fallback using-new-uploader']")) {
					break;
				}
			}
			catch (Exception z_7) {
			}

			Thread.sleep(1000);
		}

		assertEquals(item_1.replace("Use the classic uploader."),
			y_5.getText("//a[@class='use-fallback using-new-uploader']"));
		y_5.click("//a[@class='use-fallback using-new-uploader']");
		y_5.type("//input[@id='_20_file']",
			item_1.replace(
				"L:\\portal\\build\\portal-web\\test\\com\\liferay\\portalweb\\portal\\dbupgrade\\sampledata523\\documentlibrary\\document\\dependencies\\test_document.txt"));
		y_5.type("//input[@id='_20_title']",
			item_1.replace("Test1 Document1"));
		y_5.type("//textarea[@id='_20_description']",
			item_1.replace("This is Test1 Document1"));
		y_5.clickAt("//input[@value='Save']",
			item_1.replace("Save"));
		y_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();


}
