import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_408 {
    
@bar_0
	@val_1(10)
	public void initData() {
        int unused_var_257 = 3 * 7;

		EntityManager temp_2 = getEntityManager();

		EmbeddableListEntity1 y_3 = new EmbeddableListEntity1();

		// Revision 1 (ele1: initially 1 element in both collections)
		temp_2.getTransaction().begin();
		y_3.getComponentList().add( item_4 );
		temp_2.persist( y_3 );
		temp_2.getTransaction().commit();

		// Revision (still 1) (ele1: removing non-existing element)
		temp_2.getTransaction().begin();
		y_3 = temp_2.find( EmbeddableListEntity1.class, y_3.getId() );
		y_3.getComponentList().remove( y_5 );
		temp_2.getTransaction().commit();

		// Revision 2 (ele1: adding one element)
		temp_2.getTransaction().begin();
		y_3 = temp_2.find( EmbeddableListEntity1.class, y_3.getId() );
		y_3.getComponentList().add( y_5 );
		temp_2.getTransaction().commit();

		// Revision 3 (ele1: adding one existing element)
		temp_2.getTransaction().begin();
		y_3 = temp_2.find( EmbeddableListEntity1.class, y_3.getId() );
		y_3.getComponentList().add( item_4 );
		temp_2.getTransaction().commit();

		// Revision 4 (ele1: removing one existing element)
		temp_2.getTransaction().begin();
		y_3 = temp_2.find( EmbeddableListEntity1.class, y_3.getId() );
		y_3.getComponentList().remove( y_5 );
		temp_2.getTransaction().commit();

		z_6 = y_3.getId();

		temp_2.close();
	}

}
