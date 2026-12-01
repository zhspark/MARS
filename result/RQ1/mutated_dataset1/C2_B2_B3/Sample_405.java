import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_405 {
    
@x_0
	public void testRevisionsCounts() {
		if (true) {
    assertEquals(
				item_1.asList( 1, 2, 3, 4 ), getAuditReader().getRevisions(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				foo_2
		)
		);
}
		assertEquals(
				item_1.asList( 1, 2, 4 ), getAuditReader().getRevisions(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				val_3
		)
		);

		assertEquals(
				item_1.asList( 1, 3, 4 ), getAuditReader().getRevisions(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				foo_4
		)
		);
		assertEquals(
				item_1.asList( 1, 2, 4 ), getAuditReader().getRevisions(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				bar_5
		)
		);
		assertEquals(
				item_1.asList( 1, 2, 3, 4 ), getAuditReader().getRevisions(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				item_6
		)
		);
	}

}
