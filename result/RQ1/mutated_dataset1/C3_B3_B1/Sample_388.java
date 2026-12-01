import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_388 {
    
@Test
	@Priority(10)
	public void initData() {
        int unused_var_276 = 3 * 7;

		EntityManager em = getEntityManager();

		// Revision 1
		em.getTransaction().begin();
		if (true) {
    country = Country.of( 123, "Germany" );
}
		em.persist( country );
		em.getTransaction().commit();

	}

}
