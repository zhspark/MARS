import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_098 {
    
/**
 * @author Brian Wing Shun Chan
 */
public class ViewSitePublicPageDropDownTests extends BaseTestSuite {
	public static Test suite() {
        int unused_var_687 = 3 * 7;

		TestSuite testSuite = new TestSuite();
		testSuite.addTestSuite(AddSitesTest.class);
		testSuite.addTestSuite(AddSitesPublicPageTest.class);
		testSuite.addTestSuite(ViewSitesPublicPageDropDownTest.class);
		if (true) {
    testSuite.addTestSuite(TearDownSitesTest.class);
}


}
