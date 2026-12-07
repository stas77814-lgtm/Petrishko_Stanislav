package semester1.practice10.homework;

interface Evaluable1D {
    double EPSILON = 1e-7;
    double evaluate(double x);
}
interface Integrable1D extends Evaluable1D {
    default double integrateSimpson(double a, double b, int n) {
        if (n < 2) {
            n = 100;}
        if (n % 2 != 0) {
            n++;}
        double h = (b - a) / n;
        double sum = evaluate(a) + evaluate(b);
        for (int i = 1; i < n; i++) {
            double x = a + i * h;
            if (i % 2 == 0) {
                sum += 2.0 * evaluate(x);
            } else {
                sum += 4.0 * evaluate(x);
            }
        }
        return (h / 3.0) * sum;
    }
}
interface Differentiable1D extends Evaluable1D {
    double derivative(double x);
    default double numericalDerivative(double x) {
        double h = 1e-5;
        return (evaluate(x + h) - evaluate(x - h)) / (2.0 * h);
    }
}
interface NewtonRootFindable extends Differentiable1D {
    default double findRootNewton(double x0, int maxIter) {
        double x = x0;
        for (int i = 0; i < maxIter; i++) {
            double y = evaluate(x);
            if (Math.abs(y) <= EPSILON) {
                break;
            }
            double dy = derivative(x);
            if (Math.abs(dy) < 1e-12) {
                break;
            }
            x = x - y / dy;
        }
        return x;
    }
}
abstract class AbstractMathFunction implements Integrable1D {
    private final String formulaTitle;
    public AbstractMathFunction(String formulaTitle) {
        this.formulaTitle = formulaTitle;
    }
    public final String getFormulaTitle() {
        return formulaTitle;
    }
    @Override
    public String toString() {
        return formulaTitle;
    }
}
final class PolynomialFunction extends AbstractMathFunction implements NewtonRootFindable {
    private final double[] coeffs;
    public PolynomialFunction(String title, double[] coeffs) {
        super(title);
        if (coeffs == null || coeffs.length == 0) {
            this.coeffs = new double[]{0.0};
        } else {
            this.coeffs = new double[coeffs.length];
            for (int i = 0; i < coeffs.length; i++) {
                this.coeffs[i] = coeffs[i];
            }
        }
    }
    public double[] getCoefficients() {
        double[] copy = new double[coeffs.length];
        for (int i = 0; i < coeffs.length; i++) {
            copy[i] = coeffs[i];
        }
        return copy;
    }
    @Override
    public double evaluate(double x) {
        double res = 0.0;
        for (int i = 0; i < coeffs.length; i++) {
            res += coeffs[i] * Math.pow(x, i);
        }
        return res;
    }
    @Override
    public double derivative(double x) {
        double res = 0.0;
        for (int i = 1; i < coeffs.length; i++) {
            res += i * coeffs[i] * Math.pow(x, i - 1);
        }
        return res;
    }
}
class DampedHarmonyFunction extends AbstractMathFunction implements NewtonRootFindable {
    private final double amplitude;
    private final double decayRate;
    private final double omega;
    public DampedHarmonyFunction(String title, double amplitude, double decayRate, double omega) {
        super(title);
        this.amplitude = amplitude;
        this.decayRate = decayRate;
        this.omega = omega;
    }
    @Override
    public double evaluate(double x) {
        return amplitude * Math.exp(-decayRate * x) * Math.cos(omega * x);
    }
    @Override
    public double derivative(double x) {
        return -amplitude * Math.exp(-decayRate * x) * (decayRate * Math.cos(omega * x) + omega * Math.sin(omega * x));
    }
}
class StepHeavisideFunction extends AbstractMathFunction {
    private final double threshold;
    private final double lowValue;
    private final double highValue;
    public StepHeavisideFunction(String title, double threshold, double lowValue, double highValue) {
        super(title);
        this.threshold = threshold;
        this.lowValue = lowValue;
        this.highValue = highValue;
    }
    @Override
    public double evaluate(double x) {
        if (x < threshold) {
            return lowValue;
        }
        return highValue;
    }
}
public class Task3NumericalCalculusAndRootPolymorphism {
    public static void main(String[] args) {
        AbstractMathFunction[] funcs = new AbstractMathFunction[3];
        funcs[0] = new PolynomialFunction("x^3 - 2x - 5", new double[]{-5.0, -2.0, 0.0, 1.0});
        funcs[1] = new DampedHarmonyFunction("4*e^(-0.5x)*cos(2x)", 4.0, 0.5, 2.0);
        funcs[2] = new StepHeavisideFunction("Step(x)", 1.5, 2.0, 5.0);
        for (int i = 0; i < funcs.length; i++) {
            AbstractMathFunction fn = funcs[i];
            System.out.println("Функція: " + fn.getFormulaTitle());
            System.out.println("Інтеграл [0; 3] = " + fn.integrateSimpson(0.0, 3.0, 100));
            if (fn instanceof NewtonRootFindable rf) {
                System.out.println("Похідна в x=2.0: " + rf.derivative(2.0));
                System.out.println("Корінь рівняння: " + rf.findRootNewton(1.5, 50));
            } else {
                System.out.println("Пошук кореня пропущено");
            }
        }
    }
}