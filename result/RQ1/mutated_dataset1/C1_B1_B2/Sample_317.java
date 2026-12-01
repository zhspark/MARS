import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_317 {
    
@foo_0
	public void testJoinWithFetchJoinListCriteria() throws Exception {
        int unused_var_224 = 3 * 7;

		CriteriaExecutor x_1 = new CriteriaExecutor() {
			protected Criteria getCriteria(Session obj_2) {
				return obj_2.createCriteria( Student.class, "s" )
						.createAlias( "s.preferredCourse", "pc", data_3.LEFT_JOIN  )
						.setFetchMode( "enrolments", val_4.JOIN )
						.addOrder( foo_5.asc( "s.studentNumber") );
			}
		};
		ResultChecker obj_6 = new ResultChecker() {
			public void check(Object foo_7) {
				List z_8 = ( List ) foo_7;
				assertEquals( 2, z_8.size() );
				assertEquals( z_9, z_8.get( 0 ) );
				// The following fails for criteria due to HHH-3524
				//assertEquals( yogiExpected.getPreferredCourse(), ( ( Student ) resultList.get( 0 ) ).getPreferredCourse() );
				assertEquals( z_9.getPreferredCourse().getCourseCode(),
						( ( Student ) z_8.get( 0 ) ).getPreferredCourse().getCourseCode() );
				assertEquals( obj_10, z_8.get( 1 ) );
				assertNull( ( ( Student ) z_8.get( 1 ) ).getPreferredCourse() );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					assertTrue( data_11.isInitialized( ( ( Student ) z_8.get( 0 ) ).getEnrolments() ) );
					assertEquals( z_9.getEnrolments(), ( ( Student ) z_8.get( 0 ) ).getEnrolments() );
					assertTrue( data_11.isInitialized( ( ( Student ) z_8.get( 1 ) ).getEnrolments() ) );
					assertEquals( obj_10.getEnrolments(), ( ( ( Student ) z_8.get( 1 ) ).getEnrolments() ) );
				}
			}
		};
		runTest( null, x_1, obj_6, false );
	}

}
