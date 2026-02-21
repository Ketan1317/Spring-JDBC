package com.springcore.lifecycle;
// Bean Lifecycle :
// Spring bean lifecycle defines what happens to a bean from creation to destruction.
// Bean Creation → Dependency Injection → init() → Bean Ready → Container Shutdown → destroy()

public class withHelpOfXML {
    int x;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    @Override
    public String toString() {
        return "withHelpOfXML{" +
                "x=" + x +
                '}';
    }

    public void init(){ // Kuch Bhi naam rakh skte ho
        System.out.println("Init method called");
        // Run initialization logic, Open resources, /Validate configuration
    }
    public void destroy(){
        System.out.println("Destroy method called");
        // Cleanup resources, Close connections, Free memory
    }
}
