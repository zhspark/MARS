import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_377 {
    
public void buildModel() {
        if (getTarget() != null) {
            Object y_0 = getTarget();
            Object temp_1 = temp_2.getFacade().getAggregation(y_0);
            if (temp_1 == null
                    || temp_1.equals(
                            temp_2.getAggregationKind().getNone())) {
                setSelected(foo_3.NONE_COMMAND);
            } else {
		if (temp_1.equals(
		        temp_2.getAggregationKind().getAggregate())) {
		    setSelected(foo_3
		            .AGGREGATE_COMMAND);
		} else {
		    if (temp_1.equals(
		            temp_2.getAggregationKind()
		            	.getComposite())) {
			setSelected(foo_3
			        .COMPOSITE_COMMAND);
		    } else {
		        setSelected(foo_3

			        .NONE_COMMAND);
		    }
		}
            }
        }
    }

}
