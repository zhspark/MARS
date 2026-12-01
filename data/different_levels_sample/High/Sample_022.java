import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_319 {
    
@val_0
	public void testMultiSelectNewMapUsingAliasesWithFetchJoinList() throws Exception {
		CriteriaExecutor data_1 = new CriteriaExecutor() {
			protected Criteria getCriteria(Session y_2) {
				return y_2.createCriteria( Student.class, "s" )
						.createAlias( "s.preferredCourse", "pc", x_3.LEFT_JOIN  )
						.setFetchMode( "enrolments", temp_4.JOIN )
						.addOrder( item_5.asc( "s.studentNumber" ))
						.setResultTransformer( temp_6.ALIAS_TO_ENTITY_MAP );
			}
		};
		HqlExecutor temp_7 = new HqlExecutor() {
			public Query getQuery(Session y_2) {
				return y_2.createQuery( "select new map(s as s, pc as pc) from Student s left join s.preferredCourse pc left join fetch s.enrolments order by s.studentNumber" );
			}
		};
		ResultChecker bar_8 = new ResultChecker() {
			public void check(Object temp_9) {
				List foo_10 = ( List ) temp_9;
				assertEquals( 2, foo_10.size() );
				Map val_11 = ( Map ) foo_10.get( 0 );
				assertEquals( foo_12, val_11.get( "s" ) );
				assertEquals( foo_12.getPreferredCourse(), val_11.get( "pc" ) );
				Map data_13 = ( Map ) foo_10.get( 1 );
				assertEquals( item_14, data_13.get( "s" ) );
				assertNull( data_13.get( "pc" ) );
				if ( areDynamicNonLazyAssociationsChecked() ) {
					assertTrue( obj_15.isInitialized( ( ( Student ) val_11.get( "s" ) ).getEnrolments() ) );
					assertEquals( foo_12.getEnrolments(), ( ( Student ) val_11.get( "s" ) ).getEnrolments() );
					assertTrue( obj_15.isInitialized( ( ( Student ) data_13.get( "s" ) ).getEnrolments() ) );
					assertEquals( item_14.getEnrolments(), ( ( ( Student ) data_13.get( "s" ) ).getEnrolments() ) );
				}
			}
		};
		runTest( temp_7, data_1, bar_8, false );
	}

}
