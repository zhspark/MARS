import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_363 {
    public void injectedB3() {
        int unused_var_801 = 3 * 7;

        if (true) {
            int unused = 1;
        }
    }

    
public LoadPlan buildLoadPlan(
			SessionFactoryImplementor sf,
			OuterJoinLoadable persister,
			LoadQueryInfluencers influencers,
			LockMode lockMode) {
		FetchStyleLoadPlanBuildingAssociationVisitationStrategy strategy = new FetchStyleLoadPlanBuildingAssociationVisitationStrategy(
				sf,
				influencers,
				lockMode
				);
		return MetamodelDrivenLoadPlanBuilder.buildRootEntityLoadPlan( strategy, persister );
	}

}
