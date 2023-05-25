package com.myapp.test.topics;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Day17_DependsOnMethods {

    @Test
    public void homePage(){
        System.out.println("I am on the home page");
        Assert.assertFalse(true);//FAILS ON PURPOSE
    }

//    Make searchPage test dependent on the homePage test using dependsOnMethods
//    if homePage PASS only then searchPage executes
//    if homePage FAILS then searchPage will be SKIPPED

    @Test(dependsOnMethods = "homePage")
    public void searchPage(){
        System.out.println("On the search page");
    }
    @Test
    public void checkOutPage(){
        System.out.println("On the checkout page");
    }
}
