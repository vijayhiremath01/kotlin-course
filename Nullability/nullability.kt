/**
 * ### Comprehensive Kotlin Operator Overloading & Standard Library Reference
 * * This utility serves as an advanced open-source reference demonstrating how Kotlin 
 * maps symbolic mathematical and logical operators to structural member functions 
 * under the hood, while safely handling nullable types (`Int?`).
 * * @author Vijay Hiremath / HitHub - vijayhiremath01
 * @see [Kotlin Operator Overloading](https://kotlinlang.org/docs/operator-overloading.html)
 */
fun main() {

    print("Please Enter a number: ") 
    val input = readln()
    
    // Core Ingestion & Fault Tolerance
    val inputAsInteger: Int? = input.toIntOrNull()

    println("\n=== DEEP DIVE: 10+ KOTLIN OPERATORS & UNDERLYING FUNCTIONS ===")

    /**
     * 1. REM RESIDUE MODULO OPERATOR
     * Symbol: `%` | Underlying Function: `rem()`
     * Evaluates the remainder of a division operation.
     */
    val remainderUnderTheHood = inputAsInteger?.rem(2) ?: 0
    val remainderSymbolic = if (inputAsInteger != null) inputAsInteger % 2 else 0
    println("1. Remainder (via .rem() vs %): $remainderUnderTheHood | $remainderSymbolic")

    /**
     * 2. STRUCTURAL EQUALITY
     * Symbol: `==` | Underlying Function: `equals()`
     * Safe by default: `==` in Kotlin automatically checks for nulls before executing `.equals()`.
     */
    val isEqualsFunction = inputAsInteger?.equals(10) ?: false
    val isEqualsSymbolic = inputAsInteger == 10
    println("2. Equality Check (via .equals() vs ==): $isEqualsFunction | $isEqualsSymbolic")

    /**
     * 3. ARITHMETIC ADDITION
     * Symbol: `+` | Underlying Function: `plus()`
     */
    val plusFunction = inputAsInteger?.plus(5) ?: 0
    val plusSymbolic = if (inputAsInteger != null) inputAsInteger + 5 else 0
    println("3. Addition (via .plus() vs +): $plusFunction | $plusSymbolic")

    /**
     * 4. ARITHMETIC SUBTRACTION
     * Symbol: `-` | Underlying Function: `minus()`
     */
    val minusFunction = inputAsInteger?.minus(5) ?: 0
    val minusSymbolic = if (inputAsInteger != null) inputAsInteger - 5 else 0
    println("4. Subtraction (via .minus() vs -): $minusFunction | $minusSymbolic")

    /**
     * 5. ARITHMETIC MULTIPLICATION
     * Symbol: `*` | Underlying Function: `times()`
     */
    val timesFunction = inputAsInteger?.times(2) ?: 0
    val timesSymbolic = if (inputAsInteger != null) inputAsInteger * 2 else 0
    println("5. Multiplication (via .times() vs *): $timesFunction | $timesSymbolic")

    /**
     * 6. ARITHMETIC DIVISION
     * Symbol: `/` | Underlying Function: `div()`
     */
    val divFunction = inputAsInteger?.div(2) ?: 0
    val divSymbolic = if (inputAsInteger != null) inputAsInteger / 2 else 0
    println("6. Division (via .div() vs /): $divFunction | $divSymbolic")

    /**
     * 7 & 8. UNARY INCREMENT & DECREMENT
     * Symbols: `++` / `--` | Underlying Functions: `inc()` / `dec()`
     * Note: `inc()` and `dec()` return a new value; they do not modify the immutable `val`.
     */
    val incremented = inputAsInteger?.inc() ?: 0
    val decremented = inputAsInteger?.dec() ?: 0
    println("7. Increment (via .inc()): $incremented")
    println("8. Decrement (via .dec()): $decremented")

    /**
     * 9. UNARY MINUS (Inversion)
     * Symbol: `-variable` | Underlying Function: `unaryMinus()`
     * Flips the sign of the numeric value.
     */
    val invertedFunction = inputAsInteger?.unaryMinus() ?: 0
    val invertedSymbolic = if (inputAsInteger != null) -inputAsInteger else 0
    println("9. Sign Inversion (via .unaryMinus() vs -): $invertedFunction | $invertedSymbolic")

    /**
     * 10. COMPARISON (Greater Than / Less Than)
     * Symbols: `>`, `<`, `>=`, `<=` | Underlying Function: `compareTo()`
     * `compareTo` returns an Int: 0 if equal, positive if greater, negative if lesser.
     */
    val isGreaterThanFunction = inputAsInteger?.compareTo(5)?.let { it > 0 } ?: false
    val isGreaterThanSymbolic = if (inputAsInteger != null) inputAsInteger > 5 else false
    println("10. Comparison (via .compareTo() vs >): $isGreaterThanFunction | $isGreaterThanSymbolic")

    /**
     * 11. STRING REPRESENTATION STRUCTURE 
     * Function: `toString()`
     * Every class in Kotlin inherits `toString()`. Safe navigation prints "null" gracefully.
     */
    val stringRepresentation = inputAsInteger?.toString() ?: "Empty/Null String representation"
    println("11. Text Conversion (via .toString()): $stringRepresentation")

    /**
     * 12. SCOPE VALIDATION COALESCING
     * Function: `.let {}`
     * Executes functional logic contextually over the wrapped safely unboxed `it` instance.
     */
    println("\n--- Final Safe Functional Execution Chain ---")
    inputAsInteger?.let {
        println("Success! Code safely processed input raw Int value: $it")
    } ?: println("Execution aborted: Input parsing resolved to null.")
}