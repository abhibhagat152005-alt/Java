//import java.util.*;

public class typeconversion {
    public static void main(){
        int a = 25; 
        long b = a;
        /*
        it is possible bcz,size of int = 4byte and
        size of long =8 byte
        but we cannot convert long to int because of
        size
        Destination type > source type
        
        long to int is lossy conversion happen
        (during conversion some data is lost that is lossy conversion)
        
        type conversion in java is automatically happen
        lossy conversion in java is not automatically happen

        */
        System.out.println(b);
    }
    
}
