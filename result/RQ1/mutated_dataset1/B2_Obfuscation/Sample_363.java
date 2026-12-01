import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_363 {
    
public LoadPlan buildLoadPlan(
			SessionFactoryImplementor data_0,
			OuterJoinLoadable obj_1,
			LoadQueryInfluencers bar_2,
			LockMode foo_3) {
		FetchStyleLoadPlanBuildingAssociationVisitationStrategy bar_4 = new FetchStyleLoadPlanBuildingAssociationVisitationStrategy(
				data_0,
				bar_2,
				foo_3
				);
		return x_5.buildRootEntityLoadPlan( bar_4, obj_1 );
	}

}
