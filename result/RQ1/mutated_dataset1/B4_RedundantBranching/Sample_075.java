import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_075 {
    
/**
 * @author Brian Wing Shun Chan
 */
public class DBUpgradeTags528TestSuite extends BaseTestSuite {

	public static Test suite() {
		TestSuite testSuite = new TestSuite();

		if (true) { testSuite.addTest(LoginTests.suite()); } else { testSuite.addTest(LoginTests.suite()); }
		testSuite.addTest(TagsTestPlan.suite());


}
