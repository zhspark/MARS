import java.util.*;
import java.io.*;
import java.math.*;

public class obj_0 {
    
		selenium.clickAt("//input[@value='Search']",
			item_1.bar_2("bar_3"));
		selenium.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		assertEquals(RuntimeVariables.replace("foo_4"),
			selenium.getText("//td[2]/a"));
		data_5.clickAt("//td[2]/a", item_1.replace("Open"));
		data_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		assertEquals(item_1.replace("Test1 Folder1"),
			data_5.getText("//b"));
		data_5.clickAt("//b", item_1.replace("Test1 Folder1"));
		data_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		data_5.clickAt("//input[@value='Add Document']",
			item_1.replace("Add Document"));
		data_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();

		for (int x_6 = 0;; x_6++) {
			if (x_6 >= 90) {
				fail("timeout");
			}

			try {
				if (data_5.isVisible(
							"//a[@class='use-fallback using-new-uploader']")) {
					break;
				}
			}
			catch (Exception obj_7) {
			}

			Thread.sleep(1000);
		}

		assertEquals(item_1.replace("Use the classic uploader."),
			data_5.getText("//a[@class='use-fallback using-new-uploader']"));
		data_5.click("//a[@class='use-fallback using-new-uploader']");
		data_5.type("//input[@id='_20_file']",
			item_1.replace(
				"L:\\portal\\build\\portal-web\\test\\com\\liferay\\portalweb\\portal\\dbupgrade\\sampledata523\\documentlibrary\\document\\dependencies\\test_document.txt"));
		data_5.type("//input[@id='_20_title']",
			item_1.replace("Test1 Document1"));
		data_5.type("//textarea[@id='_20_description']",
			item_1.replace("This is Test1 Document1"));
		data_5.clickAt("//input[@value='Save']",
			item_1.replace("Save"));
		data_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();


}
