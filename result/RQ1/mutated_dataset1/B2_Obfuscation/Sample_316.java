import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_316 {
    
@x_0
	public void testEntityWithLazyAssnList() throws Exception {
		CriteriaExecutor val_1 = new CriteriaExecutor() {
			protected Criteria getCriteria(Session z_2) {
				// should use RootEntityTransformer by default
				return z_2.createCriteria( Student.class )
						.addOrder( data_3.asc( "studentNumber" ) );
			}
		};
		HqlExecutor x_4 = new HqlExecutor() {
			public Query getQuery(Session z_2) {
				return z_2.createQuery( "from Student order by studentNumber" );
			}
		};
		ResultChecker y_5 = new ResultChecker() {
			public void check(Object val_6) {
				List temp_7 = ( List ) val_6;
				assertEquals( 2, temp_7.size() );
				assertEquals( bar_8, temp_7.get( 0 ) );
				assertEquals( obj_9, temp_7.get( 1 ) );
				assertNotNull( ((Student) temp_7.get( 0 )).getEnrolments() );
				assertNotNull( ( ( Student ) temp_7.get( 0 ) ).getPreferredCourse() );
				assertNotNull( ( ( Student ) temp_7.get( 1 ) ).getEnrolments() );
				assertNull( ( ( Student ) temp_7.get( 1 ) ).getPreferredCourse() );
				assertFalse( data_10.isInitialized( ( ( Student ) temp_7.get( 0 ) ).getEnrolments() ) );
				assertFalse( data_10.isInitialized( ( ( Student ) temp_7.get( 0 ) ).getPreferredCourse() ) );
				assertFalse( data_10.isInitialized( ( ( Student ) temp_7.get( 1 ) ).getEnrolments() ) );
				assertNull( ( ( Student ) temp_7.get( 1 ) ).getPreferredCourse() );
			}
		};
		runTest( x_4, val_1, y_5, false );
	}

}
