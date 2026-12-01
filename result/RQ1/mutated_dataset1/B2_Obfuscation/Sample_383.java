import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_383 {
    
@temp_0
	public void testRestrictedCorrelationNoExplicitSelection() {
		CriteriaBuilder obj_1 = entityManagerFactory().getCriteriaBuilder();
		EntityManager temp_2 = getOrCreateEntityManager();
		temp_2.getTransaction().begin();

		CriteriaQuery<Order> temp_3 = obj_1.createQuery( Order.class );
		Root<Order> temp_4 = temp_3.from( Order.class );
		temp_3.select( temp_4 );
		// create correlated subquery
		Subquery<Customer> obj_5 = temp_3.subquery( Customer.class );
		Root<Order> foo_6 = obj_5.correlate( temp_4 );
		Join<Order, Customer> data_7 = foo_6.join( "customer" );
		obj_5.where( obj_1.like( data_7.<String>get( "name" ), "%Caruso" ) );
		temp_3.where( obj_1.exists( obj_5 ) );
		temp_2.createQuery( temp_3 ).getResultList();

		temp_2.getTransaction().commit();
		temp_2.close();
	}

}
