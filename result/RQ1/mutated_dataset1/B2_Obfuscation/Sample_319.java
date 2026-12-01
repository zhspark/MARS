import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_319 {
    
@x_0
	public void testMultiSelectNewMapUsingAliasesWithFetchJoinList() throws Exception {
		CriteriaExecutor data_1 = new CriteriaExecutor() {
			protected Criteria getCriteria(Session obj_2) {
				return obj_2.createCriteria( Student.class, "s" )
						.createAlias( "s.preferredCourse", "pc", z_3.LEFT_JOIN  )
						.setFetchMode( "enrolments", y_4.JOIN )
						.addOrder( bar_5.asc( "s.studentNumber" ))
						.setResultTransformer( z_6.ALIAS_TO_ENTITY_MAP );
			}
		};
		HqlExecutor data_7 = new HqlExecutor() {
			public Query getQuery(Session obj_2) {
				return obj_2.createQuery( "select new map(s as s, pc as pc) from Student s left join s.preferredCourse pc left join fetch s.enrolments order by s.studentNumber" );
			}
		};
		ResultChecker bar_8 = new ResultChecker() {
			public void check(Object obj_9) {
				List temp_10 = ( List ) obj_9;
				assertEquals( 2, temp_10.size() );
				Map y_11 = ( Map ) temp_10.get( 0 );
				assertEquals( data_12, y_11.get( "s" ) );
				assertEquals( data_12.getPreferredCourse(), y_11.get( "pc" ) );
				Map foo_13 = ( Map ) temp_10.get( 1 );
				assertEquals( foo_14, foo_13.get( "s" ) );
				assertNull( foo_13.get( "pc" ) );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					assertTrue( y_15.isInitialized( ( ( Student ) y_11.get( "s" ) ).getEnrolments() ) );
					assertEquals( data_12.getEnrolments(), ( ( Student ) y_11.get( "s" ) ).getEnrolments() );
					assertTrue( y_15.isInitialized( ( ( Student ) foo_13.get( "s" ) ).getEnrolments() ) );
					assertEquals( foo_14.getEnrolments(), ( ( ( Student ) foo_13.get( "s" ) ).getEnrolments() ) );
				}
			}
		};
		runTest( data_7, data_1, bar_8, false );
	}

}
