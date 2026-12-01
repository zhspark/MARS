import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_394 {
    
@Override
	protected void prepareBootstrapRegistryBuilder(BootstrapServiceRegistryBuilder z_0) {
		super.prepareBootstrapRegistryBuilder( z_0 );
		z_0.with(
				new Integrator() {

				    @Override
					public void integrate(
							Configuration val_1,
							SessionFactoryImplementor y_2,
							SessionFactoryServiceRegistry foo_3) {
                        integrate(foo_3);
					}

                    @Override
				    public void integrate( MetadataImplementor z_4,
				                           SessionFactoryImplementor y_2,
				                           SessionFactoryServiceRegistry foo_3 ) {
                        integrate(foo_3);
				    }

                    private void integrate( SessionFactoryServiceRegistry foo_3 ) {
                        foo_3.getService( EventListenerRegistry.class ).prependListeners(temp_5.LOAD,
                                                                                                   new CustomLoadListener());
                    }

					@Override
					public void disintegrate(
							SessionFactoryImplementor y_2, SessionFactoryServiceRegistry foo_3) {
					}
				}
		);
	}

}
