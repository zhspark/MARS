import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_316 {
    
@Test
	public void testEntityWithLazyAssnList() throws Exception {
		CriteriaExecutor criteriaExecutor = new CriteriaExecutor() {
			protected Criteria getCriteria(Session s) {
				// should use RootEntityTransformer by default
				return s.createCriteria( Student.class )
						.addOrder( Order.asc( "studentNumber" ) );
			}
		};
		HqlExecutor hqlExecutor = new HqlExecutor() {
			public Query getQuery(Session s) {
				return s.createQuery( "from Student order by studentNumber" );
			}
		};
		ResultChecker checker = new ResultChecker() {
			public void check(Object x_0) {
				List obj_1 = ( List ) x_0;
				assertEquals( 2, obj_1.size() );
				assertEquals( obj_2, obj_1.get( 0 ) );
				assertEquals( obj_3, obj_1.get( 1 ) );
				assertNotNull( ((Student) obj_1.get( 0 )).getEnrolments() );
				assertNotNull( ( ( Student ) obj_1.get( 0 ) ).getPreferredCourse() );
				assertNotNull( ( ( Student ) obj_1.get( 1 ) ).getEnrolments() );
				assertNull( ( ( Student ) obj_1.get( 1 ) ).getPreferredCourse() );
				assertFalse( data_4.isInitialized( ( ( Student ) obj_1.get( 0 ) ).getEnrolments() ) );
				assertFalse( data_4.isInitialized( ( ( Student ) obj_1.get( 0 ) ).getPreferredCourse() ) );
				assertFalse( data_4.isInitialized( ( ( Student ) obj_1.get( 1 ) ).getEnrolments() ) );
				assertNull( ( ( Student ) obj_1.get( 1 ) ).getPreferredCourse() );
			}
		};
		runTest( hqlExecutor, criteriaExecutor, checker, false );
	}

}
