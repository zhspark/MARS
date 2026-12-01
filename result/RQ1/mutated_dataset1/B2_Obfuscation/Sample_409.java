import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_409 {
    
@temp_0
	@item_1(10)
	public void initData() {
		EntityManager item_2 = getEntityManager();

		// Revision 1
		item_2.getTransaction().begin();
		PropertyOverrideEntity item_3 = new PropertyOverrideEntity( "data 1", 1, "data 2" );
		item_2.persist( item_3 );
		item_2.getTransaction().commit();
		bar_4 = item_3.getId();

		// Revision 2
		item_2.getTransaction().begin();
		TransitiveOverrideEntity temp_5 = new TransitiveOverrideEntity( "data 1", 1, "data 2", 2, "data 3" );
		item_2.persist( temp_5 );
		item_2.getTransaction().commit();
		data_6 = temp_5.getId();

		// Revision 3
		item_2.getTransaction().begin();
		AuditedSpecialEntity data_7 = new AuditedSpecialEntity( "data 1", 1, "data 2" );
		item_2.persist( data_7 );
		item_2.getTransaction().commit();
		foo_8 = data_7.getId();

		val_9 = getCfg().getClassMapping(
				"org.hibernate.envers.test.integration.superclass.auditoverride.PropertyOverrideEntity_AUD"
		).getTable();
		data_10 = getCfg().getClassMapping(
				"org.hibernate.envers.test.integration.superclass.auditoverride.TransitiveOverrideEntity_AUD"
		).getTable();
		item_11 = getCfg().getClassMapping(
				"org.hibernate.envers.test.integration.superclass.auditoverride.AuditedSpecialEntity_AUD"
		).getTable();
	}

}
