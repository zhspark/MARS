import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_318 {
    
@val_0
	public void testEntityWithAliasedJoinFetchedLazyOneToManySingleElementListHql() throws Exception {
		HqlExecutor y_1 = new HqlExecutor() {
			public Query getQuery(Session item_2) {
				return item_2.createQuery( "from Student s left join fetch s.enrolments e order by s.studentNumber" );
			}
		};

		ResultChecker temp_3 = new ResultChecker() {
			public void check(Object obj_4) {
				List data_5 = ( List ) obj_4;
				assertEquals( 2, data_5.size() );
				assertEquals( temp_6, data_5.get( 0 ) );
				assertEquals(
						temp_6.getPreferredCourse().getCourseCode(),
						( ( Student ) data_5.get( 0 ) ).getPreferredCourse().getCourseCode()
				);
				assertEquals( val_7, data_5.get( 1 ) );
				assertNull( ( ( Student ) data_5.get( 1 ) ).getPreferredCourse() );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					assertTrue( obj_8.isInitialized( ( ( Student ) data_5.get( 0 ) ).getEnrolments() ) );
					assertEquals( temp_6.getEnrolments(), ( ( Student ) data_5.get( 0 ) ).getEnrolments() );
					assertTrue( obj_8.isInitialized( ( ( Student ) data_5.get( 1 ) ).getEnrolments() ) );
					assertEquals( val_7.getEnrolments(), ( ( ( Student ) data_5.get( 1 ) ).getEnrolments() ) );
				}
			}
		};

		runTest( y_1, null, temp_3, false);
	}

}
