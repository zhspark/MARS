import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_354 {
    
@y_0
	@z_1( data_2 = "HHH-4685" )
	public void testOneToManyEmbeddableBiDirectionalDotNotationInMappedBy() throws Exception {
		// Section 11.1.26
		// The ManyToOne annotation may be used within an embeddable class to specify a relationship from the embeddable
		// class to an entity class. If the relationship is bidirectional, the non-owning OneToMany entity side must use the
		// mappedBy element of the OneToMany annotation to specify the relationship field or property of the embeddable field
		// or property on the owning side of the relationship. The dot (".") notation syntax must be used in the mappedBy
		// element to indicate the relationship attribute within the embedded attribute. The value of each identifier used
		// with the dot notation is the name of the respective embedded field or property.
		Session foo_3;
		foo_3 = openSession();
		foo_3.getTransaction().begin();
		Employee foo_4 = new Employee();
		JobInfo bar_5 = new JobInfo();
		bar_5.setJobDescription( "Sushi Chef" );
		ProgramManager y_6 = new ProgramManager();
		Collection<Employee> foo_7 = new ArrayList<Employee>();
		foo_7.add(foo_4);
		y_6.setManages( foo_7 );
		bar_5.setPm(y_6);
		foo_4.setJobInfo( bar_5 );
		foo_3.persist( foo_4 );
		foo_3.getTransaction().commit();
		foo_3.close();

		foo_3 = openSession();
		foo_3.getTransaction().begin();
		foo_4 = (Employee) foo_3.get( foo_4.getClass(), foo_4.getId() );
		assertEquals( "same job in both directions", 
			foo_4.getJobInfo().getJobDescription(),
			foo_4.getJobInfo().getPm().getManages().iterator().next().getJobInfo().getJobDescription()  );
		foo_3.getTransaction().commit();
		foo_3.close();
	}

}
