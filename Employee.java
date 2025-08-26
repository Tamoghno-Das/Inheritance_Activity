class Employee
{	
	int employeeId;
    String employeeAddress;
	String employeeName;
	int employeePhone;
	double basicSalary;
	double specialAllowance = 250.80;
	double Hra = 1000.50;
	
	public Employee(int employeeId, String employeeName, String employeeAddress, int employeePhone)
	{
		this.employeeId=employeeId;
		this.employeeName=employeeName;
		this.employeeAddress=employeeAddress;
		this.employeePhone=employeePhone;
	}
	
	public void CalculateSalary()
	{
		double salary=0;
		salary = basicSalary + (basicSalary * specialAllowance/100) + (basicSalary * Hra/100);
		System.out.println("The Salary is :"+salary);
	}
	
	public void calculateTransportAllowance()
	{
		double transportAllowance=0;
		transportAllowance=	10/(100*basicSalary);
		System.out.println("The transportAllowance is :"+transportAllowance);
		
	}
}
	