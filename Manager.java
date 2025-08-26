class Manager extends Employee
{
	public Manager(int employeeId, String employeeName, String employeeAddress, 
	int employeePhone, double basicSalary)
	{
		super(employeeId,employeeName,employeeAddress,employeePhone);
		
		this.basicSalary=basicSalary;
	}
	@Override
	public void calculateTransportAllowance()
	{
		double transportAllowance=0;
		transportAllowance=	15/(100*basicSalary);
		System.out.println("The transportAllowance is :"+transportAllowance);
	}
}
					
						
	