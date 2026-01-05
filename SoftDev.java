class SoftDev extends Employee{
	String designation;
	double salary;
	double incentives;
	String role;

	static String department;
	static String branch;
	static String company;

	static{
		department="Software-Trainning";
		branch="Noida";
		company="Capgemini";
		city="Jalandhar";
		state="Punjab";
		country="India";
	}

	public void task(){

		System.out.println("Trainning the trainee");
	}

	public void reverseKT()
	{
		System.out.println("Explaination about latest tool and teachnology about software development");
	}


	public void displaySoftDevInfo()
	{
		System.out.println("Software Trainee Info");
		System.out.println("---------------------");
		System.out.println("Id: "+id);
		System.out.println("Name: "+name);
		System.out.println("MailId: "+mailId);
		System.out.println("Contact Number: "+contactNumber);
		System.out.println("City: "+city);
		System.out.println("State: "+state);
		System.out.println("Country: "+country);
		System.out.println("Designation: "+designation);
		System.out.println("Slary: "+salary);
		System.out.println("Role: "+role);
		System.out.println("Incentives: "+incentives);


	}



}