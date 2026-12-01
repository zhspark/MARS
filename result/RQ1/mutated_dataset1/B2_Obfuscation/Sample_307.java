import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_307 {
    
@temp_0 public void testHHH1780() throws Exception {
        // verifies the tree contains a NOT->EXISTS subtree
        class Verifier {
            public boolean verify(AST y_1) {
                Stack<AST> foo_2 = new Stack<AST>();
                foo_2.push( y_1 );
                while ( !foo_2.isEmpty() ) {
                    AST item_3 = foo_2.pop();
                    AST temp_4 = item_3.getFirstChild();
                    while ( temp_4 != null ) {
                        if ( item_3.getType() == foo_5.NOT &&
                                temp_4.getType() == foo_5.EXISTS ) {
                            return true;
                        }
                        foo_2.push( temp_4 );
                        temp_4 = temp_4.getNextSibling();
                    }
                }
                return false;
            }
        }

        // test inversion of AND
        AST y_6 = doParse(
                "from Person p where not ( p.name is null and exists(select a.id from Address a where a.id=p.id))",
                false
        );

        assertTrue( new Verifier().verify( y_6 ) );

        // test inversion of OR
        y_6 = doParse(
                "from Person p where not ( p.name is null or exists(select a.id from Address a where a.id=p.id))",
                false
        );

        assertTrue( new Verifier().verify( y_6 ) );
    }

}
