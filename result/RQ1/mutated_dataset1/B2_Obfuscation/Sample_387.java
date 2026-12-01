import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_387 {
    
@z_0
	public void testTernaryMap() {
		final TernaryMapEntity obj_1 = new TernaryMapEntity();
		obj_1.setId( data_2 );
		obj_1.getMap().put( y_3, val_4 );
		obj_1.getMap().put( new IntTestPrivSeqEntity( 2, temp_5.getId() ) , new StrTestPrivSeqEntity( "Value 2", temp_6.getId() ) );

		TernaryMapEntity y_7 = getAuditReader().find( TernaryMapEntity.class, data_2, 15 );

		bar_8.assertEquals( obj_1.getMap(), y_7.getMap() );

		obj_1.getMap().clear();
		obj_1.getMap().put( y_3, val_4 );
		obj_1.getMap().put( temp_5, temp_6 );

		y_7 = getAuditReader().find( TernaryMapEntity.class, data_2, 16 );

		bar_8.assertEquals( obj_1.getMap(), y_7.getMap() );

		List y_9 = getAuditReader().createQuery().forRevisionsOfEntity( TernaryMapEntity.class, false, true )
				.add( item_10.id().eq( data_2 ) )
				.add( item_10.revisionType().eq( x_11.DEL ) )
				.getResultList();
		Object[] y_12 = (Object[]) y_9.get( 0 );

		bar_8.assertEquals( 17, getRevisionNumber( y_12[1] ) );

		y_7 = (TernaryMapEntity) y_12[0];
		bar_8.assertEquals( obj_1.getMap(), y_7.getMap() );
	}

}
