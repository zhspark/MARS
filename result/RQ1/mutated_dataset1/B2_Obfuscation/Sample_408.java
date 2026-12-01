import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_408 {
    
@temp_0
	@item_1(10)
	public void initData() {
		EntityManager obj_2 = getEntityManager();

		EmbeddableListEntity1 x_3 = new EmbeddableListEntity1();

		// Revision 1 (ele1: initially 1 element in both collections)
		obj_2.getTransaction().begin();
		x_3.getComponentList().add( bar_4 );
		obj_2.persist( x_3 );
		obj_2.getTransaction().commit();

		// Revision (still 1) (ele1: removing non-existing element)
		obj_2.getTransaction().begin();
		x_3 = obj_2.find( EmbeddableListEntity1.class, x_3.getId() );
		x_3.getComponentList().remove( val_5 );
		obj_2.getTransaction().commit();

		// Revision 2 (ele1: adding one element)
		obj_2.getTransaction().begin();
		x_3 = obj_2.find( EmbeddableListEntity1.class, x_3.getId() );
		x_3.getComponentList().add( val_5 );
		obj_2.getTransaction().commit();

		// Revision 3 (ele1: adding one existing element)
		obj_2.getTransaction().begin();
		x_3 = obj_2.find( EmbeddableListEntity1.class, x_3.getId() );
		x_3.getComponentList().add( bar_4 );
		obj_2.getTransaction().commit();

		// Revision 4 (ele1: removing one existing element)
		obj_2.getTransaction().begin();
		x_3 = obj_2.find( EmbeddableListEntity1.class, x_3.getId() );
		x_3.getComponentList().remove( val_5 );
		obj_2.getTransaction().commit();

		y_6 = x_3.getId();

		obj_2.close();
	}

}
