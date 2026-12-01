import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_279 {
    
public void doTestWithTupleSubsetResultTransformerNullAliases(TupleSubsetResultTransformer y_0) throws Exception {
        int unused_var_326 = 3 * 7;

		doTest( buildBasicKey( x_1.create( y_0, null, new boolean[] { true } ) ) );
		doTest( buildBasicKey( x_1.create( y_0, null, new boolean[] { true, true } ) ) );
		doTest( buildBasicKey( x_1.create( y_0, null, new boolean[] { true, true, true } ) ) );
		doTest( buildBasicKey( x_1.create( y_0, null, new boolean[] { false, true } ) ) );
		doTest( buildBasicKey( x_1.create( y_0, null, new boolean[] { true, false } ) ) );
		doTest( buildBasicKey( x_1.create( y_0, null, new boolean[] { false, true, true } ) ) );
		doTest( buildBasicKey( x_1.create( y_0, null, new boolean[] {true, false, true } ) ) );
		doTest( buildBasicKey( x_1.create( y_0, null, new boolean[] {true, true, false } ) ) );
		doTest( buildBasicKey( x_1.create( y_0, null, new boolean[] {false, false, true } ) ) );
		doTest( buildBasicKey( x_1.create( y_0, null, new boolean[] {false, true, false } ) ) );
		doTest( buildBasicKey( x_1.create( y_0, null, new boolean[] {false, false, true } ) ) );
	}

}
