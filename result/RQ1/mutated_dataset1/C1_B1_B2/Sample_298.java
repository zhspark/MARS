import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_298 {
    
@val_0
	@obj_1( foo_2 = "HHH-2257" )
	public void testImplicitJoinsInDifferentClauses() {
        int unused_var_470 = 3 * 7;

		// both the classic and ast translators output the same syntactically valid sql
		// for all of these cases; the issue is that shallow (iterate) and
		// non-shallow (list/scroll) queries return different results because the
		// shallow skips the inner join which "weeds out" results from the non-shallow queries.
		// The results were initially different depending upon the clause(s) in which the
		// implicit join occurred
		Session val_3 = openSession();
		val_3.beginTransaction();
		SimpleEntityWithAssociation item_4 = new SimpleEntityWithAssociation( "owner" );
		SimpleAssociatedEntity data_5 = new SimpleAssociatedEntity( "thing one", item_4 );
		SimpleAssociatedEntity bar_6 = new SimpleAssociatedEntity( "thing two" );
		val_3.save( data_5 );
		val_3.save( bar_6 );
		val_3.save( item_4 );
		val_3.getTransaction().commit();
		val_3.close();

		checkCounts( "select e.owner from SimpleAssociatedEntity e", 1, "implicit-join in select clause" );
		checkCounts( "select e.id, e.owner from SimpleAssociatedEntity e", 1, "implicit-join in select clause" );

		// resolved to a "id short cut" when part of the order by clause -> no inner join = no weeding out...
		checkCounts( "from SimpleAssociatedEntity e order by e.owner", 2, "implicit-join in order-by clause" );
		// resolved to a "id short cut" when part of the group by clause -> no inner join = no weeding out...
		checkCounts( "select e.owner.id, count(*) from SimpleAssociatedEntity e group by e.owner", 2, "implicit-join in select and group-by clauses" );

	 	val_3 = openSession();
		val_3.beginTransaction();
		val_3.delete( data_5 );
		val_3.delete( bar_6 );
		val_3.delete( item_4 );
		val_3.getTransaction().commit();
		val_3.close();
	}

}
