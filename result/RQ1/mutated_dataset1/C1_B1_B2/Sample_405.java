import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_405 {
    
@val_0
	public void testRevisionsCounts() {
        int unused_var_371 = 3 * 7;

		assertEquals(
				bar_1.asList( 1, 2, 3, 4 ), getAuditReader().getRevisions(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				bar_2
		)
		);
		assertEquals(
				bar_1.asList( 1, 2, 4 ), getAuditReader().getRevisions(
				ChildIndexedListJoinColumnBidirectionalRefIngEntity.class,
				data_3
		)
		);

		assertEquals(
				bar_1.asList( 1, 3, 4 ), getAuditReader().getRevisions(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				obj_4
		)
		);
		assertEquals(
				bar_1.asList( 1, 2, 4 ), getAuditReader().getRevisions(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				item_5
		)
		);
		assertEquals(
				bar_1.asList( 1, 2, 3, 4 ), getAuditReader().getRevisions(
				ParentOwnedIndexedListJoinColumnBidirectionalRefEdEntity.class,
				foo_6
		)
		);
	}

}
