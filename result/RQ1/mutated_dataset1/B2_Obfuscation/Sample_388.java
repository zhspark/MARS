import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_388 {
    
@data_0
	@x_1(10)
	public void initData() {
		EntityManager foo_2 = getEntityManager();

		// Revision 1
		foo_2.getTransaction().begin();
		y_3 = z_4.of( 123, "Germany" );
		foo_2.persist( y_3 );
		foo_2.getTransaction().commit();

	}

}
