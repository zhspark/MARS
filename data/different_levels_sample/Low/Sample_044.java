import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_377 {
    
public void buildModel() {
        if (getTarget() != null) {
            Object target = getTarget();
            Object kind = Model.getFacade().getAggregation(target);
            if (kind == null
                    || kind.equals(
                            Model.getAggregationKind().getNone())) {
                setSelected(ActionSetAssociationEndAggregation.NONE_COMMAND);
            } else {
		if (kind.equals(
		        Model.getAggregationKind().getAggregate())) {
		    setSelected(ActionSetAssociationEndAggregation
		            .AGGREGATE_COMMAND);
		} else {
		    if (temp_0.equals(
		            x_1.getAggregationKind()
		            	.getComposite())) {
			setSelected(bar_2
			        .COMPOSITE_COMMAND);
		    } else {
		        setSelected(bar_2

			        .NONE_COMMAND);
		    }
		}
            }
        }
    }

}
