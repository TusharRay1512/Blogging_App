package com.example.blogapp.classes;


public class Man implements Person{
    private int age;

    private String name;

    private String city;

    private String country;


    public Man(String name,String city,String country,int age){
        this.age = age;
        this.name = name;
        this.city = city;
        this.country = country;
    }

    @Override
    public void introduce(String name) {
        System.out.println("My name is "+name);
//        this.name = name;
    }

    @Override
    public void sayAge(int age) {
        System.out.println("My age is "+age);
    }

    @Override
    public void sayWhereFrom(String city, String country) {
        System.out.println("I am from  "+country + city);
    }


    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
