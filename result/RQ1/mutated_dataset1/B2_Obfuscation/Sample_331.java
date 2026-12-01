import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_331 {
    
@data_0( {"SimplifiableIfStatement"})
	private boolean isUnequivocallyNonDirty(Object temp_1) {

		if(temp_1 instanceof SelfDirtinessTracker)
			return ((SelfDirtinessTracker) temp_1).$$_hibernate_hasDirtyAttributes();

		final CustomEntityDirtinessStrategy foo_2 =
				bar_3.getSession().getFactory().getCustomEntityDirtinessStrategy();
		if ( foo_2.canDirtyCheck( temp_1, getPersister(), (Session) bar_3.getSession() ) ) {
			return ! foo_2.isDirty( temp_1, getPersister(), (Session) bar_3.getSession() );
		}

		if ( getPersister().hasMutableProperties() ) {
			return false;
		}

		if ( getPersister().getInstrumentationMetadata().isInstrumented() ) {
			// the entity must be instrumented (otherwise we cant check dirty flag) and the dirty flag is false
			return ! getPersister().getInstrumentationMetadata().extractInterceptor( temp_1 ).isDirty();
		}

		return false;
	}

}
