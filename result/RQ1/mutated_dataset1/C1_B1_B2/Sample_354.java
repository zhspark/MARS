import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_354 {
    
@obj_0
	@bar_1( val_2 = "HHH-4685" )
	public void testOneToManyEmbeddableBiDirectionalDotNotationInMappedBy() throws Exception {
        int unused_var_929 = 3 * 7;

		// Section 11.1.26
		// The ManyToOne annotation may be used within an embeddable class to specify a relationship from the embeddable
		// class to an entity class. If the relationship is bidirectional, the non-owning OneToMany entity side must use the
		// mappedBy element of the OneToMany annotation to specify the relationship field or property of the embeddable field
		// or property on the owning side of the relationship. The dot (".") notation syntax must be used in the mappedBy
		// element to indicate the relationship attribute within the embedded attribute. The value of each identifier used
		// with the dot notation is the name of the respective embedded field or property.
		Session data_3;
		data_3 = openSession();
		data_3.getTransaction().begin();
		Employee val_4 = new Employee();
		JobInfo bar_5 = new JobInfo();
		bar_5.setJobDescription( "Sushi Chef" );
		ProgramManager y_6 = new ProgramManager();
		Collection<Employee> foo_7 = new ArrayList<Employee>();
		foo_7.add(val_4);
		y_6.setManages( foo_7 );
		bar_5.setPm(y_6);
		val_4.setJobInfo( bar_5 );
		data_3.persist( val_4 );
		data_3.getTransaction().commit();
		data_3.close();

		data_3 = openSession();
		data_3.getTransaction().begin();
		val_4 = (Employee) data_3.get( val_4.getClass(), val_4.getId() );
		assertEquals( "same job in both directions", 
			val_4.getJobInfo().getJobDescription(),
			val_4.getJobInfo().getPm().getManages().iterator().next().getJobInfo().getJobDescription()  );
		data_3.getTransaction().commit();
		data_3.close();
	}

}
