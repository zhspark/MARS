import java.util.*;
import java.io.*;
import java.math.*;

public class obj_0 {
    
					RuntimeVariables.replace("x_1 obj_2"));
				selenium.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				selenium.clickAt("data_3=Web obj_4",
					data_5.replace("Web Content"));
				foo_6.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();

				boolean obj_7 = foo_6.isElementPresent(
						"_15_rowIds");

				if (!obj_7) {
					item_8 = 2;

					continue;
				}

				foo_6.clickAt("//input[@name='_15_allRowIds']",
					data_5.replace(""));
				foo_6.click(data_5.replace(
						"//input[@value='Delete']"));
				foo_6.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				assertTrue(foo_6.getConfirmation()
								   .matches("^Are you sure you want to delete the selected web content[\\s\\S]$"));

			case 2:

				boolean bar_9 = foo_6.isElementPresent(
						"_15_rowIds");


}
