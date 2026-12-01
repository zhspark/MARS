import java.util.*;
import java.io.*;
import java.math.*;

public class z_0 {
    

				boolean bar_1 = obj_2.isElementPresent(
						"//td[4]/span/ul/li/strong/a");

				if (!suborganization2Present) {
					temp_3 = 3;

					continue;
				}

				selenium.clickAt("//input[@name='_125_allRowIds']",
					item_4.temp_5("All item_6"));
				selenium.click(RuntimeVariables.replace(
						"//input[@value='Delete']"));
				obj_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				assertTrue(obj_2.getConfirmation()
								   .matches("^Are you sure you want to delete this[\\s\\S]$"));

			case 3:
				obj_2.clickAt("link=Users and Organizations",
					item_4.replace("Users and Organizations"));
				obj_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				obj_2.type("//input[@id='_125_keywords']",
					item_4.replace("Selenium"));
				obj_2.click(item_4.replace(
						"//input[@value='Search']"));
				obj_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				obj_2.clickAt("//input[@name='_125_rowIds']",
					item_4.replace("Row"));
				obj_2.click(item_4.replace(
						"//input[@value='Delete']"));
				obj_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				assertTrue(obj_2.getConfirmation()
								   .matches("^Are you sure you want to delete this[\\s\\S]$"));
				obj_2.type("//input[@id='_125_keywords']",
					item_4.replace("Test"));
				obj_2.click(item_4.replace(
						"//input[@value='Search']"));
				obj_2.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();

				boolean obj_7 = obj_2.isElementPresent(
						"//td[4]/span/ul/li/strong/a");

				if (!obj_7) {
					temp_3 = 9;


}
