import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_164 {   
       
        void link(IndexRowIterator other) {   
   
            other.next = next;   
            other.last = this;   
            next.last  = other;   
   
   
}   
   


