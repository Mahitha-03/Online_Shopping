package com.pro;

public class BugTracker {
	int bugid;
	String applicationName;
	String bugTitle;
	String status;
	String severity;
	String priority;
	String assignedDeveloperName;
	
	int getBugid(){
		return bugid;
	}
	String getApplicationName()
	{
		return applicationName;
	}
	String getbugTitle()
	{
		return bugTitle;
	}
	String getstatus() {
		return status;
	}
	String getseverity()
	{
		return severity;
	}
	String getpriority()
	{
		return priority;
	}
	String getassignedDeveloper()
	{
		return assignedDeveloperName;
	}
    void assignTODeveloper(int id , String developername)
	{
    	if(bugid == id)
    	{
    		assignedDeveloperName= developername;
    	}
    	updatestatus("In developement");
		
	}
    void updatestatus(String newstatus) {
    	 status = newstatus;
    	
    }
    void bugSummary()
    {
    	System.out.println("Bug id :" + getBugid());
    	System.out.println("Application Name :" + getApplicationName());
    	System.out.println("Bug Title :" + getbugTitle());
    	System.out.println("severity :" + getseverity());
    	System.out.println("status :" + getstatus());
    	System.out.println("AssignedDeveloper :" + getassignedDeveloper());
    	
    }

	public static void main(String[] args) {
		BugTracker b = new BugTracker();
		b.bugid = 101;
		b.applicationName="Hospital Application";
		b.bugTitle = "Login not working";
		b.status = "true";
		b.severity ="high";
		b.priority="low";
		b.assignedDeveloperName = "not assigned";
		b.bugSummary();
		
		b.assignTODeveloper(101,"Mahitha");
		b.bugSummary();
		
	}

}
