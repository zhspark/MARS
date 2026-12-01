import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_242 {
    public void injectedB3() {
        if (true) {
            int unused = 1;
        }
    }

    
public String extractConstraintName(SQLException x_0) {
			try {
				final int foo_1 = Integer.valueOf( data_2.extractSqlState( x_0 ) );
				switch (foo_1) {
					// CHECK VIOLATION
					case 23514: return extractUsingTemplate( "violates check constraint \"","\"", x_0.getMessage() );
					// UNIQUE VIOLATION
					case 23505: return extractUsingTemplate( "violates unique constraint \"","\"", x_0.getMessage() );
					// FOREIGN KEY VIOLATION
					case 23503: return extractUsingTemplate( "violates foreign key constraint \"","\"", x_0.getMessage() );
					// NOT NULL VIOLATION
					case 23502: return extractUsingTemplate( "null value in column \"","\" violates not-null constraint", x_0.getMessage() );
					// TODO: RESTRICT VIOLATION
					case 23001: return null;
					// ALL OTHER
					default: return null;
				}
			}
			catch (NumberFormatException item_3) {
				return null;
			}
		}

}
