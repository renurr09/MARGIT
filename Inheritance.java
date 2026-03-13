OOPS-----------Class Method Object Inheritance Polymorphism Abstraction Encapsulation
Object will store in heap memory.

How we can access one class methods in another class??
1.Object Creation
2.Inheritance(extends)

Inheritance: 
===========
we can accesss one class property into another class without multiple objects creation.    
using keyword "extends"                                                                    

Child  extends  Parent

Advantages:
------------
-->reusable code purpose.
--->We can avoid code redundancy(repitition)                     
--->memory wastage is low.

Types
======
1.Single inheritance
2.Multiple inheritance
3.Multilevel inheritance 
4.Hierachical inheritance
5.Hybrid inheritance                                   






Types of  inheritance:
===============
1.Single inheritance:
----------------------
Combinations of one parent class and one child class.
(or)
One parent class supporting into one child class.
(or)
one child class accessing properties of one parent class


2.Multiple inheritance:
--------------------------
more than one parent class supporting into one child class parallely at a time.
We cannot acheive multiple inheritance in java ----But we can achieve that through interface concept.

Reasons:
----------
1.After extends keyword we cannot specify more than one class.When we try to give like that we will get syntax error.
2.Priority problem or deadly diamond problem or Compilation problem
(When the parent classes(super classes) has exact same method,when you call the 
method in subclass(child class),compiler will not know which method it should call)



3.Multilevel inheritance:
--------------------------
more than one parent class supporting into single child class in tree level structure.  



Gp-own
|
P-own+GP
|
C-own+P+GP
|
C1-own+C+P+GP


child --own methods a

4.Hierarchical inheritance
----------------------------
Combination of  one parent and more than one child.

P
|
C1-ext p
|
C2-ext p
|
C3-ext p



5.Hybrid Inheritance:
-----------------------
Combination of single and multiple inheritance(multilevel+hierarchical)



Single:
=====

Employee(p)
   |
Company(C)


Multilevel:
=======
Client(Grand parent)
  |
Company(Parent)
  |
Employee(Child)

Hierarchial:
========
School(parent)
schoolName()

child classes:
==========
student1(stu1Name())
student2(stu2Name())
student3(stu3Name())

class student1 extends School

main{
Student1 s1=new Student1();
s1.schoolname();
s1.stu1Name();
}

class student2 extends School

main{
Student2 s2=new Student2();
s2.schoolname();
s2.stu2Name();
}


class student3 extends School

main{
Student3 s3=new Student3();
s3.schoolname();
s3.stu1Name();
}


