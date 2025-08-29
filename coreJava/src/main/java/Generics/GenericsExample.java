package Generics;

public class GenericsExample{

    public static void main(String[] args){
        AlmondBox ab= new AlmondBox(5);
        ab.add(new Almond("Bharatheeya Almond"));
       // System.out.println(ab.get(0));

        genericBox<Almond> gba= new genericBox<>(5);
        gba.add(new Almond("Andhra Badham"));
        gba.add(new Almond("Kakinada Almond"));
        //System.out.println(gba.get(1));
        swap(1,5);
        swap(true, false);
        swap("Manohar", "Sai");
    }
//    public static void swap(int i, int j){
//        System.out.println("Before swapping "+i+" "+j);
//        int temp=i;
//        i=j;
//        j=temp;
//        System.out.println("After swapping i="+i+" and j="+j);
//    }
    // i wanna swap strings so let overload swap
//    public static void swap(String i, String j){
//        System.out.println("Before swapping "+i+" "+j);
//        String temp=i;
//        i=j;
//        j=temp;
//        System.out.println("After swapping "+i+" "+j);
//    }
    // what if i have more type that i wanna swap like all primitive, okay can create, what if i wanna swap
    //objects of different class types, say there are 20 of such, should i create 20 classes? with same logic?
    // we are duplicating code right? how about we use generics here?
    // lets try that out.

// you should mention generic type before return type(then where will we put the return type?)
    //mention the type wherever it is used
    public static <T> void swap(T i, T j){
        System.out.println("Before swapping "+i+" "+j);
        T temp=i;
        i=j;
        j=temp;
        System.out.println("After swapping i="+i+" and j="+j);
    }



}
class Almond{
    String name;
    public Almond(String name){
        this.name=name;
    }
    @Override
    public String toString() {
        return "Almond: " + name; // Return the string you want to print
    }
}
class Cashew {
    String name;
    public Cashew(String name){
        this.name=name;
    }
}
//to  store these dry fruits in a box we need a box class, lets create a box class for each of them.
class AlmondBox{
    Almond[] almonds;
    int index;
    public AlmondBox(int size){
        almonds= new Almond[size];
        index=0;
    }
    public void add(Almond al){
         almonds[index]=al;
         index++;
    }
    public Almond get(int i){
        return almonds[i];
    }
}
// imagine we have few more dry fruits like cashew walnut etc, we create a class for them but by this approach to
// store them in a box we need a box class of the df type to hold it, what if we have 100 classes?
// creating them with same logic is redundant and waste lines.

class Box{
    Object[] dfs;
    int index;
    public Box(int size){
        dfs= new Object[size];
        index=0;
    }
    public void add(Object ob){
        dfs[index]=ob;
        index++;
    }

    public Object get(int i){
        return dfs[i];
    }
}

//using the above approach we can add an obj of any type without needing to to create a seperate class for each
//type of df.

// but the problem with dis approach is we can add any type of data, which intros bugs, no type checks
//happen during compilation which will lead to exceptions and erros.
// we want only a single plan(class) for box to hold df. not an individual plan for each and every df which same,
// redundancy. but when we use object class, we are able to add anytype of data like we can add almonds to cashew
// or even a plain string also can be added here.
// to avoid dis we use generics which have strict type checks, we gotta use angle brackes<> right after class name
// and put letter T in it.
// SO WE CAME TO KNOW WHY WE NEED THEM.....

// now, WHAT ARE THEY AND HOW TO USE THEM AND HOW THEY WORK??

class genericBox<T>{
    T[] dfs;
    int index;

    public genericBox(int size){
        dfs= (T[])new Object[size];
        index=0;
    }
    public void add(T t){
        dfs[index]=t;
        index++;
    }
    public Object get(int i){
        return dfs[i];
    }
}

// and that is how we use generics... the T will act as placeholder there thats it.
// we can also apply dis to methods as well to get rid of code duplication.

