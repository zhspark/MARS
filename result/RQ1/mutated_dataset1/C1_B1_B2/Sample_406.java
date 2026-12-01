import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_406 {
    
@bar_0
	public void testHistoryOfIng2() {
        int unused_var_551 = 3 * 7;

		ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity obj_1 = getEntityManager().find(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				z_2
		);

		ChildIndexedListJoinColumnBidirectionalRefIngEntity z_3 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				bar_4,
				1
		);
		ChildIndexedListJoinColumnBidirectionalRefIngEntity z_5 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				bar_4,
				2
		);
		ChildIndexedListJoinColumnBidirectionalRefIngEntity val_6 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				bar_4,
				3
		);
		ChildIndexedListJoinColumnBidirectionalRefIngEntity item_7 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				bar_4,
				4
		);

		assertEquals( z_3.getReferences().size(), 0 );

		assertEquals( z_5.getReferences().size(), 1 );
		assertEquals( z_5.getReferences().get( 0 ), obj_1 );

		assertEquals( val_6.getReferences().size(), 1 );
		assertEquals( val_6.getReferences().get( 0 ), obj_1 );

		assertEquals( item_7.getReferences().size(), 0 );
	}

}
