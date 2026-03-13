Abstraction(implementation hiding)
-------------------------------------
hiding the implementation details or business logic.               public  void() method(){
                                                                         //business logic 
                                                                               
Types of abstraction:                                                   system.out.println("java");                                                   
------------------------	                                          }					  
1.partial abstraction								 								
2.Fully abstraction					
									
                                            
1.Partial abstraction(We can achieve through abstract class)              public abstract class name(){               
----------------------------------------------------------------                                   }
Abstract class:
-----------------
It contains both abstract and non abstract methods.
we cant create object for abstract class.
An abstract class can be extended in another class.so that we can write logic for all the unimplemented abstract methods.
using "extends" keyword.		


					
Abstract method:
-------------------
Method only declared not defined.There will be no business logic.There will be only templates.    public  void text(){
                                                                                                                 }

public abstract void name();
                                                                                                
                                                                                                    
Non-abstract method/concrete method:
-----------------------------------------------

Normal methods.Methods with business logic


public void savings(){

//Business logic

}
                     login    p1      p2
                          
                     A       email   ph
                     NA        p       p
                       

2.fully abstraction(We can achieve through interface)		         	public interface name{
                                                                                 }
---------------------------------------------------------------         
interface:
-----------
It contains only the  abstract methods
An interface can be implemented in another class.so that we can write logic for all the unimplemented methods
use "implements" keyword
we cant create object for interface
By default 'public abstract' is considered for each method

public abstract void name();


C---------C-----------extends
AC--------C-----------extends
I---------C-----------implements
I---------I-----------extends





























driver.findElement
table.findElements
public abstract Class  LoginFunctionality
{			
public class abstract login();

}

public Class  LoginUsingEmail  extends LoginFunctionality{

@override
public void login(){
//Login email id
}

}


public class LoginMobNo  extends LoginFunctionality{

@override
public  void login(){
//Login mobile no
}
}



public abstract class LoginFunc{

public abstract void login();

}


public  class LoginUsingEmail  extends LoginFunc{

@override
public void login(){
//login using mobile
}

}

public class LoginUsingMobile   extends LoginFunc{

@override
public void login(){
//login using mobile
}          
             p        p1            p2

}
         login --NA   logic       logic   
         
          mode--A    phno          email     
