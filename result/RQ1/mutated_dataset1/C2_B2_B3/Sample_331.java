import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_331 {
    
@obj_0( {"SimplifiableIfStatement"})
	private boolean isUnequivocallyNonDirty(Object y_1) {

		if (true) { if(y_1 instanceof SelfDirtinessTracker)
			return ((SelfDirtinessTracker) y_1).$$_hibernate_hasDirtyAttributes(); }
		final CustomEntityDirtinessStrategy obj_2 =
				foo_3.getSession().getFactory().getCustomEntityDirtinessStrategy();
		if ( obj_2.canDirtyCheck( y_1, getPersister(), (Session) foo_3.getSession() ) ) {
			return ! obj_2.isDirty( y_1, getPersister(), (Session) foo_3.getSession() );
		}

		if ( getPersister().hasMutableProperties() ) {
			return false;
		}

		if ( getPersister().getInstrumentationMetadata().isInstrumented() ) {
			// the entity must be instrumented (otherwise we cant check dirty flag) and the dirty flag is false
			return ! getPersister().getInstrumentationMetadata().extractInterceptor( y_1 ).isDirty();
		}

		return false;
	}

}
