# Jobsheet 12 – Functions 1

**Course:** Programming Fundamentals 2026 – D4 Informatics Engineering, Politeknik Negeri Malang

| | |
|---|---|
| **Name** | M. Thoriq Aadila D. |
| **Student ID (NIM)** | 264107020035 |
| **Class / Attendance No.** | 1I / 19 |

> **Note:** in every file and class name, `AttendanceNo` is a placeholder. Replace it with your own attendance number (for example `CafeAttendance07`) and change the class name inside the file so that it matches the file name.
> The screenshots are terminal outputs of the programs in the `src/` folder.

---

## Table of Contents

1. [Objectives](#1-objectives)
2. [Practical Work](#2-practical-work)
   - [Experiment 1 – Function Without Parameters](#21-experiment-1-creating-a-function-without-parameters)
   - [Experiment 2 – Function With Parameters](#22-experiment-2-creating-a-function-with-parameters)
   - [Experiment 3 – Function With a Return Value](#23-experiment-3-creating-a-function-with-a-return-value)
   - [Experiment 4 – Varargs Functions](#24-experiment-4-varargs-functions)
   - [Experiment 5 – With Functions vs Without Functions](#25-experiment-5-writing-programs-with-functions-versus-without-functions)
3. [Assignment](#3-assignment)
4. [Project Structure and How to Run](#4-project-structure-and-how-to-run)

---

## 1. Objectives

1. Understand how to use `static` functions in Java with parameters and return values.
2. Write programs using `static` functions and execute those functions.
3. Use varargs parameters and compare programs written with and without functions.

---

## 2. Practical Work

## 2.1 Experiment 1: Creating a Function Without Parameters

### Steps

1. Create a package `Jobsheet12`, then a class `CafeAttendanceNo.java`.
2. Create the `Menu()` function that prints the cafe menu.
3. Create the `main` function and call `Menu()` from inside it.
4. Run the program, then commit and push it to Git.

**Source code:** `src/exp1_menu/CafeAttendanceNo.java`

```java
public class CafeAttendanceNo {
    public static void Menu() {
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static void main(String[] args) {
        Menu();
    }
}
```

**Output:**

![Output of Experiment 1](images/exp1_run.png)

**Commit and push:**

```bash
git add .
git commit -m "Jobsheet 12 - Experiment 1: function without parameters"
git push
```

### Questions

#### Question 1
**Does a function without parameters always have to be of type `void`? Give one example of a parameterless function that returns a value.**

**Answer:** No. "Without parameters" only means that the parentheses are empty. The return type is a separate decision: `void` means the function returns nothing, but a parameterless function can return any type (`int`, `double`, `String`, `boolean`, an array, and so on).

Example in the cafe program – `menuCount()` returns the number of menu items:

```java
public static int menuCount() {
    return 6;
}
```

It is used like this: `System.out.println("Number of menu items: " + menuCount());` (see the output in Question 2, last line).

#### Question 2
**Call `Menu()` three times, compare with writing the statements three times in `main`: how many lines? What are the benefits of functions?**

**Source code:** `src/exp1_menu/CafeQuestionsAttendanceNo.java`

```java
// Questions 1 and 2: parameterless function with a return value,
// and calling Menu() three times.
public class CafeQuestionsAttendanceNo {
    public static void Menu() {
        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    // A function WITHOUT parameters that RETURNS a value
    public static int menuCount() {
        return 6;
    }

    public static void main(String[] args) {
        Menu();
        Menu();
        Menu();
        System.out.println("Number of menu items: " + menuCount());
    }
}
```

**Output:**

![Menu() called three times](images/exp1_q2_three_calls.png)

**Answer:**

| Approach | Lines needed |
|---|---|
| Without a function (3 × the `println` statements written in `main`) | 3 × 9 = **27 lines** |
| With a function (9 `println` lines written once + 3 calls) | 9 + 3 = **12 lines** (14 if the declaration line and the closing brace are counted) |

Benefits of using functions:

- **Reusability** – write once, call as many times as needed.
- **Shorter code** – the program is smaller and easier to read.
- **Easy maintenance** – if a price or a text changes, it is edited in one place only, not in three copies.
- **Readability** – `Menu();` tells *what* happens without showing *how*.

#### Question 3
**Remove `static` from `Menu()` and compile. What error appears and why?**

```java
public void Menu() {   // 'static' removed
    ...
}
```

**Output:**

![Compile error after removing static](images/exp1_q3_error_no_static.png)

**Answer:** The compiler reports:

```text
error: non-static method Menu() cannot be referenced from a static context
```

`main` is `static`, so it belongs to the *class* and runs without any object being created. A non-static function belongs to an *object*, so it can only be called through an object. Inside `main` there is no object, therefore the compiler refuses the call `Menu();`.
Two ways to fix it: put `static` back, or create an object first (`new CafeAttendanceNo().Menu();`).

#### Question 4
**Move `Menu()` below `main`. Does the result change? Describe the execution flow and explain why the order of functions in a class does not matter.**

```java
public class CafeAttendanceNo {
    public static void main(String[] args) {
        Menu();
    }

    public static void Menu() {
        // ... println statements ...
    }
}
```

**Output:**

![Menu() written below main](images/exp1_q4_menu_below_main.png)

**Answer:** The result does **not** change. Execution flow:

1. The compiler reads the *whole* class first and registers every function in it (`main` and `Menu`).
2. The JVM starts the program and always looks for `public static void main(String[] args)`. Execution begins there, wherever `main` is written in the file.
3. `main` runs line by line. The statement `Menu();` makes the program jump to the `Menu` function.
4. The `println` statements in `Menu` run from top to bottom, so the menu appears on the screen.
5. At the closing brace of `Menu`, control returns to `main`, right after the call.
6. `main` has no more statements, so the program ends.

The order in which functions are *written* does not matter because the execution order is decided by **which function is called and when**, not by the position of the function in the file. Position only affects readability.

---

## 2.2 Experiment 2: Creating a Function With Parameters

### Steps

1. Reopen `CafeAttendanceNo.java`.
2. Change `Menu` so it has two parameters: `String customerName` and `boolean isMember`.
3. Call `Menu("Andi", true);` from `main`.
4. Run it, then change the call to `Menu("Budi", false);` and compare.

**Source code:** `src/exp2_parameters/CafeAttendanceNo.java`

```java
public class CafeAttendanceNo {
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static void main(String[] args) {
        Menu("Andi", true);
        // Step 4: replace the line above with the line below and compare
        // Menu("Budi", false);
    }
}
```

**Output – `Menu("Andi", true)`:**

![Menu("Andi", true)](images/exp2_andi_member.png)

**Output – `Menu("Budi", false)`:**

![Menu("Budi", false)](images/exp2_budi_nonmember.png)

### Questions

#### Question 1
**What is the purpose of parameters? How do the values passed from `main` affect the output?**

**Answer:** Parameters let a function receive *different input each time it is called*, so one function can handle many situations instead of being fixed to one.

| Call | `customerName` | `isMember` | Result |
|---|---|---|---|
| `Menu("Andi", true)` | `"Andi"` | `true` | Prints `Welcome, Andi!` **and** the member message (`10% off`) |
| `Menu("Budi", false)` | `"Budi"` | `false` | Prints `Welcome, Budi!` and **skips** the member message |

- `customerName` changes the text of the greeting.
- `isMember` is used in the condition `if (isMember)`: `true` runs the member message, `false` skips it.
- The menu list is the same in both calls, because it does not depend on any parameter.

#### Question 2
**Explain the difference between a parameter and an argument.**

**Answer:**

- A **parameter** is the variable written in the function *declaration*: in `Menu(String customerName, boolean isMember)` the parameters are `customerName` and `isMember`. It is a placeholder with a name and a type.
- An **argument** is the actual value written in the function *call*: in `Menu("Andi", true)` the arguments are `"Andi"` and `true`.

When the function is called, each argument is copied into the parameter in the same position: `customerName = "Andi"` and `isMember = true`.

#### Question 3
**Try `Menu()` and `Menu(true, "Andi")` one at a time. What error appears? What rules must arguments follow?**

**Output – `Menu();`:**

![Error when calling Menu() without arguments](images/exp2_q3_error_no_args.png)

**Output – `Menu(true, "Andi");`:**

![Error when the argument order is wrong](images/exp2_q3_error_wrong_order.png)

**Answer:**

- `Menu()` → `method Menu in class CafeAttendanceNo cannot be applied to given types; required: String,boolean; found: no arguments; reason: actual and formal argument lists differ in length`.
- `Menu(true, "Andi")` → `... found: boolean,String; reason: argument mismatch; boolean cannot be converted to String`.

Rules for arguments:

1. The **number** of arguments must be the same as the number of parameters.
2. The **order** of arguments must follow the order of the parameters.
3. The **type** of each argument must match (or be convertible to) the type of its parameter.

The *names* of the variables do not matter, only the number, order and type of the values.

#### Question 4
**Add the parameter `visitHour` (Happy Hour 14–16), read inputs with `Scanner`, and test for "Budi", a member, arriving at 15:00.**

**Source code:** `src/exp2_parameters/CafeVisitHourAttendanceNo.java`

```java
import java.util.Scanner;

// Question 4: Menu() with the extra parameter visitHour, input from Scanner
public class CafeVisitHourAttendanceNo {
    public static void Menu(String customerName, boolean isMember, int visitHour) {
        System.out.println("Welcome, " + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        if (visitHour >= 14 && visitHour <= 16) {
            System.out.println("Happy Hour! 20% discount on all drinks");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();

        System.out.print("Are you a member? (y/n): ");
        String answer = sc.next();
        boolean isMember = answer.equalsIgnoreCase("y");

        System.out.print("Enter visit hour (0-23): ");
        int visitHour = sc.nextInt();

        System.out.println();
        Menu(customerName, isMember, visitHour);
        sc.close();
    }
}
```

**Output (Budi, member `y`, hour 15):**

![Happy Hour test](images/exp2_q4_happy_hour.png)

**Answer:** Because 15 is between 14 and 16 (`visitHour >= 14 && visitHour <= 16`), the message `Happy Hour! 20% discount on all drinks` appears, together with the member message.

#### Question 5
**Write the output of the `changeName` program and explain why `name` in `main` is not changed.**

**Source code:** `src/exp2_parameters/ChangeNameAttendanceNo.java`

```java
// Question 5: a parameter is a separate (local) variable
public class ChangeNameAttendanceNo {
    public static void changeName(String name) {
        name = "Guest";
        System.out.println("Inside the function: " + name);
    }

    public static void main(String[] args) {
        String name = "Andi";
        changeName(name);
        System.out.println("In main: " + name);
    }
}
```

**Output:**

![Output of changeName](images/exp2_q5_change_name.png)

**Answer:** The output is `Inside the function: Guest` and `In main: Andi`.

Java passes arguments **by value**: when `changeName(name)` is called, the value of the argument is *copied* into the parameter `name`. This parameter is a **different, separate local variable** that only exists inside `changeName`. The statement `name = "Guest";` changes only that local copy. The variable `name` in `main` is another variable in another scope (they just share the same name), so it still holds `"Andi"`.

So a parameter is **not the same** as a variable in `main`: it is a new local variable that is only *initialised* with the value of the argument.

---

## 2.3 Experiment 3: Creating a Function with a Return Value

### Steps

1. Reopen `CafeAttendanceNo.java`.
2. Create `calculateTotalPriceAttendanceNo(int menuChoice, int itemCount)` that returns the total price, with the price list as an array.
3. In `main`, show the menu with `Menu()`, then read `menuChoice` and `itemCount`.
4. Call the function, store the return value in `totalPayment`, and print it.
5. Add `import java.util.Scanner;` at the top of the file.
6. Run the program and check the total.

**Source code:** `src/exp3_return/CafeAttendanceNo.java`

```java
import java.util.Scanner;

public class CafeAttendanceNo {
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static int calculateTotalPriceAttendanceNo(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);

        System.out.print("\nEnter the menu number you want to order: ");
        int menuChoice = sc.nextInt();
        System.out.print("Enter the number of items you want to order: ");
        int itemCount = sc.nextInt();

        int totalPayment = calculateTotalPriceAttendanceNo(menuChoice, itemCount);

        System.out.println("Total price for your order: Rp" + totalPayment);
    }
}
```

**Output (menu 2 = Cappuccino, 3 portions: 3 × Rp 20,000):**

![Output of Experiment 3](images/exp3_run.png)

The total shown (`Rp60000`) matches the price and the quantity ordered.

### Questions

#### Question 1
**State the return type and parameters of `calculateTotalPriceAttendanceNo`. When does a function need a return value?**

**Answer:**

- Return type: `int` (the total price in rupiah).
- Parameters:
  - `int menuChoice` – the menu number chosen by the customer (1–6). It is converted to an array index with `menuChoice - 1` to find the price.
  - `int itemCount` – the number of portions ordered.
- `Menu()` is `void`: it only *does something* (prints the menu) and gives nothing back to the caller.

A function **needs a return value** when the caller must use its result afterwards (store it, calculate with it, compare it, print it later) – like `totalPayment` here. A function **does not need one** when its job is only an action, such as printing text.

#### Question 2
**Experiment (a): call the function without storing the result. Experiment (b): delete `return totalPrice;`.**

**(a)** Calling `calculateTotalPriceAttendanceNo(menuChoice, itemCount);` as a stand-alone statement is **legal**: the program compiles and runs, but the returned value is thrown away (and the function prints nothing, so nothing visible happens).

**(b)** Deleting `return totalPrice;` causes a **compile error**:

![Error when return is deleted](images/exp3_q2b_error_missing_return.png)

**Conclusion:** a function whose return type is not `void` **must** return a value on every possible path (otherwise: `missing return statement`). The caller, however, is free to ignore the returned value – it is not required to store it, but then the result is wasted.

#### Question 3
**Enter menu number 7, then 0. What error appears and why? Then modify the program (a) multiple menu items and grand total, (b) reject numbers outside 1–6.**

**Output – menu number 7:**

![Menu number 7](images/exp3_q3_menu7.png)

**Output – menu number 0:**

![Menu number 0](images/exp3_q3_menu0.png)

**Answer:** Both produce `java.lang.ArrayIndexOutOfBoundsException`.

- Menu 7 → index `7 - 1 = 6`, but the array `itemPrices` has 6 elements with valid indexes 0–5.
- Menu 0 → index `0 - 1 = -1`, and an index can never be negative.

The cause is that the program uses `menuChoice` as an array index without checking that it is inside the range 1–6.

**Modified program** (`src/exp3_return/CafeOrderAttendanceNo.java`): it asks for menu numbers in a loop until the user enters `0` (so several menu types can be ordered), adds each subtotal to a grand total, and rejects numbers outside 1–6 with `Menu not available`. It also contains the function for Question 4, so the full code is shown in Question 4.

#### Question 4
**Create `calculateDiscount(int total, String promoCode, boolean isMember)`.**

**Rules used:**

- `DISCOUNT50` → 50%; `DISCOUNT30` → 30%; any other code → prints `Invalid promo code` and no promo discount.
- Members get an **additional** 10% (added to the promo percentage, both calculated from the original total).
- `main` displays the total price, the discount amount, and the total to be paid.
- **Hint about `int` division:** the discount is calculated as `total * percent / 100` – *multiply first, then divide*. If it were written as `percent / 100 * total`, then `30 / 100` would be `0` in integer arithmetic and the discount would always be 0.

**Source code:** `src/exp3_return/CafeOrderAttendanceNo.java`

```java
import java.util.Scanner;

// Questions 3 and 4: many menu items, menu validation, promo code and member discount
public class CafeOrderAttendanceNo {
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, enjoy 10% off every purchase!");
        }

        System.out.println("===== CAFE RESTAURANT MENU =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Toast - Rp 10,000");
        System.out.println("6. Fried Noodles - Rp 18,000");
        System.out.println("================================");
        System.out.println("Please choose the menu you would like.");
    }

    public static int calculateTotalPriceAttendanceNo(int menuChoice, int itemCount) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemCount;
        return totalPrice;
    }

    // Returns the discount amount (in rupiah).
    // Multiply FIRST, then divide, so the int result is not truncated to 0.
    public static int calculateDiscount(int total, String promoCode, boolean isMember) {
        int percent = 0;

        if (promoCode.equals("DISCOUNT50")) {
            percent = 50;
        } else if (promoCode.equals("DISCOUNT30")) {
            percent = 30;
        } else {
            System.out.println("Invalid promo code");
        }

        if (isMember) {
            percent += 10; // additional 10% for members
        }

        return total * percent / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String customerName = sc.nextLine();
        System.out.print("Are you a member? (y/n): ");
        boolean isMember = sc.next().equalsIgnoreCase("y");

        System.out.println();
        Menu(customerName, isMember);

        int grandTotal = 0;
        while (true) {
            System.out.print("\nEnter the menu number (0 to finish): ");
            int menuChoice = sc.nextInt();

            if (menuChoice == 0) {
                break;
            }
            if (menuChoice < 1 || menuChoice > 6) {
                System.out.println("Menu not available");
                continue;
            }

            System.out.print("Enter the number of items you want to order: ");
            int itemCount = sc.nextInt();

            int subtotal = calculateTotalPriceAttendanceNo(menuChoice, itemCount);
            System.out.println("Subtotal: Rp" + subtotal);
            grandTotal += subtotal;
        }

        System.out.print("Enter promo code: ");
        String promoCode = sc.next();

        int discount = calculateDiscount(grandTotal, promoCode, isMember);
        int toPay = grandTotal - discount;

        System.out.println("\n===== PAYMENT SUMMARY =====");
        System.out.println("Total price   : Rp" + grandTotal);
        System.out.println("Discount      : Rp" + discount);
        System.out.println("Total to pay  : Rp" + toPay);
        sc.close();
    }
}
```

**Output – member, items 1 ×2 and 3 ×1, one invalid menu (7), promo `DISCOUNT30`:**

![Order with promo code and member discount](images/exp3_q4_order_member.png)

Check: total = 2 × 15,000 + 22,000 = Rp52,000; discount = (30% + 10%) × 52,000 = Rp20,800; to pay = Rp31,200. ✔

**Output – non-member with an invalid promo code:**

![Invalid promo code](images/exp3_q4_order_invalid_promo.png)

---

## 2.4 Experiment 4: Varargs Functions

### Steps

1. Create the class `CafeVisitorsAttendanceNo.java`.
2. Create `listVisitors` (void) with a varargs parameter `String... visitorNames`.
3. Call it from `main` with several arguments.
4. Add calls with 1 and 4 arguments and compare the output.

**Source code:** `src/exp4_varargs/CafeVisitorsAttendanceNo.java`

```java
public class CafeVisitorsAttendanceNo {
    static void listVisitors(String... visitorNames) {
        System.out.println("Visitor Name List:");
        for (int i = 0; i < visitorNames.length; i++) {
            System.out.println("- " + visitorNames[i]);
        }
    }

    public static void main(String[] args) {
        listVisitors("Ali", "Budi", "Citra");
        listVisitors("Andi");
        listVisitors("Doni", "Eti", "Fahmi", "Galih");
    }
}
```

**Output:**

![Output of Experiment 4](images/exp4_run.png)

The same function accepts 3, 1 and 4 arguments; the number of lines printed follows the number of arguments.

### Questions

#### Question 1
**What does `String... visitorNames` mean? How many arguments can be passed? Call `listVisitors()` without arguments.**

**Answer:** `String...` is a **varargs** (variable-length arguments) parameter. The function can be called with **zero, one, or many** `String` arguments. Inside the function, Java collects them into an array.

Calling `listVisitors();` produces **no compile-time error and no run-time error**; the program still runs. Because the array is empty (`length == 0`), the loop does not run, so the output is only the header:

```text
Visitor Name List:
```

(This is the first output in the screenshot of Question 2.)

#### Question 2
**Prove that `visitorNames` is an array: (a) use a for-each loop, (b) pass an array.**

**Source code:** `src/exp4_varargs/VarargsQuestionsAttendanceNo.java` (this file also contains the answers of Questions 3 and 4)

```java
// Questions 1-4 of Experiment 4
public class VarargsQuestionsAttendanceNo {
    // Q2a: the same function, now using a for-each loop
    static void listVisitors(String... visitorNames) {
        System.out.println("Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    // Q3: a normal parameter BEFORE the varargs parameter
    static void listVisitors(int tableNumber, String... visitorNames) {
        System.out.println("Table " + tableNumber + " - Visitor Name List:");
        for (String name : visitorNames) {
            System.out.println("- " + name);
        }
    }

    // Q4: sum of all prices passed in
    static int calculateTotalPurchase(int... prices) {
        int total = 0;
        for (int price : prices) {
            total += price;
        }
        return total;
    }

    public static void main(String[] args) {
        // Q1: no arguments at all
        listVisitors();

        // Q2b: pass an array instead of separate arguments
        String[] guests = {"Ali", "Budi", "Citra"};
        listVisitors(guests);

        // Q3: table number + names
        listVisitors(5, "Doni", "Eti");

        // Q4: 1, 3 and 5 arguments
        System.out.println("Total (1 price)  : Rp" + calculateTotalPurchase(15000));
        System.out.println("Total (3 prices) : Rp" + calculateTotalPurchase(15000, 20000, 22000));
        System.out.println("Total (5 prices) : Rp" + calculateTotalPurchase(15000, 20000, 22000, 12000, 10000));
    }
}
```

**Output:**

![Output of the varargs questions](images/exp4_questions.png)

**Answer:**

- (a) `for (String name : visitorNames)` works – a for-each loop can only be used on arrays/collections, and `visitorNames.length` also works in Experiment 4.
- (b) `listVisitors(guests);` with `String[] guests = {"Ali", "Budi", "Citra"};` is accepted and prints the three names.

**Conclusion:** a varargs parameter *is* an array (`String...` works like `String[]`). When separate arguments are written, the compiler packs them into a new array automatically; an existing array can also be passed directly.

#### Question 3
**Change to `listVisitors(int tableNumber, String... visitorNames)`, then try `(String... visitorNames, int tableNumber)` and `(String... visitorNames, int... tableNumber)`.**

The valid version (`listVisitors(5, "Doni", "Eti")`) prints `Table 5 - Visitor Name List:` followed by the names (see the screenshot of Question 2).

**Error for `(String... visitorNames, int tableNumber)`:**

![Varargs not last parameter](images/exp4_q3a_error.png)

**Error for `(String... visitorNames, int... tableNumber)`:**

![Two varargs parameters](images/exp4_q3b_error.png)

**Two rules for varargs parameters in Java:**

1. A varargs parameter must be the **last** parameter in the parameter list (normal parameters come before it).
2. A method can have **only one** varargs parameter (a consequence of rule 1 – the second form fails with the same error).

#### Question 4
**Create `calculateTotalPurchase(int... prices)` and test it with 1, 3 and 5 arguments.**

The function is in `VarargsQuestionsAttendanceNo.java` (shown above):

```java
static int calculateTotalPurchase(int... prices) {
    int total = 0;
    for (int price : prices) {
        total += price;
    }
    return total;
}
```

The results are shown in the last three lines of the output screenshot of Question 2:

| Arguments | Calculation | Result |
|---|---|---|
| 1 | 15,000 | Rp15000 |
| 3 | 15,000 + 20,000 + 22,000 | Rp57000 |
| 5 | 15,000 + 20,000 + 22,000 + 12,000 + 10,000 | Rp79000 |

---

## 2.5 Experiment 5: Writing Programs with Functions versus Without Functions

### Steps

1. Create the class `CuboidCalculatorAttendanceNo.java`.
2. Write the area and volume program **without** functions.
3. Write it again **with** the functions `calculateArea`, `calculateVolume` and `main`.
4. Validate the results with sample input.

**Without functions** – `src/exp5_functions/without_functions/CuboidCalculatorAttendanceNo.java`

```java
import java.util.Scanner;

public class CuboidCalculatorAttendanceNo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int length, width, height, area, volume;

        System.out.println("Enter the length");
        length = input.nextInt();

        System.out.println("Enter the width");
        width = input.nextInt();

        System.out.println("Enter the height");
        height = input.nextInt();

        area = length * width;
        System.out.println("The area of the rectangle is " + area);
        volume = length * width * height;
        System.out.println("The volume of the cuboid is " + volume);

        input.close();
    }
}
```

**With functions** – `src/exp5_functions/with_functions/CuboidCalculatorAttendanceNo.java`

```java
import java.util.Scanner;

public class CuboidCalculatorAttendanceNo {
    static int calculateArea(int length, int width) {
        int area = length * width;
        return area;
    }

    static int calculateVolume(int height, int a, int b) {
        int volume = calculateArea(a, b) * height;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int length, width, height, area, volume;

        System.out.println("Enter the length");
        length = input.nextInt();

        System.out.println("Enter the width");
        width = input.nextInt();

        System.out.println("Enter the height");
        height = input.nextInt();

        area = calculateArea(length, width);
        System.out.println("The area of the rectangle is " + area);

        volume = calculateVolume(height, length, width);
        System.out.println("The volume of the cuboid is " + volume);
        input.close();
    }
}
```

**Validation – input length = 4, width = 3, height = 5:**

Without functions:

![Without functions](images/exp5_without_functions.png)

With functions:

![With functions](images/exp5_with_functions.png)

Check: area = 4 × 3 = 12; volume = 4 × 3 × 5 = 60. ✔

### Questions

#### Question 1
**Is the output the same? Describe the execution order of the version with functions.**

**Answer:** Yes, both versions print the same output (area 12, volume 60). Execution order of the version with functions:

1. The program starts in `main`; the `Scanner` is created and `length = 4`, `width = 3`, `height = 5` are read.
2. `main` calls `calculateArea(length, width)` → `calculateArea(4, 3)` runs, returns `12`, and the value is stored in `area`. `main` prints the area.
3. `main` calls `calculateVolume(height, length, width)` → `calculateVolume(5, 4, 3)`, so `height = 5`, `a = 4`, `b = 3`.
4. Inside `calculateVolume`, the expression `calculateArea(a, b) * height` needs the area first, so `calculateArea(4, 3)` is called **again** (this time from inside `calculateVolume`), returns `12`.
5. `12 * 5 = 60` is stored in `volume` and returned to `main`, which prints it.
6. `input.close()` runs and the program ends.

So `calculateArea` is called twice: once from `main` and once from `calculateVolume`.

#### Question 2
**Write the output of `FunctionTrace` without running it, then run it. Explain the order of calls on lines 18–21.**

**Source code:** `src/exp5_functions/with_functions/FunctionTrace.java`

```java
public class FunctionTrace {
    static int multiplyByTwo(int x) {
        return x * 2;
    }

    static int add(int a, int b) {
        return a + b;
    }

    static void display(int n) {
        for (int i = n; i > 0; i -= 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int a = multiplyByTwo(3);
        int b = add(a, multiplyByTwo(1));
        display(b);
        display(add(b, -a) + 1);
    }
}
```

**Output:**

![Output of FunctionTrace](images/exp5_q2_function_trace.png)

**Answer:** The output is `8 6 4 2` on the first line and `3 1` on the second line.

- Line 18: `multiplyByTwo(3)` → `6`, so `a = 6`.
- Line 19: the arguments are evaluated first: `multiplyByTwo(1)` → `2`; then `add(6, 2)` → `8`, so `b = 8`.
- Line 20: `display(8)` prints `i = 8, 6, 4, 2` (it goes down by 2 while `i > 0`).
- Line 21: the innermost call is evaluated first: `add(b, -a)` = `add(8, -6)` = `2`; then `+ 1` gives `3`; then `display(3)` prints `3 1` (next value `-1` stops the loop).

A function call used as an argument is always evaluated **first**, and its result becomes the argument of the outer call.

#### Question 3
**What if `calculateVolume(length, width, height)` is used instead of `calculateVolume(height, length, width)`?**

**Source code:** `src/exp5_functions/with_functions/CuboidSurfaceAttendanceNo.java` (shown in Question 4)

**Answer:** The *result is not different* (both print `60`, see the first lines of the screenshot in Question 4). The reason is that the volume is `a × b × height`, and multiplication is commutative, so the order does not change the product. However, the values land in the *wrong parameters*: `height` would hold the length (4), which is meaningless for the reader and would give wrong results if the formula were different.

Another example whose result becomes wrong when the arguments are swapped: `subtract(a, b)` → `subtract(10, 3)` = `7`, but `subtract(3, 10)` = `-7`.

Can the compiler detect the mistake? **Not here.** The compiler only checks the *number* and the *types* of arguments, and all of them are `int`, so a swapped order is still valid. In contrast, `Menu(true, "Andi")` in Experiment 2 is caught by the compiler, because `boolean` and `String` are different types, so it gives a compile error. Mistakes in argument order between parameters of the *same type* can only be found by testing and careful reading.

#### Question 4
**Add `calculateCuboidSurfaceArea` that uses `calculateArea`, and calculate 3 cuboids.**

```java
static int calculateCuboidSurfaceArea(int length, int width, int height) {
    return 2 * (calculateArea(length, width)
              + calculateArea(length, height)
              + calculateArea(width, height));
}
```

Full code of this part:

```java
// Question 3 and 4: argument order and surface area that re-uses calculateArea
public class CuboidSurfaceAttendanceNo {
    static int calculateArea(int length, int width) {
        return length * width;
    }

    static int calculateVolume(int height, int a, int b) {
        return calculateArea(a, b) * height;
    }

    static int calculateCuboidSurfaceArea(int length, int width, int height) {
        return 2 * (calculateArea(length, width)
                  + calculateArea(length, height)
                  + calculateArea(width, height));
    }

    // Q3: an example where swapping the arguments gives a WRONG result
    static int subtract(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        int length = 4, width = 3, height = 5;

        // Q3: correct order vs. swapped order
        System.out.println("calculateVolume(height, length, width) = " + calculateVolume(height, length, width));
        System.out.println("calculateVolume(length, width, height) = " + calculateVolume(length, width, height));
        System.out.println("subtract(10, 3) = " + subtract(10, 3));
        System.out.println("subtract(3, 10) = " + subtract(3, 10));
        System.out.println();

        // Q4: 3 cuboids of different sizes
        int[][] cuboids = {{4, 3, 5}, {2, 2, 2}, {6, 2, 3}};
        for (int i = 0; i < cuboids.length; i++) {
            int l = cuboids[i][0];
            int w = cuboids[i][1];
            int h = cuboids[i][2];
            System.out.println("Cuboid " + (i + 1) + " (" + l + " x " + w + " x " + h + ")");
            System.out.println("  Surface area: " + calculateCuboidSurfaceArea(l, w, h));
            System.out.println("  Volume      : " + calculateVolume(h, l, w));
        }
    }
}
```

**Output:**

![Surface area and volume of 3 cuboids](images/exp5_q3_q4_surface.png)

| Cuboid | Surface area | Volume |
|---|---|---|
| 4 × 3 × 5 | 94 | 60 |
| 2 × 2 × 2 | 24 | 8 |
| 6 × 2 × 3 | 72 | 36 |

**Comparison with the version without functions:** without functions, the formulas must be copied for every cuboid, for example:

```java
int surface1 = 2 * (l1 * w1 + l1 * h1 + w1 * h1);
int volume1  = l1 * w1 * h1;
int surface2 = 2 * (l2 * w2 + l2 * h2 + w2 * h2);
int volume2  = l2 * w2 * h2;
int surface3 = 2 * (l3 * w3 + l3 * h3 + w3 * h3);
int volume3  = l3 * w3 * h3;
```

The version **with functions** is more concise and easier to fix: each formula is written **once**, and every cuboid just calls the function. If a formula is wrong, it is fixed in **one place** and all calls are corrected at once. Without functions, every copy of the formula must be found and corrected, and it is easy to miss one.

---

## 3. Assignment

### Assignment 1: Solid Geometry Program

At least one function must call another function. Both variants are included, because they depend on the attendance number: **odd** numbers use the cylinder/cone program, **even** numbers use the cube/pyramid program. Use the one that matches your attendance number.

The `main` function shows a menu repeatedly, reads the input, calls the right function, and stops when the user chooses `0`.

#### 1a. Odd attendance number – `CylinderConeAttendanceNo`

Function calls: `cylinderVolume` calls `circleArea`; `cylinderSurfaceArea` calls `circleArea`; `coneVolume` calls `cylinderVolume` and divides by 3.

**Source code:** `src/assignment/CylinderConeAttendanceNo.java`

```java
import java.util.Locale;
import java.util.Scanner;

// Assignment 1 (odd attendance numbers)
public class CylinderConeAttendanceNo {
    static double circleArea(double r) {
        return Math.PI * r * r;
    }

    static double cylinderVolume(double r, double h) {
        return circleArea(r) * h;
    }

    static double cylinderSurfaceArea(double r, double h) {
        return 2 * circleArea(r) + 2 * Math.PI * r * h;
    }

    static double coneVolume(double r, double h) {
        return cylinderVolume(r, h) / 3;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // so decimals are typed with a dot (3.5)
        int choice;

        do {
            System.out.println("\n===== SOLID GEOMETRY MENU =====");
            System.out.println("1. Circle area");
            System.out.println("2. Cylinder volume");
            System.out.println("3. Cylinder surface area");
            System.out.println("4. Cone volume");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter radius: ");
                    double r = sc.nextDouble();
                    System.out.printf("Circle area = %.2f%n", circleArea(r));
                    break;
                }
                case 2: {
                    System.out.print("Enter radius: ");
                    double r = sc.nextDouble();
                    System.out.print("Enter height: ");
                    double h = sc.nextDouble();
                    System.out.printf("Cylinder volume = %.2f%n", cylinderVolume(r, h));
                    break;
                }
                case 3: {
                    System.out.print("Enter radius: ");
                    double r = sc.nextDouble();
                    System.out.print("Enter height: ");
                    double h = sc.nextDouble();
                    System.out.printf("Cylinder surface area = %.2f%n", cylinderSurfaceArea(r, h));
                    break;
                }
                case 4: {
                    System.out.print("Enter radius: ");
                    double r = sc.nextDouble();
                    System.out.print("Enter height: ");
                    double h = sc.nextDouble();
                    System.out.printf("Cone volume = %.2f%n", coneVolume(r, h));
                    break;
                }
                case 0:
                    System.out.println("Thank you, program finished.");
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
```

**Output:**

![CylinderCone output](images/assign1a_cylinder_cone.png)

Check: circle area r = 7 → π × 49 = 153.94; cylinder volume = 153.94 × 10 = 1539.38; cone volume r = 3, h = 9 → π × 9 × 9 ÷ 3 = 84.82. ✔

#### 1b. Even attendance number – `CubePyramidAttendanceNo`

Function calls: `cubeSurfaceArea` calls `squareArea`; `squarePyramidVolume` calls `squareArea` and returns `double`. The division uses `3.0` (not `3`), so the result is not truncated.

**Source code:** `src/assignment/CubePyramidAttendanceNo.java`

```java
import java.util.Scanner;

// Assignment 1 (even attendance numbers)
public class CubePyramidAttendanceNo {
    static int squareArea(int s) {
        return s * s;
    }

    static int cubeVolume(int s) {
        return s * s * s;
    }

    static int cubeSurfaceArea(int s) {
        return 6 * squareArea(s);
    }

    // 3.0 (not 3) so the division is NOT truncated
    static double squarePyramidVolume(int s, int h) {
        return squareArea(s) * h / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== SOLID GEOMETRY MENU =====");
            System.out.println("1. Square area");
            System.out.println("2. Cube volume");
            System.out.println("3. Cube surface area");
            System.out.println("4. Square pyramid volume");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter side: ");
                    int s = sc.nextInt();
                    System.out.println("Square area = " + squareArea(s));
                    break;
                }
                case 2: {
                    System.out.print("Enter side: ");
                    int s = sc.nextInt();
                    System.out.println("Cube volume = " + cubeVolume(s));
                    break;
                }
                case 3: {
                    System.out.print("Enter side: ");
                    int s = sc.nextInt();
                    System.out.println("Cube surface area = " + cubeSurfaceArea(s));
                    break;
                }
                case 4: {
                    System.out.print("Enter base side: ");
                    int s = sc.nextInt();
                    System.out.print("Enter height: ");
                    int h = sc.nextInt();
                    System.out.printf("Square pyramid volume = %.2f%n", squarePyramidVolume(s, h));
                    break;
                }
                case 0:
                    System.out.println("Thank you, program finished.");
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
```

**Output:**

![CubePyramid output](images/assign1b_cube_pyramid.png)

Check: pyramid with s = 4, h = 5 → 16 × 5 ÷ 3 = 26.67 (with integer division `3` it would be wrongly truncated to 26). ✔

### Assignment 2: Waste Bank – `WasteBankAttendanceNo`

**Source code:** `src/assignment/WasteBankAttendanceNo.java`

```java
import java.util.Locale;
import java.util.Scanner;

// Assignment 2: Waste bank
public class WasteBankAttendanceNo {
    static final double PRICE_PER_KG = 3000;

    // a. read n deposits and return them as an array
    static double[] inputDeposits(Scanner sc, int n) {
        double[] deposits = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Deposit weight of customer " + (i + 1) + " (kg): ");
            deposits[i] = sc.nextDouble();
        }
        return deposits;
    }

    // b. display every deposit
    static void displayDeposits(double[] deposits) {
        for (int i = 0; i < deposits.length; i++) {
            System.out.printf("Customer %d : %.2f kg%n", (i + 1), deposits[i]);
        }
    }

    // c. total weight of all deposits
    static double totalDeposits(double[] deposits) {
        double total = 0;
        for (double weight : deposits) {
            total += weight;
        }
        return total;
    }

    // d. balance in rupiah
    static double calculateBalance(double weight, double pricePerKg) {
        return weight * pricePerKg;
    }

    // e. index of the customer with the largest deposit
    static int topDepositor(double[] deposits) {
        int topIndex = 0;
        for (int i = 1; i < deposits.length; i++) {
            if (deposits[i] > deposits[topIndex]) {
                topIndex = i;
            }
        }
        return topIndex;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // decimals are typed with a dot (12.5)

        System.out.print("Enter the number of customers (N): ");
        int n = sc.nextInt();

        double[] deposits = inputDeposits(sc, n);

        System.out.println("\n===== DEPOSIT DATA =====");
        displayDeposits(deposits);

        System.out.println("\n===== BALANCE OF EACH CUSTOMER (Rp3,000 per kg) =====");
        for (int i = 0; i < deposits.length; i++) {
            double balance = calculateBalance(deposits[i], PRICE_PER_KG);
            System.out.printf(Locale.US, "Customer %d : Rp%,.0f%n", (i + 1), balance);
        }

        System.out.printf("%nTotal deposits : %.2f kg%n", totalDeposits(deposits));

        int top = topDepositor(deposits);
        System.out.printf("Top depositor  : Customer %d (%.2f kg)%n", (top + 1), deposits[top]);

        sc.close();
    }
}
```

**Output (N = 4; deposits 12.5, 8, 20.25, 15 kg):**

![WasteBank output](images/assign2_waste_bank.png)

Check: total = 12.5 + 8 + 20.25 + 15 = 55.75 kg; balance of customer 3 = 20.25 × 3,000 = Rp60,750; the top depositor is customer 3 (index 2). ✔

> The program uses `sc.useLocale(Locale.US)`, so decimal numbers are typed with a **dot** (`12.5`), even when the computer language is set to Indonesian (which would normally need a comma).

### Assignment 3: Laundry Summary

#### 3a. `LaundrySummaryAttendanceNo` (4 services × 6 days)

Data structures: `int[][] data` (2D array of weights), `String[] services`, `int[] prices`, `String[] days`.

**Source code:** `src/assignment/LaundrySummaryAttendanceNo.java`

```java
import java.util.Locale;
import java.util.Scanner;

// Assignment 3a: laundry summary (4 services x 6 days)
public class LaundrySummaryAttendanceNo {

    // Input the laundry weight of every service for every day
    static void inputData(Scanner sc, int[][] data, String[] services, String[] days) {
        for (int i = 0; i < services.length; i++) {
            for (int j = 0; j < days.length; j++) {
                System.out.print(services[i] + " - " + days[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    // Display everything in table form
    static void displayTable(int[][] data, String[] services, int[] prices, String[] days) {
        System.out.printf("%-12s %-10s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%5s", day);
        }
        System.out.println();

        for (int i = 0; i < services.length; i++) {
            System.out.printf(Locale.US, "%-12s Rp%,-8d", services[i], prices[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%5d", data[i][j]);
            }
            System.out.println();
        }
    }

    // Total weight of one service over all days
    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    // Service with the highest total weight
    static void displayTopService(int[][] data, String[] services) {
        int topIndex = 0;
        for (int i = 1; i < services.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, topIndex)) {
                topIndex = i;
            }
        }
        System.out.println("Service with the highest total weight: " + services[topIndex]
                + " (" + totalPerService(data, topIndex) + " kg)");
    }

    // Total weight of all services on one day
    static int totalPerDay(int[][] data, int dayIndex) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i][dayIndex];
        }
        return total;
    }

    // Index of the busiest day
    static int busiestDay(int[][] data) {
        int busiest = 0;
        for (int j = 1; j < data[0].length; j++) {
            if (totalPerDay(data, j) > totalPerDay(data, busiest)) {
                busiest = j;
            }
        }
        return busiest;
    }

    // Income of each service and the total income
    static void displayIncome(int[][] data, String[] services, int[] prices) {
        int totalIncome = 0;
        for (int i = 0; i < services.length; i++) {
            int income = totalPerService(data, i) * prices[i];
            totalIncome += income;
            System.out.printf(Locale.US, "%-12s : Rp%,d%n", services[i], income);
        }
        System.out.printf(Locale.US, "%-12s : Rp%,d%n", "TOTAL", totalIncome);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
        int[] prices = {6000, 8000, 5000, 12000};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        int[][] data = new int[services.length][days.length];

        System.out.println("===== INPUT LAUNDRY WEIGHT =====");
        inputData(sc, data, services, days);

        System.out.println("\n===== LAUNDRY SUMMARY (kg) =====");
        displayTable(data, services, prices, days);

        System.out.println();
        for (int i = 0; i < services.length; i++) {
            System.out.println("Total " + services[i] + ": " + totalPerService(data, i) + " kg");
        }

        System.out.println();
        displayTopService(data, services);

        int busiest = busiestDay(data);
        System.out.println("Busiest day: " + days[busiest] + " (" + totalPerDay(data, busiest) + " kg)");

        System.out.println("\n===== INCOME =====");
        displayIncome(data, services, prices);

        sc.close();
    }
}
```

**Output – input of the data:**

![LaundrySummary – input](images/assign3a_input.png)

**Output – results:**

![LaundrySummary – result](images/assign3a_result.png)

Check: Wash & Iron = 20 + 18 + 22 + 15 + 30 + 35 = 140 kg (highest); Saturday = 25 + 35 + 12 + 10 = 82 kg (busiest); total income = 600,000 + 1,120,000 + 240,000 + 408,000 = Rp2,368,000. ✔

#### 3b. `LaundrySummaryDynamicAttendanceNo` (number of services and days from input)

The array sizes are created *after* the user types the number of services and days: `new int[numServices][numDays]`. All loops use `.length` instead of fixed numbers (6 or 4), so the calculation still works for any size. The days are named automatically `Day 1`, `Day 2`, ....

**Source code:** `src/assignment/LaundrySummaryDynamicAttendanceNo.java`

```java
import java.util.Locale;
import java.util.Scanner;

// Assignment 3b: number of services and days are read from the user
public class LaundrySummaryDynamicAttendanceNo {

    static void inputData(Scanner sc, int[][] data, String[] services, String[] days) {
        for (int i = 0; i < services.length; i++) {
            for (int j = 0; j < days.length; j++) {
                System.out.print(services[i] + " - " + days[j] + " (kg): ");
                data[i][j] = Integer.parseInt(sc.nextLine().trim());
            }
        }
    }

    static void displayTable(int[][] data, String[] services, int[] prices, String[] days) {
        System.out.printf("%-14s %-10s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%7s", day);
        }
        System.out.println();

        for (int i = 0; i < services.length; i++) {
            System.out.printf(Locale.US, "%-14s Rp%,-8d", services[i], prices[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%7d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerService(int[][] data, int serviceIndex) {
        int total = 0;
        for (int j = 0; j < data[serviceIndex].length; j++) {
            total += data[serviceIndex][j];
        }
        return total;
    }

    static void displayTopService(int[][] data, String[] services) {
        int topIndex = 0;
        for (int i = 1; i < services.length; i++) {
            if (totalPerService(data, i) > totalPerService(data, topIndex)) {
                topIndex = i;
            }
        }
        System.out.println("Service with the highest total weight: " + services[topIndex]
                + " (" + totalPerService(data, topIndex) + " kg)");
    }

    static int totalPerDay(int[][] data, int dayIndex) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i][dayIndex];
        }
        return total;
    }

    static int busiestDay(int[][] data) {
        int busiest = 0;
        for (int j = 1; j < data[0].length; j++) {
            if (totalPerDay(data, j) > totalPerDay(data, busiest)) {
                busiest = j;
            }
        }
        return busiest;
    }

    static void displayIncome(int[][] data, String[] services, int[] prices) {
        int totalIncome = 0;
        for (int i = 0; i < services.length; i++) {
            int income = totalPerService(data, i) * prices[i];
            totalIncome += income;
            System.out.printf(Locale.US, "%-14s : Rp%,d%n", services[i], income);
        }
        System.out.printf(Locale.US, "%-14s : Rp%,d%n", "TOTAL", totalIncome);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of services: ");
        int numServices = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Number of days: ");
        int numDays = Integer.parseInt(sc.nextLine().trim());

        String[] services = new String[numServices];
        int[] prices = new int[numServices];
        for (int i = 0; i < numServices; i++) {
            System.out.print("Name of service " + (i + 1) + ": ");
            services[i] = sc.nextLine().trim();
            System.out.print("Price per kg of " + services[i] + ": ");
            prices[i] = Integer.parseInt(sc.nextLine().trim());
        }

        String[] days = new String[numDays];
        for (int j = 0; j < numDays; j++) {
            days[j] = "Day " + (j + 1);
        }

        int[][] data = new int[numServices][numDays];

        System.out.println("\n===== INPUT LAUNDRY WEIGHT =====");
        inputData(sc, data, services, days);

        System.out.println("\n===== LAUNDRY SUMMARY (kg) =====");
        displayTable(data, services, prices, days);

        System.out.println();
        for (int i = 0; i < numServices; i++) {
            System.out.println("Total " + services[i] + ": " + totalPerService(data, i) + " kg");
        }

        System.out.println();
        displayTopService(data, services);

        int busiest = busiestDay(data);
        System.out.println("Busiest day: " + days[busiest] + " (" + totalPerDay(data, busiest) + " kg)");

        System.out.println("\n===== INCOME =====");
        displayIncome(data, services, prices);

        sc.close();
    }
}
```

**Output – input (3 services, 4 days):**

![LaundrySummaryDynamic – input](images/assign3b_input.png)

**Output – results:**

![LaundrySummaryDynamic – result](images/assign3b_result.png)

Check: Wash & Dry = 10 + 12 + 8 + 15 = 45 kg (highest); Day 2 = 12 + 7 + 3 = 22 kg (busiest); total income = 270,000 + 110,000 + 132,000 = Rp512,000. ✔

---

## 4. Project Structure and How to Run

```text
Jobsheet12_Report/
├── README.md              <- this report
├── images/                <- screenshots of the outputs
└── src/
    ├── exp1_menu/
    ├── exp2_parameters/
    ├── exp3_return/
    ├── exp4_varargs/
    ├── exp5_functions/
    │   ├── with_functions/
    │   └── without_functions/
    └── assignment/
```

Each `.java` file is a separate program with its own `main`. To run one of them (Java 11 or newer):

```bash
cd src/exp1_menu
java CafeAttendanceNo.java
```

Or open the file in your IDE (NetBeans / IntelliJ / VS Code), put it in the package `Jobsheet12` (add `package Jobsheet12;` as the first line), and press Run.

> Some experiments reuse the same class name (`CafeAttendanceNo`) in different folders, because the jobsheet keeps modifying the same file. They are in separate folders so they do not conflict.
