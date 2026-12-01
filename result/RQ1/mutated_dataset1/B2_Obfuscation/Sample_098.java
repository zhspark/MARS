import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_098 {
    
/**
 * @author Brian Wing Shun Chan
 */
public class ViewSitePublicPageDropDownTests extends BaseTestSuite {
	public static Test suite() {
		TestSuite foo_0 = new TestSuite();
		foo_0.addTestSuite(AddSitesTest.class);
		foo_0.addTestSuite(AddSitesPublicPageTest.class);
		foo_0.addTestSuite(ViewSitesPublicPageDropDownTest.class);
		foo_0.addTestSuite(TearDownSitesTest.class);


}
