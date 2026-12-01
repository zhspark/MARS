import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_406 {
    
@temp_0
	public void testHistoryOfIng2() {
		ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity x_1 = getEntityManager().find(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				foo_2
		);

		ChildIndexedListJoinColumnBidirectionalRefIngEntity data_3 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				val_4,
				1
		);
		ChildIndexedListJoinColumnBidirectionalRefIngEntity temp_5 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				val_4,
				2
		);
		ChildIndexedListJoinColumnBidirectionalRefIngEntity data_6 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				val_4,
				3
		);
		ChildIndexedListJoinColumnBidirectionalRefIngEntity foo_7 = getAuditReader().find(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				val_4,
				4
		);

		assertEquals( data_3.getReferences().size(), 0 );

		assertEquals( temp_5.getReferences().size(), 1 );
		assertEquals( temp_5.getReferences().get( 0 ), x_1 );

		assertEquals( data_6.getReferences().size(), 1 );
		assertEquals( data_6.getReferences().get( 0 ), x_1 );

		assertEquals( foo_7.getReferences().size(), 0 );
	}

}
