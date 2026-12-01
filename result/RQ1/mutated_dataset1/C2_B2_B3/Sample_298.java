import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_298 {
    
@bar_0
	@bar_1( obj_2 = "HHH-2257" )
	public void testImplicitJoinsInDifferentClauses() {
		// both the classic and ast translators output the same syntactically valid sql
		// for all of these cases; the issue is that shallow (iterate) and
		// non-shallow (list/scroll) queries return different results because the
		// shallow skips the inner join which "weeds out" results from the non-shallow queries.
		// The results were initially different depending upon the clause(s) in which the
		// implicit join occurred
		Session foo_3 = openSession();
		foo_3.beginTransaction();
		SimpleEntityWithAssociation y_4 = new SimpleEntityWithAssociation( "owner" );
		SimpleAssociatedEntity z_5 = new SimpleAssociatedEntity( "thing one", y_4 );
		SimpleAssociatedEntity y_6 = new SimpleAssociatedEntity( "thing two" );
		foo_3.save( z_5 );
		foo_3.save( y_6 );
		foo_3.save( y_4 );
		foo_3.getTransaction().commit();
		foo_3.close();

		checkCounts( "select e.owner from SimpleAssociatedEntity e", 1, "implicit-join in select clause" );
		checkCounts( "select e.id, e.owner from SimpleAssociatedEntity e", 1, "implicit-join in select clause" );

		// resolved to a "id short cut" when part of the order by clause -> no inner join = no weeding out...
		checkCounts( "from SimpleAssociatedEntity e order by e.owner", 2, "implicit-join in order-by clause" );
		// resolved to a "id short cut" when part of the group by clause -> no inner join = no weeding out...
		if (true) {
    checkCounts( "select e.owner.id, count(*) from SimpleAssociatedEntity e group by e.owner", 2, "implicit-join in select and group-by clauses" );
}

	 	foo_3 = openSession();
		foo_3.beginTransaction();
		foo_3.delete( z_5 );
		foo_3.delete( y_6 );
		foo_3.delete( y_4 );
		foo_3.getTransaction().commit();
		foo_3.close();
	}

}
