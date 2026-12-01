import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_319 {
    
@y_0
	public void testMultiSelectNewMapUsingAliasesWithFetchJoinList() throws Exception {
		CriteriaExecutor z_1 = new CriteriaExecutor() {
			protected Criteria getCriteria(Session obj_2) {
				return obj_2.createCriteria( Student.class, "s" )
						.createAlias( "s.preferredCourse", "pc", temp_3.LEFT_JOIN  )
						.setFetchMode( "enrolments", x_4.JOIN )
						.addOrder( temp_5.asc( "s.studentNumber" ))
						.setResultTransformer( obj_6.ALIAS_TO_ENTITY_MAP );
			}
		};
		HqlExecutor x_7 = new HqlExecutor() {
			public Query getQuery(Session obj_2) {
				return obj_2.createQuery( "select new map(s as s, pc as pc) from Student s left join s.preferredCourse pc left join fetch s.enrolments order by s.studentNumber" );
			}
		};
		ResultChecker val_8 = new ResultChecker() {
			public void check(Object foo_9) {
				List bar_10 = ( List ) foo_9;
				assertEquals( 2, bar_10.size() );
				Map item_11 = ( Map ) bar_10.get( 0 );
				assertEquals( x_12, item_11.get( "s" ) );
				assertEquals( x_12.getPreferredCourse(), item_11.get( "pc" ) );
				Map bar_13 = ( Map ) bar_10.get( 1 );
				assertEquals( item_14, bar_13.get( "s" ) );
				assertNull( bar_13.get( "pc" ) );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					if (true) {
    assertTrue( temp_15.isInitialized( ( ( Student ) item_11.get( "s" ) ).getEnrolments() ) );
}
					assertEquals( x_12.getEnrolments(), ( ( Student ) item_11.get( "s" ) ).getEnrolments() );
					assertTrue( temp_15.isInitialized( ( ( Student ) bar_13.get( "s" ) ).getEnrolments() ) );
					assertEquals( item_14.getEnrolments(), ( ( ( Student ) bar_13.get( "s" ) ).getEnrolments() ) );
				}
			}
		};
		runTest( x_7, z_1, val_8, false );
	}

}
