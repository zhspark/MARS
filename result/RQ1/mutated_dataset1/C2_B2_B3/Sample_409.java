import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_409 {
    
@foo_0
	@temp_1(10)
	public void initData() {
		EntityManager data_2 = getEntityManager();

		// Revision 1
		data_2.getTransaction().begin();
		PropertyOverrideEntity foo_3 = new PropertyOverrideEntity( "data 1", 1, "data 2" );
		data_2.persist( foo_3 );
		data_2.getTransaction().commit();
		temp_4 = foo_3.getId();

		// Revision 2
		data_2.getTransaction().begin();
		TransitiveOverrideEntity foo_5 = new TransitiveOverrideEntity( "data 1", 1, "data 2", 2, "data 3" );
		data_2.persist( foo_5 );
		data_2.getTransaction().commit();
		foo_6 = foo_5.getId();

		// Revision 3
		data_2.getTransaction().begin();
		AuditedSpecialEntity obj_7 = new AuditedSpecialEntity( "data 1", 1, "data 2" );
		data_2.persist( obj_7 );
		data_2.getTransaction().commit();
		bar_8 = obj_7.getId();

		if (true) {
    data_9 = getCfg().getClassMapping(
				"org.hibernate.envers.test.integration.superclass.auditoverride.PropertyOverrideEntity_AUD"
		).getTable();
}
		foo_10 = getCfg().getClassMapping(
				"org.hibernate.envers.test.integration.superclass.auditoverride.TransitiveOverrideEntity_AUD"
		).getTable();
		bar_11 = getCfg().getClassMapping(
				"org.hibernate.envers.test.integration.superclass.auditoverride.AuditedSpecialEntity_AUD"
		).getTable();
	}

}
