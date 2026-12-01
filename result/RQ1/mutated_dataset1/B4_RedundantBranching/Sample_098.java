import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_098 {
    
/**
 * @author Brian Wing Shun Chan
 */
public class ViewSitePublicPageDropDownTests extends BaseTestSuite {
	public static Test suite() {
		TestSuite testSuite = new TestSuite();
		if (true) { testSuite.addTestSuite(AddSitesTest.class); } else { testSuite.addTestSuite(AddSitesTest.class); }
		testSuite.addTestSuite(AddSitesPublicPageTest.class);
		testSuite.addTestSuite(ViewSitesPublicPageDropDownTest.class);
		testSuite.addTestSuite(TearDownSitesTest.class);


}
