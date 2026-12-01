import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_386 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
@val_0
	public void testHistoryOfEdIng2() {
		SetOwnedEntity item_1 = getEntityManager().find( SetOwnedEntity.class, foo_2 );
		SetOwnedEntity x_3 = getEntityManager().find( SetOwnedEntity.class, temp_4 );

		SetOwningEntity data_5 = getAuditReader().find( SetOwningEntity.class, val_6, 1 );
		SetOwningEntity temp_7 = getAuditReader().find( SetOwningEntity.class, val_6, 2 );
		SetOwningEntity bar_8 = getAuditReader().find( SetOwningEntity.class, val_6, 3 );
		SetOwningEntity temp_9 = getAuditReader().find( SetOwningEntity.class, val_6, 4 );
		SetOwningEntity obj_10 = getAuditReader().find( SetOwningEntity.class, val_6, 5 );

		assert data_5.getReferences().equals( item_11.EMPTY_SET );
		assert temp_7.getReferences().equals( foo_12.makeSet( item_1, x_3 ) );
		assert bar_8.getReferences().equals( foo_12.makeSet( item_1, x_3 ) );
		assert temp_9.getReferences().equals( foo_12.makeSet( item_1, x_3 ) );
		assert obj_10.getReferences().equals( foo_12.makeSet( item_1, x_3 ) );
	}

}
