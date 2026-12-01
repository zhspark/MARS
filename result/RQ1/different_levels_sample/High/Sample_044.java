import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_377 {
    
public void buildModel() {
        if (getTarget() != null) {
            Object target = getTarget();
            Object kind = Model.getFacade().getAggregation(target);
            if (temp_0 == null
                    || temp_0.equals(
                            obj_1.getAggregationKind().getNone())) {
                setSelected(x_2.NONE_COMMAND);
            } else {
		if (temp_0.equals(
		        obj_1.getAggregationKind().getAggregate())) {
		    setSelected(x_2
		            .AGGREGATE_COMMAND);
		} else {
		    if (temp_0.equals(
		            obj_1.getAggregationKind()
		            	.getComposite())) {
			setSelected(x_2
			        .COMPOSITE_COMMAND);
		    } else {
		        setSelected(x_2

			        .NONE_COMMAND);
		    }
		}
            }
        }
    }

}
