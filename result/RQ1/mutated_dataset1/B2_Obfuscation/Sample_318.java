import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_318 {
    
@foo_0
	public void testEntityWithAliasedJoinFetchedLazyOneToManySingleElementListHql() throws Exception {
		HqlExecutor foo_1 = new HqlExecutor() {
			public Query getQuery(Session val_2) {
				return val_2.createQuery( "from Student s left join fetch s.enrolments e order by s.studentNumber" );
			}
		};

		ResultChecker x_3 = new ResultChecker() {
			public void check(Object item_4) {
				List data_5 = ( List ) item_4;
				assertEquals( 2, data_5.size() );
				assertEquals( val_6, data_5.get( 0 ) );
				assertEquals(
						val_6.getPreferredCourse().getCourseCode(),
						( ( Student ) data_5.get( 0 ) ).getPreferredCourse().getCourseCode()
				);
				assertEquals( item_7, data_5.get( 1 ) );
				assertNull( ( ( Student ) data_5.get( 1 ) ).getPreferredCourse() );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					assertTrue( bar_8.isInitialized( ( ( Student ) data_5.get( 0 ) ).getEnrolments() ) );
					assertEquals( val_6.getEnrolments(), ( ( Student ) data_5.get( 0 ) ).getEnrolments() );
					assertTrue( bar_8.isInitialized( ( ( Student ) data_5.get( 1 ) ).getEnrolments() ) );
					assertEquals( item_7.getEnrolments(), ( ( ( Student ) data_5.get( 1 ) ).getEnrolments() ) );
				}
			}
		};

		runTest( foo_1, null, x_3, false);
	}

}
