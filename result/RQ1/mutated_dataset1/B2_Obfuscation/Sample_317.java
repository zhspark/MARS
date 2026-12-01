import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_317 {
    
@bar_0
	public void testJoinWithFetchJoinListCriteria() throws Exception {
		CriteriaExecutor obj_1 = new CriteriaExecutor() {
			protected Criteria getCriteria(Session bar_2) {
				return bar_2.createCriteria( Student.class, "s" )
						.createAlias( "s.preferredCourse", "pc", x_3.LEFT_JOIN  )
						.setFetchMode( "enrolments", val_4.JOIN )
						.addOrder( bar_5.asc( "s.studentNumber") );
			}
		};
		ResultChecker item_6 = new ResultChecker() {
			public void check(Object x_7) {
				List y_8 = ( List ) x_7;
				assertEquals( 2, y_8.size() );
				assertEquals( bar_9, y_8.get( 0 ) );
				// The following fails for criteria due to HHH-3524
				//assertEquals( yogiExpected.getPreferredCourse(), ( ( Student ) resultList.get( 0 ) ).getPreferredCourse() );
				assertEquals( bar_9.getPreferredCourse().getCourseCode(),
						( ( Student ) y_8.get( 0 ) ).getPreferredCourse().getCourseCode() );
				assertEquals( z_10, y_8.get( 1 ) );
				assertNull( ( ( Student ) y_8.get( 1 ) ).getPreferredCourse() );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					assertTrue( x_11.isInitialized( ( ( Student ) y_8.get( 0 ) ).getEnrolments() ) );
					assertEquals( bar_9.getEnrolments(), ( ( Student ) y_8.get( 0 ) ).getEnrolments() );
					assertTrue( x_11.isInitialized( ( ( Student ) y_8.get( 1 ) ).getEnrolments() ) );
					assertEquals( z_10.getEnrolments(), ( ( ( Student ) y_8.get( 1 ) ).getEnrolments() ) );
				}
			}
		};
		runTest( null, obj_1, item_6, false );
	}

}
