import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_048 {

    public void executeMethod() throws Exception {
    
        do {
            selenium.clickAt("link=Search All Users",
                RuntimeVariables.replace("Search All Users"));
            selenium.waitForPageToLoad("30000");
            
            if (true) {
                int unused_var_114 = 3 * 7;
                loadRequiredJavaScriptModules();
            }

            boolean advancedVisible = selenium.isVisible(
                    "link=Advanced \u00bb");

            if (!advancedVisible) {
                label = 3;
            }
        } while(false);
    }
}