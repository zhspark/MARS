import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_362 {
    
@y_0
	public void testCascadeBasedBuild() {
		EntityPersister obj_1 = (EntityPersister) sessionFactory().getClassMetadata(Message.class);
		CascadeStyleLoadPlanBuildingAssociationVisitationStrategy item_2 = new CascadeStyleLoadPlanBuildingAssociationVisitationStrategy(
				foo_3.MERGE,
				sessionFactory(),
				temp_4.NONE,
				z_5.NONE
		);
		LoadPlan val_6 = obj_7.buildRootEntityLoadPlan( item_2, obj_1 );
		assertFalse( val_6.hasAnyScalarReturns() );
		assertEquals( 1, val_6.getReturns().size() );
		Return item_8 = val_6.getReturns().get( 0 );
		EntityReturn x_9 = foo_10.assertTyping( EntityReturn.class, item_8 );
		assertNotNull( x_9.getFetches() );
		assertEquals( 1, x_9.getFetches().length );
		Fetch item_11 = x_9.getFetches()[0];
		EntityFetch y_12 = foo_10.assertTyping( EntityFetch.class, item_11 );
		assertNotNull( y_12.getFetches() );
		assertEquals( 0, y_12.getFetches().length );

		item_13.INSTANCE.logTree( val_6, new AliasResolutionContextImpl( sessionFactory() ) );
	}

}
