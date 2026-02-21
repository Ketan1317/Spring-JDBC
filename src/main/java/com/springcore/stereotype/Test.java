package com.springcore.stereotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpression;
import org.springframework.expression.spel.standard.SpelExpressionParser;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("stereotype.xml");
//        Spring auto-generates the bean name using this rule:
//          ClassName → camelCase
//          Person    → person
        Person p = context.getBean("person",Person.class);
        System.out.println(p.hashCode());
        Person p1 = context.getBean("person",Person.class);
        System.out.println(p1.hashCode());

        SpelExpressionParser spel = new SpelExpressionParser();
        Expression exp = spel.parseExpression("2+2");
        System.out.println(exp.getValue());


    }
}
