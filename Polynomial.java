import java.util.Arrays;

public class Polynomial
{
    private double[] coef;

    public Polynomial()
    {
        this.coef = new double[] {0.0};
    }

    public Polynomial(double[] coefficients)
    {
        if (coefficients == null || coefficients.length == 0)
        {
        	this.coef = new double[] {0.0};
        }
        else
        {
            this.coef = Arrays.copyOf(coefficients, coefficients.length);
        }
    }

    public Polynomial add(Polynomial other)
    {
        if (other == null)
        {
            return new Polynomial(this.coef);
        }
        int len1 = this.coef.length;
        int len2 = other.coef.length;
        int max_len = Math.max(len1, len2);
        double[] sum = new double[max_len];
        for (int i = 0; i < max_len; i++)
        {
            double a;
            double b;
            if (i < len1) 
            {
                a = this.coef[i];
            } else
            {
                a = 0.0;
            }
            if (i < len2)
            {
                b = other.coef[i];
            } else
            {
                b = 0.0;
            }
            sum[i] = a + b;
        }
        return new Polynomial(sum);
    }

    public double evaluate(double x)
    {
        double result = 0.0;
        for (int i = coef.length - 1; i >= 0; i--)
        {
        	result = result * x + coef[i];
        }
        return result;
    }

    public boolean hasRoot(double x)
    {
    	double val = evaluate(x);
    	return Math.abs(val) < 1e-6;
	}
}
