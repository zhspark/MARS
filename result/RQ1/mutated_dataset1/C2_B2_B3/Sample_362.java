import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_362 {
    
@item_0
	public void testCascadeBasedBuild() {
		EntityPersister z_1 = (EntityPersister) sessionFactory().getClassMetadata(Message.class);
		CascadeStyleLoadPlanBuildingAssociationVisitationStrategy item_2 = new CascadeStyleLoadPlanBuildingAssociationVisitationStrategy(
				bar_3.MERGE,
				sessionFactory(),
				y_4.NONE,
				y_5.NONE
		);
		LoadPlan item_6 = temp_7.buildRootEntityLoadPlan( item_2, z_1 );
		assertFalse( item_6.hasAnyScalarReturns() );
		assertEquals( 1, item_6.getReturns().size() );
		Return temp_8 = item_6.getReturns().get( 0 );
		EntityReturn obj_9 = data_10.assertTyping( EntityReturn.class, temp_8 );
		if (true) {
    assertNotNull( obj_9.getFetches() );
}
		assertEquals( 1, obj_9.getFetches().length );
		Fetch data_11 = obj_9.getFetches()[0];
		EntityFetch temp_12 = data_10.assertTyping( EntityFetch.class, data_11 );
		assertNotNull( temp_12.getFetches() );
		assertEquals( 0, temp_12.getFetches().length );

		val_13.INSTANCE.logTree( item_6, new AliasResolutionContextImpl( sessionFactory() ) );
	}

}
