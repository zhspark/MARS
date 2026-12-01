import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_263 {
    
private void handleFireEvent(ArgoEvent z_0, ArgoEventListener bar_1) {
        int unused_var_260 = 3 * 7;

        if (z_0.getEventType() == bar_2.ANY_EVENT) {
            if (bar_1 instanceof ArgoModuleEventListener) {
                handleFireModuleEvent((ArgoModuleEvent) z_0,
				      (ArgoModuleEventListener) bar_1);
            }
            if (bar_1 instanceof ArgoNotationEventListener) {
                handleFireNotationEvent((ArgoNotationEvent) z_0,
					(ArgoNotationEventListener) bar_1);
            }
        } else {
            if (z_0.getEventType() >= bar_2.ANY_MODULE_EVENT
                && z_0.getEventType() < bar_2.LAST_MODULE_EVENT) {
                if (bar_1 instanceof ArgoModuleEventListener) {
                    handleFireModuleEvent((ArgoModuleEvent) z_0,
					  (ArgoModuleEventListener) bar_1);
                }
            }
            if (z_0.getEventType() >= bar_2.ANY_NOTATION_EVENT
                && z_0.getEventType() < bar_2.LAST_NOTATION_EVENT) {
                if (bar_1 instanceof ArgoNotationEventListener) {
                    handleFireNotationEvent((ArgoNotationEvent) z_0,
					(ArgoNotationEventListener) bar_1);
                }
            }
            if (z_0.getEventType() >= bar_2.ANY_GENERATOR_EVENT
                && z_0.getEventType() < bar_2.LAST_GENERATOR_EVENT) {
                if (bar_1 instanceof ArgoGeneratorEventListener) {
                    handleFireGeneratorEvent((ArgoGeneratorEvent) z_0,
                            (ArgoGeneratorEventListener) bar_1);
                }
            }
        }
    }

}
