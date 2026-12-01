import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_408 {
    
@bar_0
	@obj_1(10)
	public void initData() {
		EntityManager z_2 = getEntityManager();

		EmbeddableListEntity1 bar_3 = new EmbeddableListEntity1();

		// Revision 1 (ele1: initially 1 element in both collections)
		z_2.getTransaction().begin();
		bar_3.getComponentList().add( obj_4 );
		z_2.persist( bar_3 );
		z_2.getTransaction().commit();

		// Revision (still 1) (ele1: removing non-existing element)
		z_2.getTransaction().begin();
		bar_3 = z_2.find( EmbeddableListEntity1.class, bar_3.getId() );
		bar_3.getComponentList().remove( foo_5 );
		z_2.getTransaction().commit();

		// Revision 2 (ele1: adding one element)
		z_2.getTransaction().begin();
		bar_3 = z_2.find( EmbeddableListEntity1.class, bar_3.getId() );
		bar_3.getComponentList().add( foo_5 );
		z_2.getTransaction().commit();

		// Revision 3 (ele1: adding one existing element)
		z_2.getTransaction().begin();
		bar_3 = z_2.find( EmbeddableListEntity1.class, bar_3.getId() );
		bar_3.getComponentList().add( obj_4 );
		z_2.getTransaction().commit();

		// Revision 4 (ele1: removing one existing element)
		z_2.getTransaction().begin();
		bar_3 = z_2.find( EmbeddableListEntity1.class, bar_3.getId() );
		bar_3.getComponentList().remove( foo_5 );
		z_2.getTransaction().commit();

		if (true) {
    data_6 = bar_3.getId();
}

		z_2.close();
	}

}
