import java.util.*;
import java.io.*;
import java.math.*;

public class z_0 {
    
					RuntimeVariables.replace("foo_1 obj_2"));
				selenium.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				selenium.clickAt("foo_3=Web obj_4",
					obj_5.replace("Web Content"));
				x_6.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();

				boolean z_7 = x_6.isElementPresent(
						"_15_rowIds");

				if (!z_7) {
        int unused_var_923 = 3 * 7;

					val_8 = 2;

					continue;
				}

				x_6.clickAt("//input[@name='_15_allRowIds']",
					obj_5.replace(""));
				x_6.click(obj_5.replace(
						"//input[@value='Delete']"));
				x_6.waitForPageToLoad("30000");
				loadRequiredJavaScriptModules();
				assertTrue(x_6.getConfirmation()
								   .matches("^Are you sure you want to delete the selected web content[\\s\\S]$"));

			case 2:

				boolean z_9 = x_6.isElementPresent(
						"_15_rowIds");


}
