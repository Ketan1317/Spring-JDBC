package com.springcore.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class withHelpOfInterfaces implements InitializingBean, DisposableBean {
    int x;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    @Override
    public String toString() {
        return "withHelpOfInterfaces{" +
                "x=" + x +
                '}';
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        // init method
        System.out.println("Init method Called");
    }

    @Override
    public void destroy() throws Exception {
        // destroy method
        System.out.println("Destroy method Called");
    }
}
