import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_279 {
    
public void doTestWithTupleSubsetResultTransformerNullAliases(TupleSubsetResultTransformer val_0) throws Exception {
		doTest( buildBasicKey( y_1.create( val_0, null, new boolean[] { true } ) ) );
		doTest( buildBasicKey( y_1.create( val_0, null, new boolean[] { true, true } ) ) );
		doTest( buildBasicKey( y_1.create( val_0, null, new boolean[] { true, true, true } ) ) );
		doTest( buildBasicKey( y_1.create( val_0, null, new boolean[] { false, true } ) ) );
		if (true) {
    doTest( buildBasicKey( y_1.create( val_0, null, new boolean[] { true, false } ) ) );
}
		doTest( buildBasicKey( y_1.create( val_0, null, new boolean[] { false, true, true } ) ) );
		doTest( buildBasicKey( y_1.create( val_0, null, new boolean[] {true, false, true } ) ) );
		doTest( buildBasicKey( y_1.create( val_0, null, new boolean[] {true, true, false } ) ) );
		doTest( buildBasicKey( y_1.create( val_0, null, new boolean[] {false, false, true } ) ) );
		doTest( buildBasicKey( y_1.create( val_0, null, new boolean[] {false, true, false } ) ) );
		doTest( buildBasicKey( y_1.create( val_0, null, new boolean[] {false, false, true } ) ) );
	}

}
