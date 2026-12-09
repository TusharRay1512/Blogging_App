package com.example.blogapp;

import com.example.blogapp.bean.UserConfig;
import com.example.blogapp.classes.Man;
import com.example.blogapp.classes.Person;
import com.example.blogapp.classes.PersonInvocationHandler;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.lang.reflect.Proxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class BlogAppApplication {
    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    public static void main(String[] args) {
        SpringApplication.run(BlogAppApplication.class, args);
//        Man mohan = new Man("Mohan","delhi","india",32);
//        ClassLoader mohanClass = mohan.getClass().getClassLoader();
//        Class[] interfaces = mohan.getClass().getInterfaces();
//        Person proxyMohan =(Person) Proxy.newProxyInstance(mohanClass,interfaces,new PersonInvocationHandler(mohan));
//        proxyMohan.introduce(mohan.getName());
        //Bean Creation tutorial
//        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
//        UserConfig userConfig = (UserConfig)  context.getBean("userConfigBean");

    }

}


