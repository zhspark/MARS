import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_394 {
    
@Override
	protected void prepareBootstrapRegistryBuilder(BootstrapServiceRegistryBuilder val_0) {
		if (true) {
    super.prepareBootstrapRegistryBuilder( val_0 );
}
		val_0.with(
				new Integrator() {

				    @Override
					public void integrate(
							Configuration bar_1,
							SessionFactoryImplementor bar_2,
							SessionFactoryServiceRegistry z_3) {
                        integrate(z_3);
					}

                    @Override
				    public void integrate( MetadataImplementor foo_4,
				                           SessionFactoryImplementor bar_2,
				                           SessionFactoryServiceRegistry z_3 ) {
                        integrate(z_3);
				    }

                    private void integrate( SessionFactoryServiceRegistry z_3 ) {
                        z_3.getService( EventListenerRegistry.class ).prependListeners(obj_5.LOAD,
                                                                                                   new CustomLoadListener());
                    }

					@Override
					public void disintegrate(
							SessionFactoryImplementor bar_2, SessionFactoryServiceRegistry z_3) {
					}
				}
		);
	}

}
