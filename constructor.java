/*public class constructor {
    int x;

    public constructor(){
        x=5;
    } 
    public static void main(String[] args) {
        constructor myobj =new constructor();
        System.out.println(myobj.x);
    }
}
/* */

/*public class constructor{  // parameterized constructor
    int id;
    String name;

    constructor(int i, String n){
        id =i;
        name =n;
    }
void display(){
    System.out.println(id);
    System.out.println(name);
}

public static void main(String[] args){
    constructor s1 = new constructor(101,  "ram");
    constructor s2 = new constructor(101,  "ram");
s1.display();
s2.display();    

}
}/* */

/*public class constructor{  // default constructor
    int id;
    String name;

    constructor(){
        id =101;
        name ="ram";
    }
void display(){
    System.out.println(id);
    System.out.println(name);
}

public static void main(String[] args){
    constructor s1 = new constructor();
s1.display();   

}
}/* */

/*public class constructor{  // thiskeyword
    int y;

    public constructor(int y){
        this.y = y; // 
    }

    public static void main(String[] args){
        constructor myobj=new constructor(5);
        System.out.println("values of x ="+myobj.y);
    }
}/* */

/*public class constructor{   // string
    public static void main(String[] args){
    String mystr="hello";
    char result=mystr.charAt(0);
    System.out.println(result);
    }
}/* */

/*public class constructor{
    public static void main(String[] args){
        String mystr1="hello";
        String mystr2="call";
        System.out.println(mystr1.compareTo(mystr2));
    }
}/* */

/*public class constructor{
    public static void main(String[] args){
        String mystr1="hello";
        String mystr2="HELLO";
        System.out.println(mystr1.compareToIgnoreCase(mystr2));
    }
}/* */

/*public class constructor{
    public static void main(String[] args){
        String mystr1="hello";
        String mystr2="call";
        System.out.println(mystr1.concat(mystr2));
    }
}/* */

/*public class constructor{
    public static void main(String[] args){
        char[] myStr1={'h','e','l','l','o'};
        String myStr2="";
        myStr2=myStr2.copyValueOf(myStr1,0,5);
        System.out.println("return str:"+myStr2);
    }
}
/* */
/*public class constructor{
    public static void main(String[] args){
        String mystr="hello";
        System.out.println(mystr.endsWith("hell"));
         System.out.println(mystr.endsWith("lo"));
          System.out.println(mystr.endsWith("ello"));
    }
}/* */

/*public class constructor{
    public static void main(String[] args){
        String mystr="hello";
        String mystr1="hello";
        String mystr2="monikaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa";
        System.out.println(mystr.equals(mystr1));
         System.out.println(mystr1.equals(mystr2));
          System.out.println(mystr.equals(mystr2));
    }
}/* */

