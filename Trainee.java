class Trainee extends Employee
{
	public Trainee(int employeeId, String employeeName, String employeeAddress, 
	int employeePhone, double basicSalary)
	{
		super(employeeId,employeeName,employeeAddress,employeePhone);
		
		this.basicSalary=basicSalary;
	}
	public void calculateTransportAllowance()
	{
		double transportAllowance=0;
		transportAllowance=	10/(100*basicSalary);
		System.out.println("The transportAllowance is :"+transportAllowance);
		
	}
}
	