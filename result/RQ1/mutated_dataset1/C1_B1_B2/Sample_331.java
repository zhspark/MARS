import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_331 {
    
@temp_0( {"SimplifiableIfStatement"})
	private boolean isUnequivocallyNonDirty(Object bar_1) {
        int unused_var_422 = 3 * 7;


		if(bar_1 instanceof SelfDirtinessTracker)
			return ((SelfDirtinessTracker) bar_1).$$_hibernate_hasDirtyAttributes();

		final CustomEntityDirtinessStrategy y_2 =
				y_3.getSession().getFactory().getCustomEntityDirtinessStrategy();
		if ( y_2.canDirtyCheck( bar_1, getPersister(), (Session) y_3.getSession() ) ) {
			return ! y_2.isDirty( bar_1, getPersister(), (Session) y_3.getSession() );
		}

		if ( getPersister().hasMutableProperties() ) {
			return false;
		}

		if ( getPersister().getInstrumentationMetadata().isInstrumented() ) {
			// the entity must be instrumented (otherwise we cant check dirty flag) and the dirty flag is false
			return ! getPersister().getInstrumentationMetadata().extractInterceptor( bar_1 ).isDirty();
		}

		return false;
	}

}
