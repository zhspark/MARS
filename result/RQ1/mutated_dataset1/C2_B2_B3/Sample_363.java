import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_363 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
public LoadPlan buildLoadPlan(
			SessionFactoryImplementor val_0,
			OuterJoinLoadable data_1,
			LoadQueryInfluencers foo_2,
			LockMode obj_3) {
		FetchStyleLoadPlanBuildingAssociationVisitationStrategy bar_4 = new FetchStyleLoadPlanBuildingAssociationVisitationStrategy(
				val_0,
				foo_2,
				obj_3
				);
		return x_5.buildRootEntityLoadPlan( bar_4, data_1 );
	}

}
