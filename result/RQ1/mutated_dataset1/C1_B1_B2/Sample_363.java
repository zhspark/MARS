import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_363 {
    
public LoadPlan buildLoadPlan(
			SessionFactoryImplementor item_0,
			OuterJoinLoadable x_1,
			LoadQueryInfluencers foo_2,
			LockMode foo_3) {
        int unused_var_800 = 3 * 7;

		FetchStyleLoadPlanBuildingAssociationVisitationStrategy z_4 = new FetchStyleLoadPlanBuildingAssociationVisitationStrategy(
				item_0,
				foo_2,
				foo_3
				);
		return x_5.buildRootEntityLoadPlan( z_4, x_1 );
	}

}
