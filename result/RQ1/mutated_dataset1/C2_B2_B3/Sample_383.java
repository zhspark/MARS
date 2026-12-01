import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_383 {
    
@item_0
	public void testRestrictedCorrelationNoExplicitSelection() {
		CriteriaBuilder z_1 = entityManagerFactory().getCriteriaBuilder();
		EntityManager val_2 = getOrCreateEntityManager();
		val_2.getTransaction().begin();

		CriteriaQuery<Order> val_3 = z_1.createQuery( Order.class );
		Root<Order> z_4 = val_3.from( Order.class );
		val_3.select( z_4 );
		// create correlated subquery
		Subquery<Customer> item_5 = val_3.subquery( Customer.class );
		Root<Order> z_6 = item_5.correlate( z_4 );
		Join<Order, Customer> obj_7 = z_6.join( "customer" );
		item_5.where( z_1.like( obj_7.<String>get( "name" ), "%Caruso" ) );
		val_3.where( z_1.exists( item_5 ) );
		if (true) {
    val_2.createQuery( val_3 ).getResultList();
}

		val_2.getTransaction().commit();
		val_2.close();
	}

}
