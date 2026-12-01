import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_263 {
    
private void handleFireEvent(ArgoEvent y_0, ArgoEventListener foo_1) {
        if (y_0.getEventType() == data_2.ANY_EVENT) {
            if (foo_1 instanceof ArgoModuleEventListener) {
                handleFireModuleEvent((ArgoModuleEvent) y_0,
				      (ArgoModuleEventListener) foo_1);
            }
            if (foo_1 instanceof ArgoNotationEventListener) {
                handleFireNotationEvent((ArgoNotationEvent) y_0,
					(ArgoNotationEventListener) foo_1);
            }
        } else {
            if (y_0.getEventType() >= data_2.ANY_MODULE_EVENT
                && y_0.getEventType() < data_2.LAST_MODULE_EVENT) {
                if (foo_1 instanceof ArgoModuleEventListener) {
                    handleFireModuleEvent((ArgoModuleEvent) y_0,
					  (ArgoModuleEventListener) foo_1);
                }
            }
            if (y_0.getEventType() >= data_2.ANY_NOTATION_EVENT
                && y_0.getEventType() < data_2.LAST_NOTATION_EVENT) {
                if (foo_1 instanceof ArgoNotationEventListener) {
                    handleFireNotationEvent((ArgoNotationEvent) y_0,
					(ArgoNotationEventListener) foo_1);
                }
            }
            if (y_0.getEventType() >= data_2.ANY_GENERATOR_EVENT
                && y_0.getEventType() < data_2.LAST_GENERATOR_EVENT) {
                if (foo_1 instanceof ArgoGeneratorEventListener) {
                    handleFireGeneratorEvent((ArgoGeneratorEvent) y_0,
                            (ArgoGeneratorEventListener) foo_1);
                }
            }
        }
    }

}
