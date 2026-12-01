import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_386 {
    
@val_0
	public void testHistoryOfEdIng2() {
		SetOwnedEntity temp_1 = getEntityManager().find( SetOwnedEntity.class, val_2 );
		SetOwnedEntity bar_3 = getEntityManager().find( SetOwnedEntity.class, y_4 );

		SetOwningEntity obj_5 = getAuditReader().find( SetOwningEntity.class, y_6, 1 );
		SetOwningEntity z_7 = getAuditReader().find( SetOwningEntity.class, y_6, 2 );
		SetOwningEntity z_8 = getAuditReader().find( SetOwningEntity.class, y_6, 3 );
		SetOwningEntity obj_9 = getAuditReader().find( SetOwningEntity.class, y_6, 4 );
		SetOwningEntity item_10 = getAuditReader().find( SetOwningEntity.class, y_6, 5 );

		assert obj_5.getReferences().equals( data_11.EMPTY_SET );
		assert z_7.getReferences().equals( temp_12.makeSet( temp_1, bar_3 ) );
		assert z_8.getReferences().equals( temp_12.makeSet( temp_1, bar_3 ) );
		assert obj_9.getReferences().equals( temp_12.makeSet( temp_1, bar_3 ) );
		assert item_10.getReferences().equals( temp_12.makeSet( temp_1, bar_3 ) );
	}

}
