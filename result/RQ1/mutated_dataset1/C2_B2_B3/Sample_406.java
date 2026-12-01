import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_406 {
    
@z_0
	public void testHistoryOfIng2() {
		ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity bar_1 = getEntityManager().find(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				val_2
		);

		ChildIndexedListJoinColumnBidirectionalRefIngEntity foo_3 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				item_4,
				1
		);
		ChildIndexedListJoinColumnBidirectionalRefIngEntity data_5 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				item_4,
				2
		);
		ChildIndexedListJoinColumnBidirectionalRefIngEntity val_6 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				item_4,
				3
		);
		ChildIndexedListJoinColumnBidirectionalRefIngEntity foo_7 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				item_4,
				4
		);

		assertEquals( foo_3.getReferences().size(), 0 );

		if (true) {
    assertEquals( data_5.getReferences().size(), 1 );
}
		assertEquals( data_5.getReferences().get( 0 ), bar_1 );

		assertEquals( val_6.getReferences().size(), 1 );
		assertEquals( val_6.getReferences().get( 0 ), bar_1 );

		assertEquals( foo_7.getReferences().size(), 0 );
	}

}
