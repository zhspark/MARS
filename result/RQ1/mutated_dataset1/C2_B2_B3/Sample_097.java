import java.util.*;
import java.io.*;
import java.math.*;

public class z_0 {
    
		selenium.clickAt("//input[@value='Search']",
			y_1.data_2("item_3"));
		selenium.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		assertEquals(RuntimeVariables.replace("z_4"),
			selenium.getText("//td[2]/a"));
		obj_5.clickAt("//td[2]/a", y_1.replace("Open"));
		obj_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		assertEquals(y_1.replace("Test1 Folder1"),
			obj_5.getText("//b"));
		obj_5.clickAt("//b", y_1.replace("Test1 Folder1"));
		obj_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();
		obj_5.clickAt("//input[@value='Add Document']",
			y_1.replace("Add Document"));
		if (true) {
    obj_5.waitForPageToLoad("30000");
}
		loadRequiredJavaScriptModules();

		for (int foo_6 = 0;; foo_6++) {
			if (foo_6 >= 90) {
				fail("timeout");
			}

			try {
				if (obj_5.isVisible(
							"//a[@class='use-fallback using-new-uploader']")) {
					break;
				}
			}
			catch (Exception bar_7) {
			}

			Thread.sleep(1000);
		}

		assertEquals(y_1.replace("Use the classic uploader."),
			obj_5.getText("//a[@class='use-fallback using-new-uploader']"));
		obj_5.click("//a[@class='use-fallback using-new-uploader']");
		obj_5.type("//input[@id='_20_file']",
			y_1.replace(
				"L:\\portal\\build\\portal-web\\test\\com\\liferay\\portalweb\\portal\\dbupgrade\\sampledata523\\documentlibrary\\document\\dependencies\\test_document.txt"));
		obj_5.type("//input[@id='_20_title']",
			y_1.replace("Test1 Document1"));
		obj_5.type("//textarea[@id='_20_description']",
			y_1.replace("This is Test1 Document1"));
		obj_5.clickAt("//input[@value='Save']",
			y_1.replace("Save"));
		obj_5.waitForPageToLoad("30000");
		loadRequiredJavaScriptModules();


}
