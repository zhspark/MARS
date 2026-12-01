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
		if (y_0.equals(
		        foo_1.getAggregationKind().getAggregate())) {
		    setSelected(val_2
		            .AGGREGATE_COMMAND);
		} else {
		    if (y_0.equals(
		            foo_1.getAggregationKind()
		            	.getComposite())) {
			setSelected(val_2
			        .COMPOSITE_COMMAND);
		    } else {
		        setSelected(val_2

			        .NONE_COMMAND);
		    }
		}
            }
        }
    }

}
