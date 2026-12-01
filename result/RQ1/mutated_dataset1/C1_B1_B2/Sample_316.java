import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_316 {
    
@y_0
	public void testEntityWithLazyAssnList() throws Exception {
        int unused_var_5 = 3 * 7;

		CriteriaExecutor temp_1 = new CriteriaExecutor() {
			protected Criteria getCriteria(Session temp_2) {
				// should use RootEntityTransformer by default
				return temp_2.createCriteria( Student.class )
						.addOrder( x_3.asc( "studentNumber" ) );
			}
		};
		HqlExecutor bar_4 = new HqlExecutor() {
			public Query getQuery(Session temp_2) {
				return temp_2.createQuery( "from Student order by studentNumber" );
			}
		};
		ResultChecker bar_5 = new ResultChecker() {
			public void check(Object item_6) {
				List obj_7 = ( List ) item_6;
				assertEquals( 2, obj_7.size() );
				assertEquals( bar_8, obj_7.get( 0 ) );
				assertEquals( val_9, obj_7.get( 1 ) );
				assertNotNull( ((Student) obj_7.get( 0 )).getEnrolments() );
				assertNotNull( ( ( Student ) obj_7.get( 0 ) ).getPreferredCourse() );
				assertNotNull( ( ( Student ) obj_7.get( 1 ) ).getEnrolments() );
				assertNull( ( ( Student ) obj_7.get( 1 ) ).getPreferredCourse() );
				assertFalse( x_10.isInitialized( ( ( Student ) obj_7.get( 0 ) ).getEnrolments() ) );
				assertFalse( x_10.isInitialized( ( ( Student ) obj_7.get( 0 ) ).getPreferredCourse() ) );
				assertFalse( x_10.isInitialized( ( ( Student ) obj_7.get( 1 ) ).getEnrolments() ) );
				assertNull( ( ( Student ) obj_7.get( 1 ) ).getPreferredCourse() );
			}
		};
		runTest( bar_4, temp_1, bar_5, false );
	}

}
