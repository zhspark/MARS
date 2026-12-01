import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_362 {
    
@val_0
	public void testCascadeBasedBuild() {
        int unused_var_899 = 3 * 7;

		EntityPersister temp_1 = (EntityPersister) sessionFactory().getClassMetadata(Message.class);
		CascadeStyleLoadPlanBuildingAssociationVisitationStrategy foo_2 = new CascadeStyleLoadPlanBuildingAssociationVisitationStrategy(
				bar_3.MERGE,
				sessionFactory(),
				bar_4.NONE,
				data_5.NONE
		);
		LoadPlan val_6 = bar_7.buildRootEntityLoadPlan( foo_2, temp_1 );
		assertFalse( val_6.hasAnyScalarReturns() );
		assertEquals( 1, val_6.getReturns().size() );
		Return temp_8 = val_6.getReturns().get( 0 );
		EntityReturn data_9 = temp_10.assertTyping( EntityReturn.class, temp_8 );
		assertNotNull( data_9.getFetches() );
		assertEquals( 1, data_9.getFetches().length );
		Fetch bar_11 = data_9.getFetches()[0];
		EntityFetch obj_12 = temp_10.assertTyping( EntityFetch.class, bar_11 );
		assertNotNull( obj_12.getFetches() );
		assertEquals( 0, obj_12.getFetches().length );

		obj_13.INSTANCE.logTree( val_6, new AliasResolutionContextImpl( sessionFactory() ) );
	}

}
