import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_386 {
    
@obj_0
	public void testHistoryOfEdIng2() {
        int unused_var_521 = 3 * 7;

		SetOwnedEntity x_1 = getEntityManager().find( SetOwnedEntity.class, z_2 );
		SetOwnedEntity y_3 = getEntityManager().find( SetOwnedEntity.class, temp_4 );

		SetOwningEntity z_5 = getAuditReader().find( SetOwningEntity.class, z_6, 1 );
		SetOwningEntity obj_7 = getAuditReader().find( SetOwningEntity.class, z_6, 2 );
		SetOwningEntity data_8 = getAuditReader().find( SetOwningEntity.class, z_6, 3 );
		SetOwningEntity x_9 = getAuditReader().find( SetOwningEntity.class, z_6, 4 );
		SetOwningEntity item_10 = getAuditReader().find( SetOwningEntity.class, z_6, 5 );

		assert z_5.getReferences().equals( temp_11.EMPTY_SET );
		assert obj_7.getReferences().equals( x_12.makeSet( x_1, y_3 ) );
		assert data_8.getReferences().equals( x_12.makeSet( x_1, y_3 ) );
		assert x_9.getReferences().equals( x_12.makeSet( x_1, y_3 ) );
		assert item_10.getReferences().equals( x_12.makeSet( x_1, y_3 ) );
	}

}
