package controller;
public class DivisaoController
{
	public DivisaoController ()
	{
		super ();
	}
	public int divisao (int dividendo, int divisor)
	{
		if (dividendo < divisor)
		{
			return dividendo;
		}
		else
		{
			dividendo = dividendo - divisor;
			return divisao(dividendo, divisor);
		}
	}
}