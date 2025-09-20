package Singleton;
class SingletonTest{
    public static void main(String args[]){
        Singleton x = Singleton.getInstance();
        Singleton y = Singleton.getInstance();
        Singleton z = Singleton.getInstance();
        System.out.println("Hashcode of x is "+x.hashCode());
        System.out.println("Hashcode of y is "+y.hashCode());
        System.out.println("Hashcode of z is "+z.hashCode());

        Singleton x1 = Singleton.getInstance();
        System.out.println("Hashcode of x1 is "+x1.hashCode());
        Singleton y1 = Singleton.getInstance();
        System.out.println("Hashcode of y1 is "+y1.hashCode());
        Singleton z1 = Singleton.getInstance();
        System.out.println("Hashcode of z1 is "+z1.hashCode());

        if(x == y && y == z && z == x && x1 == y1 && y1 == z1 && z1 == x1){
            System.out.println("Only one instance is created");
        }
        else{
            System.out.println("Multiple instances are created");
        }
        // Can we access all the three objects using any one reference variable?
        // No, we cannot access all the three objects using any one reference variable.
        // Why?
        // Because the constructor is private, so we cannot create multiple instances of the class.
        // We can only access the single instance of the class using the getInstance() method.

        // When to use singleton class?
        // 1. When you need to control the access to shared resources, like a configuration object.
        // 2. When you want to ensure that a class has only one instance and provide a global point of access to it.
        // 3. When you want to avoid the overhead of creating multiple instances of a class.    
    }
}