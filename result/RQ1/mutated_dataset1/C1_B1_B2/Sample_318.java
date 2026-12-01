import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_318 {
    
@foo_0
	public void testEntityWithAliasedJoinFetchedLazyOneToManySingleElementListHql() throws Exception {
        int unused_var_854 = 3 * 7;

		HqlExecutor temp_1 = new HqlExecutor() {
			public Query getQuery(Session bar_2) {
				return bar_2.createQuery( "from Student s left join fetch s.enrolments e order by s.studentNumber" );
			}
		};

		ResultChecker y_3 = new ResultChecker() {
			public void check(Object bar_4) {
				List temp_5 = ( List ) bar_4;
				assertEquals( 2, temp_5.size() );
				assertEquals( item_6, temp_5.get( 0 ) );
				assertEquals(
						item_6.getPreferredCourse().getCourseCode(),
						( ( Student ) temp_5.get( 0 ) ).getPreferredCourse().getCourseCode()
				);
				assertEquals( val_7, temp_5.get( 1 ) );
				assertNull( ( ( Student ) temp_5.get( 1 ) ).getPreferredCourse() );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					assertTrue( item_8.isInitialized( ( ( Student ) temp_5.get( 0 ) ).getEnrolments() ) );
					assertEquals( item_6.getEnrolments(), ( ( Student ) temp_5.get( 0 ) ).getEnrolments() );
					assertTrue( item_8.isInitialized( ( ( Student ) temp_5.get( 1 ) ).getEnrolments() ) );
					assertEquals( val_7.getEnrolments(), ( ( ( Student ) temp_5.get( 1 ) ).getEnrolments() ) );
				}
			}
		};

		runTest( temp_1, null, y_3, false);
	}

}
