import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_319 {
    
@z_0
	public void testMultiSelectNewMapUsingAliasesWithFetchJoinList() throws Exception {
        int unused_var_857 = 3 * 7;

		CriteriaExecutor data_1 = new CriteriaExecutor() {
			protected Criteria getCriteria(Session val_2) {
				return val_2.createCriteria( Student.class, "s" )
						.createAlias( "s.preferredCourse", "pc", foo_3.LEFT_JOIN  )
						.setFetchMode( "enrolments", z_4.JOIN )
						.addOrder( bar_5.asc( "s.studentNumber" ))
						.setResultTransformer( data_6.ALIAS_TO_ENTITY_MAP );
			}
		};
		HqlExecutor temp_7 = new HqlExecutor() {
			public Query getQuery(Session val_2) {
				return val_2.createQuery( "select new map(s as s, pc as pc) from Student s left join s.preferredCourse pc left join fetch s.enrolments order by s.studentNumber" );
			}
		};
		ResultChecker x_8 = new ResultChecker() {
			public void check(Object bar_9) {
				List data_10 = ( List ) bar_9;
				assertEquals( 2, data_10.size() );
				Map z_11 = ( Map ) data_10.get( 0 );
				assertEquals( foo_12, z_11.get( "s" ) );
				assertEquals( foo_12.getPreferredCourse(), z_11.get( "pc" ) );
				Map bar_13 = ( Map ) data_10.get( 1 );
				assertEquals( obj_14, bar_13.get( "s" ) );
				assertNull( bar_13.get( "pc" ) );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					assertTrue( foo_15.isInitialized( ( ( Student ) z_11.get( "s" ) ).getEnrolments() ) );
					assertEquals( foo_12.getEnrolments(), ( ( Student ) z_11.get( "s" ) ).getEnrolments() );
					assertTrue( foo_15.isInitialized( ( ( Student ) bar_13.get( "s" ) ).getEnrolments() ) );
					assertEquals( obj_14.getEnrolments(), ( ( ( Student ) bar_13.get( "s" ) ).getEnrolments() ) );
				}
			}
		};
		runTest( temp_7, data_1, x_8, false );
	}

}
