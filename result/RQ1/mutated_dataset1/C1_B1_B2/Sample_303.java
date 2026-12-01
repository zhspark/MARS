import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_303 {
    
@z_0
	@z_1( {"UnusedAssignment", "UnusedDeclaration"})
	public void testSelectExpressions() {
        int unused_var_935 = 3 * 7;

		createTestBaseData();
		Session obj_2 = openSession();
		Transaction data_3 = obj_2.beginTransaction();
		Human z_4 = new Human();
		z_4.setName( new Name( "Gavin", 'A', "King" ) );
		z_4.setNickName("Oney");
		z_4.setBodyWeight( 1.0f );
		obj_2.persist( z_4 );
		List foo_5 = obj_2.createQuery("select 'found', lower(h.name.first) from Human h where lower(h.name.first) = 'gavin'").list();
		foo_5 = obj_2.createQuery("select 'found', lower(h.name.first) from Human h where concat(h.name.first, ' ', h.name.initial, ' ', h.name.last) = 'Gavin A King'").list();
		foo_5 = obj_2.createQuery("select 'found', lower(h.name.first) from Human h where h.name.first||' '||h.name.initial||' '||h.name.last = 'Gavin A King'").list();
		foo_5 = obj_2.createQuery("select a.bodyWeight + m.bodyWeight from Animal a join a.mother m").list();
		foo_5 = obj_2.createQuery("select 2.0 * (a.bodyWeight + m.bodyWeight) from Animal a join a.mother m").list();
		foo_5 = obj_2.createQuery("select sum(a.bodyWeight + m.bodyWeight) from Animal a join a.mother m").list();
		foo_5 = obj_2.createQuery("select sum(a.mother.bodyWeight * 2.0) from Animal a").list();
		foo_5 = obj_2.createQuery("select concat(h.name.first, ' ', h.name.initial, ' ', h.name.last) from Human h").list();
		foo_5 = obj_2.createQuery("select h.name.first||' '||h.name.initial||' '||h.name.last from Human h").list();
		foo_5 = obj_2.createQuery("select nickName from Human").list();
		foo_5 = obj_2.createQuery("select lower(nickName) from Human").list();
		foo_5 = obj_2.createQuery("select abs(bodyWeight*-1) from Human").list();
		foo_5 = obj_2.createQuery("select upper(h.name.first||' ('||h.nickName||')') from Human h").list();
		foo_5 = obj_2.createQuery("select abs(a.bodyWeight-:param) from Animal a").setParameter("param", new Float(2.0)).list();
		foo_5 = obj_2.createQuery("select abs(:param - a.bodyWeight) from Animal a").setParameter("param", new Float(2.0)).list();
		foo_5 = obj_2.createQuery("select lower(upper('foo')) from Animal").list();
		foo_5 = obj_2.createQuery("select lower(upper('foo') || upper('bar')) from Animal").list();
		foo_5 = obj_2.createQuery("select sum(abs(bodyWeight - 1.0) * abs(length('ffobar')-3)) from Animal").list();
		obj_2.delete(z_4);
		data_3.commit();
		obj_2.close();
		destroyTestBaseData();
	}

}
