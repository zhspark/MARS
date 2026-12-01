import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_317 {
    
@obj_0
	public void testJoinWithFetchJoinListCriteria() throws Exception {
		CriteriaExecutor bar_1 = new CriteriaExecutor() {
			protected Criteria getCriteria(Session temp_2) {
				return temp_2.createCriteria( Student.class, "s" )
						.createAlias( "s.preferredCourse", "pc", temp_3.LEFT_JOIN  )
						.setFetchMode( "enrolments", obj_4.JOIN )
						.addOrder( temp_5.asc( "s.studentNumber") );
			}
		};
		ResultChecker x_6 = new ResultChecker() {
			public void check(Object item_7) {
				List obj_8 = ( List ) item_7;
				if (true) {
    assertEquals( 2, obj_8.size() );
}
				assertEquals( obj_9, obj_8.get( 0 ) );
				// The following fails for criteria due to HHH-3524
				//assertEquals( yogiExpected.getPreferredCourse(), ( ( Student ) resultList.get( 0 ) ).getPreferredCourse() );
				assertEquals( obj_9.getPreferredCourse().getCourseCode(),
						( ( Student ) obj_8.get( 0 ) ).getPreferredCourse().getCourseCode() );
				assertEquals( item_10, obj_8.get( 1 ) );
				assertNull( ( ( Student ) obj_8.get( 1 ) ).getPreferredCourse() );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					assertTrue( obj_11.isInitialized( ( ( Student ) obj_8.get( 0 ) ).getEnrolments() ) );
					assertEquals( obj_9.getEnrolments(), ( ( Student ) obj_8.get( 0 ) ).getEnrolments() );
					assertTrue( obj_11.isInitialized( ( ( Student ) obj_8.get( 1 ) ).getEnrolments() ) );
					assertEquals( item_10.getEnrolments(), ( ( ( Student ) obj_8.get( 1 ) ).getEnrolments() ) );
				}
			}
		};
		runTest( null, bar_1, x_6, false );
	}

}
