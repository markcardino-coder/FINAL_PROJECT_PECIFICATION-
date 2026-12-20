# CARDIÑO — Linear Approximation & Differential Error Estimator

## Files
- `Main.java` — console interface, input, and menu.
- `LinearApproximation.java` — model class and mathematical calculations.

## Mathematical formulas
For `f(x) = x^n`:
- Derivative: `f'(x) = n*x^(n-1)`
- Linear approximation at `a`: `L(x) = f(a) + f'(a)(x-a)`
- Differential: `df = f'(a)(x-a)`
- Absolute error: `|f(x)-L(x)|`
- Percentage error: `|f(x)-L(x)| / |f(x)| * 100`

## Run
Keep both Java files in the same NetBeans project and package. Run `Main.java`.
Terminal: `javac Main.java LinearApproximation.java` then `java Main`.

## AI assistance disclosure
AI assistance was used to help draft the initial code and documentation. Review, test, and understand the code before submission.
