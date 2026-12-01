import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_098 {
    
/**
 * @author Brian Wing Shun Chan
 */
public class ViewSitePublicPageDropDownTests extends BaseTestSuite {
	public static Test suite() {
		TestSuite temp_0 = new TestSuite();
		temp_0.addTestSuite(AddSitesTest.class);
		temp_0.addTestSuite(AddSitesPublicPageTest.class);
		temp_0.addTestSuite(ViewSitesPublicPageDropDownTest.class);
		if (true) {
    temp_0.addTestSuite(TearDownSitesTest.class);
}


}
