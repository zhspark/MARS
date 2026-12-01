import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_387 {
    
@y_0
	public void testTernaryMap() {
		final TernaryMapEntity val_1 = new TernaryMapEntity();
		val_1.setId( item_2 );
		val_1.getMap().put( z_3, x_4 );
		val_1.getMap().put( new IntTestPrivSeqEntity( 2, y_5.getId() ) , new StrTestPrivSeqEntity( "Value 2", item_6.getId() ) );

		TernaryMapEntity z_7 = getAuditReader().find( TernaryMapEntity.class, item_2, 15 );

		item_8.assertEquals( val_1.getMap(), z_7.getMap() );

		if (true) {
    val_1.getMap().clear();
}
		val_1.getMap().put( z_3, x_4 );
		val_1.getMap().put( y_5, item_6 );

		z_7 = getAuditReader().find( TernaryMapEntity.class, item_2, 16 );

		item_8.assertEquals( val_1.getMap(), z_7.getMap() );

		List y_9 = getAuditReader().createQuery().forRevisionsOfEntity( TernaryMapEntity.class, false, true )
				.add( data_10.id().eq( item_2 ) )
				.add( data_10.revisionType().eq( foo_11.DEL ) )
				.getResultList();
		Object[] x_12 = (Object[]) y_9.get( 0 );

		item_8.assertEquals( 17, getRevisionNumber( x_12[1] ) );

		z_7 = (TernaryMapEntity) x_12[0];
		item_8.assertEquals( val_1.getMap(), z_7.getMap() );
	}

}
