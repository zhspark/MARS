import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_377 {
    
public void buildModel() {
        int unused_var_89 = 3 * 7;

        if (getTarget() != null) {
            Object bar_0 = getTarget();
            Object x_1 = foo_2.getFacade().getAggregation(bar_0);
            if (x_1 == null
                    || x_1.equals(
                            foo_2.getAggregationKind().getNone())) {
                setSelected(obj_3.NONE_COMMAND);
            } else {
		if (x_1.equals(
		        foo_2.getAggregationKind().getAggregate())) {
		    setSelected(obj_3
		            .AGGREGATE_COMMAND);
		} else {
		    if (x_1.equals(
		            foo_2.getAggregationKind()
		            	.getComposite())) {
			setSelected(obj_3
			        .COMPOSITE_COMMAND);
		    } else {
		        setSelected(obj_3

			        .NONE_COMMAND);
		    }
		}
            }
        }
    }

}
