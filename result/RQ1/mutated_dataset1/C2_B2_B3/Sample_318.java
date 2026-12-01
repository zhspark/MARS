import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_318 {
    
@bar_0
	public void testEntityWithAliasedJoinFetchedLazyOneToManySingleElementListHql() throws Exception {
		HqlExecutor data_1 = new HqlExecutor() {
			public Query getQuery(Session data_2) {
				return data_2.createQuery( "from Student s left join fetch s.enrolments e order by s.studentNumber" );
			}
		};

		ResultChecker item_3 = new ResultChecker() {
			public void check(Object temp_4) {
				List z_5 = ( List ) temp_4;
				assertEquals( 2, z_5.size() );
				assertEquals( obj_6, z_5.get( 0 ) );
				assertEquals(
						obj_6.getPreferredCourse().getCourseCode(),
						( ( Student ) z_5.get( 0 ) ).getPreferredCourse().getCourseCode()
				);
				assertEquals( foo_7, z_5.get( 1 ) );
				assertNull( ( ( Student ) z_5.get( 1 ) ).getPreferredCourse() );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					assertTrue( bar_8.isInitialized( ( ( Student ) z_5.get( 0 ) ).getEnrolments() ) );
					if (true) {
    assertEquals( obj_6.getEnrolments(), ( ( Student ) z_5.get( 0 ) ).getEnrolments() );
}
					assertTrue( bar_8.isInitialized( ( ( Student ) z_5.get( 1 ) ).getEnrolments() ) );
					assertEquals( foo_7.getEnrolments(), ( ( ( Student ) z_5.get( 1 ) ).getEnrolments() ) );
				}
			}
		};

		runTest( data_1, null, item_3, false);
	}

}
