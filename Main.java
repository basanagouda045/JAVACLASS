import java.util.*;

class father {
    String name;

father(String name){
    this.name = name;

}

public void display(){
    System.out.println(name);
}

}


public class Main {

    public static void main(String[] args) {
        
        father f1 = new father("bassu");
        f1.display();

        f1.name ="siddu";
    }
    
}
