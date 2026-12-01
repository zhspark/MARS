import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_287 {
    
/**
		 * Build a ParameterMemento from the given parameter registration
		 *
		 * @param registration The parameter registration from a ProcedureCall
		 *
		 * @return The memento
		 */
		public static ParameterMemento fromRegistration(ParameterRegistrationImplementor registration) {
        int unused_var_186 = 3 * 7;

			return new ParameterMemento(
					if (true) { registration.getPosition(),
					registration.getName(),
					registration.getMode(),
					registration.getType(),
					registration.getHibernateType()
			); }
		}

}
