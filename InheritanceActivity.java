class InheritanceActivity
{
	public static void main(String args[])
	{
		Manager m = new Manager(126534,"Peter","Chennai",907854,65000);
		m.CalculateSalary();
		m.calculateTransportAllowance();
		
		Trainee t = new Trainee(154968,"Tamoghno","Noida",985623,75000);
		t.CalculateSalary();
		t.calculateTransportAllowance();
	}
}