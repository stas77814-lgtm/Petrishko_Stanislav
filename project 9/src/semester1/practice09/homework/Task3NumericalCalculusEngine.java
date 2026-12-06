package semester1.practice09.homework;

    abstract class AbstractFunction1D {
        private final String expressionName;
        public AbstractFunction1D(String expressionName) {
            this.expressionName = expressionName;
        }
        public String getExpressionName() {
            return expressionName;
        }
        public abstract double evaluate(double x);
        public abstract double analyticDerivative(double x);
        public final double numericalDerivative(double x) {
            double h = 1e-5;
            return (evaluate(x + h) - evaluate(x - h)) / (2.0 * h);
        }
        public final double getDerivativeError(double x) {
            return Math.abs(analyticDerivative(x) - numericalDerivative(x));
        }
        public final double integrateTrapezoidal(double a, double b, int intervals) {
            int n = (intervals <= 0) ? 1000 : intervals;
            double dx = (b - a) / n;
            double sum = 0.5 * (evaluate(a) + evaluate(b));
            for (int i = 1; i < n; i++) {
                sum += evaluate(a + i * dx);
            }
            return sum * dx;
        }
        @Override
        public String toString() {
            return expressionName;
        }
    }

    class PolynomialFunction extends AbstractFunction1D {
        private final double[] coeffs;
        public PolynomialFunction(String name, double[] coeffs) {
            super(name);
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
        public double analyticDerivative(double x) {
            double res = 0.0;
            for (int i = 1; i < coeffs.length; i++) {
                res += i * coeffs[i] * Math.pow(x, i - 1);
            }
            return res;
        }
    }

    class SineWaveFunction extends AbstractFunction1D {
        private final double amplitude;
        private final double omega;
        private final double phase;
        public SineWaveFunction(String name, double amplitude, double omega, double phase) {
            super(name);
            this.amplitude = amplitude;
            this.omega = omega;
            this.phase = phase;
        }
        @Override
        public double evaluate(double x) {
            return amplitude * Math.sin(omega * x + phase);
        }
        @Override
        public double analyticDerivative(double x) {
            return amplitude * omega * Math.cos(omega * x + phase);
        }
    }

    class CompositeFunction1D extends AbstractFunction1D {
        private final AbstractFunction1D outer;
        private final AbstractFunction1D inner;
        public CompositeFunction1D(AbstractFunction1D outer, AbstractFunction1D inner) {
            super("(" + outer.getExpressionName() + " o " + inner.getExpressionName() + ")");
            this.outer = outer;
            this.inner = inner;
        }
        @Override
        public double evaluate(double x) {
            return outer.evaluate(inner.evaluate(x));
        }
        @Override
        public double analyticDerivative(double x) {
            return outer.analyticDerivative(inner.evaluate(x)) * inner.analyticDerivative(x);
        }
    }

    public class Task3NumericalCalculusEngine {
        public static void main(String[] args) {
            PolynomialFunction g = new PolynomialFunction("x^2 + 1", new double[]{1.0, 0.0, 1.0});
            System.out.println("Многочлен g(x) = " + g);
            System.out.println("g(2.0) = " + g.evaluate(2.0));
            System.out.println("Похідна g'(2.0) = " + g.analyticDerivative(2.0));
            System.out.println("Інтеграл [0; 3] = " + g.integrateTrapezoidal(0.0, 3.0, 1000));
            SineWaveFunction f = new SineWaveFunction("2*sin(x)", 2.0, 1.0, 0.0);
            System.out.println("Функція f(x) = " + f);
            System.out.println("Інтеграл [0; pi] = " + f.integrateTrapezoidal(0.0, Math.PI, 1000));
            CompositeFunction1D h = new CompositeFunction1D(f, g);
            System.out.println("Композиція H(x) = " + h);
            System.out.println("H(1.5) = " + h.evaluate(1.5));
            System.out.println("Аналітична похідна H'(1.5) = " + h.analyticDerivative(1.5));
            System.out.println("Чисельна похідна H'(1.5) = " + h.numericalDerivative(1.5));
            System.out.println("Похибка = " + h.getDerivativeError(1.5));
        }
    }


