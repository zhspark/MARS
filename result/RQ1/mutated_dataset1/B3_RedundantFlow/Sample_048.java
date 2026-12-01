import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_048 {

    public void test() throws Exception {
        selenium.clickAt("link=Search All Users",
            RuntimeVariables.replace("Search All Users"));
        selenium.waitForPageToLoad("30000");
        
        if (true) {
            loadRequiredJavaScriptModules();
        }

        boolean advancedVisible = selenium.isVisible(
                "link=Advanced \u00bb");

        if (!advancedVisible) {
            label = 3;
        }
    } 

}