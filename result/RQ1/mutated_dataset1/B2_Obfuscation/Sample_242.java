import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_242 {
    
public String extractConstraintName(SQLException foo_0) {
			try {
				final int x_1 = Integer.valueOf( bar_2.extractSqlState( foo_0 ) );
				switch (x_1) {
					// CHECK VIOLATION
					case 23514: return extractUsingTemplate( "violates check constraint \"","\"", foo_0.getMessage() );
					// UNIQUE VIOLATION
					case 23505: return extractUsingTemplate( "violates unique constraint \"","\"", foo_0.getMessage() );
					// FOREIGN KEY VIOLATION
					case 23503: return extractUsingTemplate( "violates foreign key constraint \"","\"", foo_0.getMessage() );
					// NOT NULL VIOLATION
					case 23502: return extractUsingTemplate( "null value in column \"","\" violates not-null constraint", foo_0.getMessage() );
					// TODO: RESTRICT VIOLATION
					case 23001: return null;
					// ALL OTHER
					default: return null;
				}
			}
			catch (NumberFormatException z_3) {
				return null;
			}
		}

}
