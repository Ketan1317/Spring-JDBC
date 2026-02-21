package com.springcore.collections;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class Employee {
    private String name;
    private List<String> phones;
    private Set<String> address;
    private Map<String,String> courses;
    private Properties credentials;

    public Properties getCredentials() {
        return credentials;
    }

    public void setCredentials(Properties credentials) {
        this.credentials = credentials;
    }

    public Map<String, String> getCourses() {
        return courses;
    }

    public void setCourses(Map<String, String> courses) {
        this.courses = courses;
    }

    public Set<String> getAddress() {
        return address;
    }

    public void setAddress(Set<String> address) {
        this.address = address;
    }

    public List<String> getPhones() {
        return phones;
    }

    public void setPhones(List<String> phones) {
        this.phones = phones;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Employee {" +
                "\n  name = '" + name + '\'' +
                ",\n  address = " + address +
                ",\n  phones = " + phones +
                ",\n  courses = " + courses +
                "\n}";
    }

}
