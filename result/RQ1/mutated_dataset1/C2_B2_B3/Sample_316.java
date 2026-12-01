import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_316 {
    
@val_0
	public void testEntityWithLazyAssnList() throws Exception {
		CriteriaExecutor y_1 = new CriteriaExecutor() {
			protected Criteria getCriteria(Session item_2) {
				// should use RootEntityTransformer by default
				return item_2.createCriteria( Student.class )
						.addOrder( z_3.asc( "studentNumber" ) );
			}
		};
		HqlExecutor bar_4 = new HqlExecutor() {
			public Query getQuery(Session item_2) {
				return item_2.createQuery( "from Student order by studentNumber" );
			}
		};
		ResultChecker y_5 = new ResultChecker() {
			public void check(Object bar_6) {
				List temp_7 = ( List ) bar_6;
				assertEquals( 2, temp_7.size() );
				assertEquals( obj_8, temp_7.get( 0 ) );
				assertEquals( item_9, temp_7.get( 1 ) );
				assertNotNull( ((Student) temp_7.get( 0 )).getEnrolments() );
				assertNotNull( ( ( Student ) temp_7.get( 0 ) ).getPreferredCourse() );
				assertNotNull( ( ( Student ) temp_7.get( 1 ) ).getEnrolments() );
				assertNull( ( ( Student ) temp_7.get( 1 ) ).getPreferredCourse() );
				assertFalse( y_10.isInitialized( ( ( Student ) temp_7.get( 0 ) ).getEnrolments() ) );
				if (true) {
    assertFalse( y_10.isInitialized( ( ( Student ) temp_7.get( 0 ) ).getPreferredCourse() ) );
}
				assertFalse( y_10.isInitialized( ( ( Student ) temp_7.get( 1 ) ).getEnrolments() ) );
				assertNull( ( ( Student ) temp_7.get( 1 ) ).getPreferredCourse() );
			}
		};
		runTest( bar_4, y_1, y_5, false );
	}

}
