package com.pro;

public class ConstructorChaining {
	int id;
    String name;
    int cgpa;
    String mail;
    String loc;
    
    ConstructorChaining()
    {
    	this(10);
    	//this(id,name,9);
    	//this(101,"Mahitha");
    	//this(101, "Mahitha", 9,"mahitha@123", "hyd");
    	
    	System.out.println("one arg constructor");
    }
    ConstructorChaining(int id)
    {
    	this(id,"Mahitha");
    	//this(id, "Mahitha", 9,"mahitha@123");
    	
    	System.out.println("two arg constructor",hyd);
    }
    ConstructorChaining(int id,String name)
    {
    	this(id,name,9);
    	System.out.println("three arg constructor");
    }
    ConstructorChaining(int id,String name,int cgpa)
    {
    	this(id, name,cgpa,"mahitha@123");
    	System.out.println("Four arg constructor");
    }
    ConstructorChaining(int id,String name,int cgpa,String mail)
    {
    	this(id, name, cgpa,mail, "hyd");
    	System.out.println("Five arg constrctor");
    }
    ConstructorChaining(int id,String name,int cgpa,String mail,String loc){
    	this.id = id;
    	this.name= name;
    	this.cgpa= cgpa;
    	this.mail = mail;
    	this.loc= loc;
    	
    }
    void display()
    {
    	System.out.println("id:" + id);
    	System.out.println("name :"+ name);
    	System.out.println("cgpa:" + cgpa);
    	System.out.println("mail :" + mail);
    	System.out.println("loc:" + loc);
    }

	public static void main(String[] args) {
		ConstructorChaining c = new ConstructorChaining();
		//ConstructorChaining c1 = new ConstructorChaining(101);
		c.display();

	}

}
