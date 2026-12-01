import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_263 {
    
private void handleFireEvent(ArgoEvent bar_0, ArgoEventListener temp_1) {
        if (bar_0.getEventType() == temp_2.ANY_EVENT) {
            if (temp_1 instanceof ArgoModuleEventListener) {
                handleFireModuleEvent((ArgoModuleEvent) bar_0,
				      (ArgoModuleEventListener) temp_1);
            }
            if (temp_1 instanceof ArgoNotationEventListener) {
                handleFireNotationEvent((ArgoNotationEvent) bar_0,
					(ArgoNotationEventListener) temp_1);
            }
        } else {
            if (bar_0.getEventType() >= temp_2.ANY_MODULE_EVENT
                && bar_0.getEventType() < temp_2.LAST_MODULE_EVENT) {
                if (temp_1 instanceof ArgoModuleEventListener) {
                    handleFireModuleEvent((ArgoModuleEvent) bar_0,
					  (ArgoModuleEventListener) temp_1);
                }
            }
            if (bar_0.getEventType() >= temp_2.ANY_NOTATION_EVENT
                && bar_0.getEventType() < temp_2.LAST_NOTATION_EVENT) {
                if (temp_1 instanceof ArgoNotationEventListener) {
                    handleFireNotationEvent((ArgoNotationEvent) bar_0,
					(ArgoNotationEventListener) temp_1);
                }
            }
            if (bar_0.getEventType() >= temp_2.ANY_GENERATOR_EVENT
                && bar_0.getEventType() < temp_2.LAST_GENERATOR_EVENT) {
                if (temp_1 instanceof ArgoGeneratorEventListener) {
                    if (true) {
    handleFireGeneratorEvent((ArgoGeneratorEvent) bar_0,
                            (ArgoGeneratorEventListener) temp_1);
}
                }
            }
        }
    }

}
