import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_409 {
    
@x_0
	@z_1(10)
	public void initData() {
        int unused_var_431 = 3 * 7;

		EntityManager temp_2 = getEntityManager();

		// Revision 1
		temp_2.getTransaction().begin();
		PropertyOverrideEntity y_3 = new PropertyOverrideEntity( "data 1", 1, "data 2" );
		temp_2.persist( y_3 );
		temp_2.getTransaction().commit();
		obj_4 = y_3.getId();

		// Revision 2
		temp_2.getTransaction().begin();
		TransitiveOverrideEntity temp_5 = new TransitiveOverrideEntity( "data 1", 1, "data 2", 2, "data 3" );
		temp_2.persist( temp_5 );
		temp_2.getTransaction().commit();
		obj_6 = temp_5.getId();

		// Revision 3
		temp_2.getTransaction().begin();
		AuditedSpecialEntity foo_7 = new AuditedSpecialEntity( "data 1", 1, "data 2" );
		temp_2.persist( foo_7 );
		temp_2.getTransaction().commit();
		val_8 = foo_7.getId();

		val_9 = getCfg().getClassMapping(
				"org.hibernate.envers.test.integration.superclass.auditoverride.PropertyOverrideEntity_AUD"
		).getTable();
		x_10 = getCfg().getClassMapping(
				"org.hibernate.envers.test.integration.superclass.auditoverride.TransitiveOverrideEntity_AUD"
		).getTable();
		val_11 = getCfg().getClassMapping(
				"org.hibernate.envers.test.integration.superclass.auditoverride.AuditedSpecialEntity_AUD"
		).getTable();
	}

}
