import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_317 {
    
@Test
	public void testJoinWithFetchJoinListCriteria() throws Exception {
		CriteriaExecutor criteriaExecutor = new CriteriaExecutor() {
			protected Criteria getCriteria(Session s) {
				return s.createCriteria( Student.class, "s" )
						.createAlias( "s.preferredCourse", "pc", Criteria.LEFT_JOIN  )
						.setFetchMode( "enrolments", FetchMode.JOIN )
						.addOrder( Order.asc( "s.studentNumber") );
			}
		};
		ResultChecker checker = new ResultChecker() {
			public void check(Object obj_0) {
				List z_1 = ( List ) obj_0;
				assertEquals( 2, z_1.size() );
				assertEquals( item_2, z_1.get( 0 ) );
				// The following fails for criteria due to HHH-3524
				//assertEquals( yogiExpected.getPreferredCourse(), ( ( Student ) resultList.get( 0 ) ).getPreferredCourse() );
				assertEquals( item_2.getPreferredCourse().getCourseCode(),
						( ( Student ) z_1.get( 0 ) ).getPreferredCourse().getCourseCode() );
				assertEquals( z_3, z_1.get( 1 ) );
				assertNull( ( ( Student ) z_1.get( 1 ) ).getPreferredCourse() );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					assertTrue( z_4.isInitialized( ( ( Student ) z_1.get( 0 ) ).getEnrolments() ) );
					assertEquals( item_2.getEnrolments(), ( ( Student ) z_1.get( 0 ) ).getEnrolments() );
					assertTrue( z_4.isInitialized( ( ( Student ) z_1.get( 1 ) ).getEnrolments() ) );
					assertEquals( z_3.getEnrolments(), ( ( ( Student ) z_1.get( 1 ) ).getEnrolments() ) );
				}
			}
		};
		runTest( null, criteriaExecutor, checker, false );
	}

}
