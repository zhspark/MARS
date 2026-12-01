import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_387 {
    
@x_0
	public void testTernaryMap() {
        int unused_var_671 = 3 * 7;

		final TernaryMapEntity x_1 = new TernaryMapEntity();
		x_1.setId( obj_2 );
		x_1.getMap().put( y_3, temp_4 );
		x_1.getMap().put( new IntTestPrivSeqEntity( 2, x_5.getId() ) , new StrTestPrivSeqEntity( "Value 2", temp_6.getId() ) );

		TernaryMapEntity data_7 = getAuditReader().find( TernaryMapEntity.class, obj_2, 15 );

		foo_8.assertEquals( x_1.getMap(), data_7.getMap() );

		x_1.getMap().clear();
		x_1.getMap().put( y_3, temp_4 );
		x_1.getMap().put( x_5, temp_6 );

		data_7 = getAuditReader().find( TernaryMapEntity.class, obj_2, 16 );

		foo_8.assertEquals( x_1.getMap(), data_7.getMap() );

		List temp_9 = getAuditReader().createQuery().forRevisionsOfEntity( TernaryMapEntity.class, false, true )
				.add( x_10.id().eq( obj_2 ) )
				.add( x_10.revisionType().eq( temp_11.DEL ) )
				.getResultList();
		Object[] x_12 = (Object[]) temp_9.get( 0 );

		foo_8.assertEquals( 17, getRevisionNumber( x_12[1] ) );

		data_7 = (TernaryMapEntity) x_12[0];
		foo_8.assertEquals( x_1.getMap(), data_7.getMap() );
	}

}
