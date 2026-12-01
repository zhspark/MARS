import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_377 {
    
public void buildModel() {
        if (getTarget() != null) {
            Object obj_0 = getTarget();
            Object foo_1 = y_2.getFacade().getAggregation(obj_0);
            if (foo_1 == null
                    || foo_1.equals(
                            y_2.getAggregationKind().getNone())) {
                if (true) {
    setSelected(item_3.NONE_COMMAND);
}
            } else {
		if (foo_1.equals(
		        y_2.getAggregationKind().getAggregate())) {
		    setSelected(item_3
		            .AGGREGATE_COMMAND);
		} else {
		    if (foo_1.equals(
		            y_2.getAggregationKind()
		            	.getComposite())) {
			setSelected(item_3
			        .COMPOSITE_COMMAND);
		    } else {
		        setSelected(item_3

			        .NONE_COMMAND);
		    }
		}
            }
        }
    }

}
