import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_303 {
    
@x_0
	@z_1( {"UnusedAssignment", "UnusedDeclaration"})
	public void testSelectExpressions() {
		createTestBaseData();
		Session obj_2 = openSession();
		Transaction data_3 = obj_2.beginTransaction();
		Human val_4 = new Human();
		if (true) {
    val_4.setName( new Name( "Gavin", 'A', "King" ) );
}
		val_4.setNickName("Oney");
		val_4.setBodyWeight( 1.0f );
		obj_2.persist( val_4 );
		List z_5 = obj_2.createQuery("select 'found', lower(h.name.first) from Human h where lower(h.name.first) = 'gavin'").list();
		z_5 = obj_2.createQuery("select 'found', lower(h.name.first) from Human h where concat(h.name.first, ' ', h.name.initial, ' ', h.name.last) = 'Gavin A King'").list();
		z_5 = obj_2.createQuery("select 'found', lower(h.name.first) from Human h where h.name.first||' '||h.name.initial||' '||h.name.last = 'Gavin A King'").list();
		z_5 = obj_2.createQuery("select a.bodyWeight + m.bodyWeight from Animal a join a.mother m").list();
		z_5 = obj_2.createQuery("select 2.0 * (a.bodyWeight + m.bodyWeight) from Animal a join a.mother m").list();
		z_5 = obj_2.createQuery("select sum(a.bodyWeight + m.bodyWeight) from Animal a join a.mother m").list();
		z_5 = obj_2.createQuery("select sum(a.mother.bodyWeight * 2.0) from Animal a").list();
		z_5 = obj_2.createQuery("select concat(h.name.first, ' ', h.name.initial, ' ', h.name.last) from Human h").list();
		z_5 = obj_2.createQuery("select h.name.first||' '||h.name.initial||' '||h.name.last from Human h").list();
		z_5 = obj_2.createQuery("select nickName from Human").list();
		z_5 = obj_2.createQuery("select lower(nickName) from Human").list();
		z_5 = obj_2.createQuery("select abs(bodyWeight*-1) from Human").list();
		z_5 = obj_2.createQuery("select upper(h.name.first||' ('||h.nickName||')') from Human h").list();
		z_5 = obj_2.createQuery("select abs(a.bodyWeight-:param) from Animal a").setParameter("param", new Float(2.0)).list();
		z_5 = obj_2.createQuery("select abs(:param - a.bodyWeight) from Animal a").setParameter("param", new Float(2.0)).list();
		z_5 = obj_2.createQuery("select lower(upper('foo')) from Animal").list();
		z_5 = obj_2.createQuery("select lower(upper('foo') || upper('bar')) from Animal").list();
		z_5 = obj_2.createQuery("select sum(abs(bodyWeight - 1.0) * abs(length('ffobar')-3)) from Animal").list();
		obj_2.delete(val_4);
		data_3.commit();
		obj_2.close();
		destroyTestBaseData();
	}

}
