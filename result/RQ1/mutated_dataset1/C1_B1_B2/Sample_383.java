import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_383 {
    
@obj_0
	public void testRestrictedCorrelationNoExplicitSelection() {
        int unused_var_167 = 3 * 7;

		CriteriaBuilder data_1 = entityManagerFactory().getCriteriaBuilder();
		EntityManager temp_2 = getOrCreateEntityManager();
		temp_2.getTransaction().begin();

		CriteriaQuery<Order> obj_3 = data_1.createQuery( Order.class );
		Root<Order> bar_4 = obj_3.from( Order.class );
		obj_3.select( bar_4 );
		// create correlated subquery
		Subquery<Customer> data_5 = obj_3.subquery( Customer.class );
		Root<Order> data_6 = data_5.correlate( bar_4 );
		Join<Order, Customer> temp_7 = data_6.join( "customer" );
		data_5.where( data_1.like( temp_7.<String>get( "name" ), "%Caruso" ) );
		obj_3.where( data_1.exists( data_5 ) );
		temp_2.createQuery( obj_3 ).getResultList();

		temp_2.getTransaction().commit();
		temp_2.close();
	}

}
