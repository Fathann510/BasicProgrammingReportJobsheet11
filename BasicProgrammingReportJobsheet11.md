# Jobsheet 11 – 2-Dimensional Arrays

**Course:** Programming Fundamentals 2026 · **Topic:** 2-Dimensional Arrays

**Student Identity:**
* **Name:** Fathan Nur Hidayat
* **NIM:** 264107020084
* **Class / Student Attendance:** TI-1I / 12

---

## 1: OBJECTIVE

After completing this jobsheet, students are able to:
• Declare, instantiate, and initialize 2-dimensional arrays in Java.
• Access and fill elements of a 2-dimensional array using row and column indices.
• Process 2-dimensional arrays with nested loops, using both for and foreach.
• Create 2-dimensional arrays whose rows have different lengths (*jagged arrays*).
• Compute row averages and column averages in a real case study.

**Info:** A 2-dimensional array is an array whose elements are themselves arrays. So audience[i] is one row array, and audience[i][j] is the element at column j of row i. Indices always start at 0.

---
## 2. Lab Exercises
### 2.1 Experiment 1: Declaration, Initialization, and Displaying a 2-Dimensional Array

### 2.1.1 Program Code Java
Steps 1–4 of the jobsheet, followed by the extra code from Questions 4, 6–10 and the Discussion.

```java
public class Cinema01 {
    public static void main(String[] args) {
        // Step 2: 4 rows x 2 columns
        String[][] audience = new String[4][2];

        // Step 3: fill every element
        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";

        // Step 4: display all elements
        System.out.printf("%s \t %s\n", audience[0][0], audience[0][1]);
        System.out.printf("%s \t %s\n", audience[1][0], audience[1][1]);
        System.out.printf("%s \t %s\n", audience[2][0], audience[2][1]);
        System.out.printf("%s \t %s\n", audience[3][0], audience[3][1]);

        // Question 4: length of the array and of each row
        System.out.println("\n--- Q4: lengths ---");
        System.out.println(audience.length);
        System.out.println(audience[0].length);
        System.out.println(audience[1].length);
        System.out.println(audience[2].length);
        System.out.println(audience[3].length);

        // Question 6: for loop
        System.out.println("\n--- Q6: row lengths with for ---");
        System.out.println(audience.length);
        for (int i = 0; i < audience.length; i++) {
            System.out.println("Length of row " + (i + 1) + ": " + audience[i].length);
        }

        // Question 7: foreach loop
        System.out.println("\n--- Q7: row lengths with foreach ---");
        System.out.println(audience.length);
        for (String[] rowAudience : audience) {
            System.out.println("Row length: " + rowAudience.length);
        }

        // Question 8: row 3 with for
        System.out.println("\n--- Q8: row 3 with for ---");
        System.out.println("Audience in row 3: ");
        for (int i = 0; i < audience[2].length; i++) {
            System.out.println(audience[2][i]);
        }

        // Question 9: row 3 with foreach
        System.out.println("\n--- Q9: row 3 with foreach ---");
        System.out.println("Audience in row 3: ");
        for (String name : audience[2]) {
            System.out.println(name);
        }

        // Question 10: every row with String.join()
        System.out.println("\n--- Q10: String.join() ---");
        for (int i = 0; i < audience.length; i++) {
            System.out.println("Audience in row " + (i + 1) + ": " + String.join(", ", audience[i]));
        }

        // Discussion: null row vs null element
        System.out.println("\n--- Discussion: null element ---");
        audience[1][0] = null;                       // an element is null: still fine
        System.out.println("audience[1].length = " + audience[1].length);
        audience[1] = null;                          // the whole row is null
        try {
            System.out.println(audience[1].length);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: " + e.getMessage());
        }
    }
}
```
#### 2.1.2 Execution Result / Screenshot Output
The following is an example of the *output* display after the program is run.:
![Experiment1Output](/Experiment1Output.png)

#### 2.1.3 Answers to Questions / Reflection Questions
* **Question 1:** Must the elements of an array be filled in order, starting from index 0? Explain!
  * **Answer:** No, each element is reached independently through its own indices, so audience[3][1] can be filled before audience[0][0]. Elements that have not been filled simply keep their default value.
* **Question 2:** Temporarily comment out the line audience[3][1] = "Hana";, then compile and run again. What is printed for row 4 now? Explain using the default values of arrays.
  * **Answer:** Row 4 prints Gisel 	 null. A String[][] is an array of references, and the default value of every reference-type element (like String) is null. Since audience[3][1] was never assigned, it still holds null.
* **Question 3:** Restore the line you commented out in Question 2. Why is it important to fill every element before the array is displayed?
  * **Answer:** Because an element that was never filled contains the default value (null), which produces meaningless output (null) or even a NullPointerException if we call a method on it (e.g. audience[3][1].length()). Filling every element first guarantees the program shows/uses valid data.
* **Question 4:** Add the following code after Step 4. Explain the purpose of audience.length and audience[0].length!
```java
System.out.println(audience.length);
System.out.println(audience[0].length);
System.out.println(audience[1].length);
System.out.println(audience[2].length);
System.out.println(audience[3].length);
```
  * **Answer:** audience.length = number of rows (4). audience[0].length = number of columns in row 0 (2). The first one measures the outer array; the second measures one inner array (row).
   Output: `4`, `2`, `2`, `2`, `2`.
* **Question 5:** Do audience[0].length, audience[1].length, audience[2].length, and audience[3].length have the same value? Why?
  * **Answer:** Yes, all are **2**, because the array was created with `new String[4][2]`, so every row was created with 2 columns. (In a jagged array they can differ.)
* **Question 6:** Modify the code in Question 4 to display the length of every row using a for loop. Compile, run, and observe the result.
```java
System.out.println(audience.length);

for (int i = 0; i < audience.length; i++) {
System.out.println("Length of row " + (i + 1) + ": " +
audience[i].length);
}
```
  * **Answer:** Output:
   ```
   4
   Length of row 1: 2
   Length of row 2: 2
   Length of row 3: 2
   Length of row 4: 2
   ```
* **Question 7:** Modify the code in Question 5 to display the length of every row using a foreach loop. Compile, run, and observe the result.
```java
System.out.println(audience.length);

for (String[] rowAudience : audience) {
System.out.println("Row length: " + rowAudience.length);
}
```
  * **Answer:** Output: `4` followed by `Row length: 2` four times. In the foreach loop, `rowAudience` is one whole row (`String[]`) taken from `audience` each time.
* **Question 8:** Add code to display the names in row 3 (index 2) using a for loop. Compile, run, and observe the result.
```java
System.out.println("Audience in row 3: ");

for (int i = 0; i < audience[2].length; i++) {
System.out.println(audience[2][i]);
}
```
  * **Answer:** Output: `Audience in row 3:` then `Eka` and `Farhan`.
* **Question 9:** Modify the code in Question 8 to use a foreach loop. Compile, run, and observe the result.
```java
System.out.println("Audience in row 3: ");

for (String name : audience[2]) {
System.out.println(name);
}
```
  * **Answer:** Same output as Question 8. `name` takes each element of `audience[2]` in turn.
* **Question 10:** Modify the code in Question 9 to display the audience of every row. Use String.join(), compile, run, and observe the result.
```java
for (int i = 0; i < audience.length; i++) {
    System.out.println("Audience in row " + (i + 1) + ": " + String.join(", ", audience[i]));
}
```
  * **Answer:** Output:
    ```
    Audience in row 1: Amin, Bena
    Audience in row 2: Candra, Dela
    Audience in row 3: Eka, Farhan
    Audience in row 4: Gisel, Hana
    ```
* **Question 11:** In your opinion, what are the advantages and disadvantages of a foreach loop compared to a for loop?
  * **Answer:** **foreach – advantages:** shorter, easier to read, no index to get wrong (no off-by-one or out-of-bounds errors). **Disadvantages:** no access to the index (we can't print "row number" or work with neighbours), and it can't be used to assign new values into the array elements (the loop variable is only a copy of the value). `for` is more flexible but more error-prone.
* **Question 12:** What is the maximum row index of the array audience? Where does this value come from?
  * **Answer:** **3.** The maximum row index = `audience.length - 1` = 4 − 1, because indexes start at 0 and the array was created with 4 rows.
* **Question 13:** What is the maximum column index of the array audience? Is it the same for every row?
  * **Answer:** **1.** The maximum column index = `audience[i].length - 1` = 2 − 1. In this array it is the same for every row because all rows have 2 columns. In a jagged array each row could have a different maximum index.
* **Question 14:** What does String.join() do? Explain the parameters it receives 
  * **Answer:** `String.join(delimiter, elements)` combines the elements into **one String**, putting the delimiter between them. The first parameter is the separator (here `", "`); the second is the array (or list) of Strings to join. `String.join(", ", audience[0])` → `"Amin, Bena"`. (A `null` element would be joined as the text `null`.)

**Discussion**
- `audience[1] = null;` is allowed (the whole row is removed), but then `audience[1].length` throws a **`NullPointerException`**: there is no array object to ask for its length. `audience[1][0] = null;` is fine: the row still exists (`audience[1].length` is still 2) and only one *element* has no value.
  A **null row** means the inner array does not exist at all; a **null element** means the array exists but that one slot is empty. Accessing something *inside* a null row crashes, whereas reading a null element just gives `null`.
- `audience.length` **cannot change** after the array is created: the size is fixed when memory is allocated. To "add a row" we must create a new, bigger array and copy the old rows into it (or use a resizable structure such as `ArrayList`). This is the main limitation of arrays: fixed size, and inserting/removing elements is not convenient.

---

## 2.2 Experiment 2: Scanner and Loops for Input and Output of a 2-Dimensional Array

### 2.2.1 Program Code Java
```java
import java.util.InputMismatchException;
import java.util.Scanner;

public class CinemaWithScanner01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col, menu;
        String name, choice;
        String[][] audience = new String[4][2];

        do {
            // Q2: menu
            System.out.println("\n===== CINEMA MENU =====");
            System.out.println("1. Enter audience data");
            System.out.println("2. Show the audience list");
            System.out.println("3. Exit");
            System.out.print("Choose menu: ");
            try {
                menu = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                menu = 0;                                   // invalid menu input
            }

            if (menu == 1) {
                while (true) {
                    System.out.print("Enter name: ");
                    name = sc.nextLine();

                    boolean seatSaved = false;
                    while (!seatSaved) {                    // ask again until the seat is valid and free
                        try {
                            System.out.print("Enter row: ");
                            row = sc.nextInt();
                            System.out.print("Enter column: ");
                            col = sc.nextInt();
                            sc.nextLine();                  // consume the leftover newline

                            if (row < 1 || row > audience.length) {                 // Q3: row range
                                System.out.println("Row " + row + " does not exist (valid: 1-" + audience.length + ").");
                            } else if (col < 1 || col > audience[row - 1].length) { // Q3: column range
                                System.out.println("Column " + col + " does not exist (valid: 1-" + audience[row - 1].length + ").");
                            } else if (audience[row - 1][col - 1] != null) {        // Q4: seat taken
                                System.out.println("Seat (" + row + "," + col + ") is already taken by "
                                        + audience[row - 1][col - 1] + ". Please choose another seat.");
                            } else {
                                audience[row - 1][col - 1] = name;
                                seatSaved = true;
                            }
                        } catch (InputMismatchException e) {  // Discussion: letters instead of numbers
                            System.out.println("Please enter numbers only.");
                            sc.nextLine();                    // discard the invalid input
                        }
                    }

                    System.out.print("Add another audience member? (y/n): ");
                    choice = sc.nextLine();
                    if (choice.equalsIgnoreCase("n")) {
                        break;
                    }
                }
            } else if (menu == 2) {
                System.out.println("\n----- Audience list -----");
                for (int i = 0; i < audience.length; i++) {
                    for (int j = 0; j < audience[i].length; j++) {
                        // Q5: show *** for an empty seat
                        String seat = (audience[i][j] == null) ? "***" : audience[i][j];
                        System.out.printf("%-10s", seat);
                    }
                    System.out.println();
                }
            } else if (menu != 3) {
                System.out.println("Invalid menu, please choose 1, 2 or 3.");
            }
        } while (menu != 3);

        System.out.println("Thank you!");
        sc.close();
    }
}
```

### Sample run (menu 1 and menu 2)
Seats (1,2), (2,1), (3,1), (3,2) as in the jobsheet checkpoint, then menu 2:
```
----- Audience list -----
***       Agus      
Indah     ***       
Sonya     Fuady     
***       ***       
```
Error handling seen during testing:
```
Row 7 does not exist (valid: 1-4).
Please enter numbers only.
Seat (1,2) is already taken by Agus. Please choose another seat.
Column 4 does not exist (valid: 1-2).
```

### Answers – Experiment 2

1. **No.** An audience member can be placed in any seat first, for example (3,2) before (1,1), because the row and column indices point directly to the position. The order of filling does not matter.
2. Menu 1 / 2 / 3 is implemented with a `do … while (menu != 3)` loop and `if / else if` for each option (see the code).
3. Before saving, the program checks `row < 1 || row > audience.length` and `col < 1 || col > audience[row - 1].length`. Invalid input (row 7, column 0) prints an error and asks again, so no `ArrayIndexOutOfBoundsException` occurs. The user types 1-based numbers, so the code uses `row - 1` and `col - 1`.
4. The program checks `audience[row - 1][col - 1] != null`. If true it prints a warning with the name of the person already sitting there and asks for the row and column again (the `while (!seatSaved)` loop repeats until a free, valid seat is chosen).
5. In menu 2, a ternary operator `(audience[i][j] == null) ? "***" : audience[i][j]` prints `***` for empty seats instead of `null`.

**Discussion**
- Typing letters at the row prompt makes `nextInt()` throw `InputMismatchException`, and the program crashes. The program should **catch** the error (`try … catch (InputMismatchException e)`), show a friendly message, and **discard the invalid token** with `sc.nextLine()`, otherwise the same bad text stays in the buffer and the loop repeats forever. Another option is to check `sc.hasNextInt()` before reading. This is done in the program above.
- If rows and columns are decided at run time, **only the instantiation line changes**: `new String[4][2]` becomes `new String[numRows][numCols]` (after reading both values with Scanner). Loops and range checks must use `.length`, not fixed numbers. A 2D array cannot change its size after creation because its memory is allocated with a fixed size when it is created with `new`; to resize, a new array must be created and the data copied.

---

## Experiment 3: 2-Dimensional Array with Rows of Different Lengths

### Program – `Numbers01.java`
Steps 1–3 plus the code for Questions 2, 3, 5, 7 and the Discussion.

```java
import java.util.Arrays;

public class Numbers01 {
    public static void main(String[] args) {
        // Step 2: jagged array
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        // Step 3: each row with Arrays.toString()
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }

        // Q2: toString on the whole 2D array
        System.out.println("\n--- Q2: Arrays.toString(myNumbers) ---");
        System.out.println(Arrays.toString(myNumbers));

        // Q3: deepToString
        System.out.println("\n--- Q3: Arrays.deepToString(myNumbers) ---");
        System.out.println(Arrays.deepToString(myNumbers));

        // Q5: length of each row
        System.out.println("\n--- Q5: row lengths ---");
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println("Length of row " + (i + 1) + ": " + myNumbers[i].length);
        }

        // Q7: replace row 0 with a new, longer array
        System.out.println("\n--- Q7: myNumbers[0] = new int[7] ---");
        myNumbers[0] = new int[7];
        System.out.println("myNumbers.length    = " + myNumbers.length);
        System.out.println("myNumbers[0].length = " + myNumbers[0].length);

        // Discussion: copying
        System.out.println("\n--- Discussion: copying ---");
        int[][] copy = myNumbers;             // copies only the reference
        copy[0][0] = 99;
        System.out.println("alias:  myNumbers[0][0] = " + myNumbers[0][0]);
        myNumbers[0][0] = 0;

        int[][] shallow = myNumbers.clone();  // new outer array, SAME row arrays
        shallow[0][0] = 99;
        System.out.println("clone:  myNumbers[0][0] = " + myNumbers[0][0]);
        myNumbers[0][0] = 0;

        int[][] deep = new int[myNumbers.length][];   // correct copy: copy every row
        for (int i = 0; i < myNumbers.length; i++) {
            deep[i] = Arrays.copyOf(myNumbers[i], myNumbers[i].length);
        }
        deep[0][0] = 99;
        System.out.println("deep:   myNumbers[0][0] = " + myNumbers[0][0] + ", deep[0][0] = " + deep[0][0]);
    }
}
```

### Output
```
[0, 0, 0, 0, 0]
[0, 0, 0]
[0]

--- Q2: Arrays.toString(myNumbers) ---
[[I@75329a49, [I@161479c6, [I@4313f5bc]

--- Q3: Arrays.deepToString(myNumbers) ---
[[0, 0, 0, 0, 0], [0, 0, 0], [0]]

--- Q5: row lengths ---
Length of row 1: 5
Length of row 2: 3
Length of row 3: 1

--- Q7: myNumbers[0] = new int[7] ---
myNumbers.length    = 3
myNumbers[0].length = 7

--- Discussion: copying ---
alias:  myNumbers[0][0] = 99
clone:  myNumbers[0][0] = 99
deep:   myNumbers[0][0] = 0, deep[0][0] = 99
```
(The `@75329a49`-style numbers differ on every run.)

### Answers – Experiment 3

1. `Arrays.toString(array)` returns a text representation of a **one-dimensional** array in the form `[a, b, c]`, so it can be printed without a manual loop.
2. It prints something like `[[I@75329a49, [I@161479c6, [I@4313f5bc]`. `myNumbers` is an array whose elements are themselves arrays (`int[]`), and `toString()` only converts each element using its default `toString()`, which prints the type and the hash code (`[I` = int array, `@…` = memory-based hash), not the contents.
3. `deepToString` prints `[[0, 0, 0, 0, 0], [0, 0, 0], [0]]`: all contents on one line, inside nested brackets. It is needed because it goes **recursively** into the inner arrays, while `toString` only goes one level deep. Code 16 prints the same numbers but one row per line.
4. **0**.
5. Output: `Length of row 1: 5`, `Length of row 2: 3`, `Length of row 3: 1`.
6. **No.** The length of an array is fixed when it is instantiated. To get a different length we have to create a new array (and copy the data if needed).
7. `myNumbers.length` stays **3**, and `myNumbers[0].length` becomes **7**. The outer array still has 3 slots; we did not resize anything, we replaced the **reference** in slot 0 with a brand-new `int[7]`. The old 5-element row is discarded.

**Discussion**
- `int[][] copy = myNumbers;` copies only the **reference**, not the data. Both variables point to the **same** array object in memory, so `copy[0][0] = 99` also changes `myNumbers[0][0]`. Copying values one by one with a loop creates a separate array, so changing the copy does not affect the original.
- `clone()` is **not enough** for a 2D array: it is a *shallow* copy: it makes a new outer array, but the rows inside are still shared (the test above printed `99` for `clone`). A correct (deep) copy creates a new array for every row:
  ```java
  int[][] deep = new int[myNumbers.length][];
  for (int i = 0; i < myNumbers.length; i++) {
      deep[i] = Arrays.copyOf(myNumbers[i], myNumbers[i].length);
  }
  ```
  Now `deep[0][0] = 99` leaves `myNumbers[0][0]` unchanged.

---

## Experiment 4: SIAKAD Case Study

### Program – `SIAKAD01.java` (Steps 1–5: 4 students × 3 courses)

```java
import java.util.Scanner;

public class SIAKAD01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] scores = new int[4][3];   // 4 students, 3 courses

        // Steps 3-4: input + average per student
        for (int i = 0; i < scores.length; i++) {
            System.out.println("Enter scores for student no. " + (i + 1));
            double totalPerStudent = 0;

            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Score for course " + (j + 1) + ": ");
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }

            System.out.println("Average score: " + totalPerStudent / scores[i].length);
        }

        // Step 5: average per course
        System.out.println("\n========================================");
        System.out.println("Average score of each course:");

        for (int j = 0; j < scores[0].length; j++) {
            double totalPerCourse = 0;

            for (int i = 0; i < scores.length; i++) {
                totalPerCourse += scores[i][j];
            }

            System.out.println("Course " + (j + 1) + ": " + totalPerCourse / scores.length);
        }
        sc.close();
    }
}
```

### Sample run
Scores: student 1 = 80, 90, 70; student 2 = 60, 70, 80; student 3 = 100, 90, 95; student 4 = 50, 60, 70.
```
Average score: 80.0      (student 1)
Average score: 70.0      (student 2)
Average score: 95.0      (student 3)
Average score: 60.0      (student 4)

========================================
Average score of each course:
Course 1: 72.5
Course 2: 77.5
Course 3: 78.75
```
Hand check for course 1: (80 + 60 + 100 + 50) / 4 = 290 / 4 = **72.5** ✔

### Question 1 – number of students and courses decided at run time: `SIAKADDynamic01.java`

```java
import java.util.Scanner;

public class SIAKADDynamic01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of students: ");
        int numStudents = sc.nextInt();
        System.out.print("Number of courses : ");
        int numCourses = sc.nextInt();

        int[][] scores = new int[numStudents][numCourses];   // size decided at run time

        for (int i = 0; i < scores.length; i++) {
            System.out.println("Enter scores for student no. " + (i + 1));
            double totalPerStudent = 0;

            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Score for course " + (j + 1) + ": ");
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }

            System.out.println("Average score: " + totalPerStudent / scores[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Average score of each course:");

        for (int j = 0; j < scores[0].length; j++) {
            double totalPerCourse = 0;

            for (int i = 0; i < scores.length; i++) {
                totalPerCourse += scores[i][j];
            }

            System.out.println("Course " + (j + 1) + ": " + totalPerCourse / scores.length);
        }
        sc.close();
    }
}
```
Only the instantiation changed (`new int[numStudents][numCourses]`); every loop already uses `.length`, so no other part needs to change.

Sample run (2 students × 2 courses, scores 80 60 / 90 70): averages 70.0 and 80.0; course averages 85.0 and 65.0.

### Discussion – Experiment 4

- **`totalPerStudent` declared outside the loop:** it would never be reset to 0 for the next student, so the total keeps accumulating from previous students. Example: student 1 has 80, 90, 70 (total 240, average 80 ✔). Student 2 has 60, 70, 80 (really 210, average 70), but the total starts from 240, becomes 450, and the program prints 450 / 3 = **150**, which is wrong (higher than the maximum possible score). Declaring it inside the outer loop resets it to 0 for each student.
- **Default value 0:** a score that has not been entered is stored as 0, and it is counted in the total and in the divisor, so it **pulls the average down**. The program cannot tell "not entered" from "a real score of 0". Better options: use an `Integer[][]` (so "not entered" is `null`) or a separate boolean array / the value `-1` as a marker, and skip those entries when summing and counting.

---

## Independent Assignment: Survey (10 respondents × 6 questions)

### Program – `Survey01.java`
The survey results are stored in a 2D array (rows = respondents, columns = questions). Answers are validated to be 1–5, and the sizes are stored in constants `NUM_RESPONDENTS` and `NUM_QUESTIONS`.

```java
import java.util.Scanner;

public class Survey01 {
    public static void main(String[] args) {
        final int NUM_RESPONDENTS = 10;
        final int NUM_QUESTIONS = 6;

        Scanner sc = new Scanner(System.in);
        int[][] survey = new int[NUM_RESPONDENTS][NUM_QUESTIONS];

        // Input: 10 x 6 answers, each must be 1-5
        for (int i = 0; i < NUM_RESPONDENTS; i++) {
            System.out.println("Respondent " + (i + 1));
            for (int j = 0; j < NUM_QUESTIONS; j++) {
                int answer;
                do {
                    System.out.print("  Answer for question " + (j + 1) + " (1-5): ");
                    answer = sc.nextInt();
                    if (answer < 1 || answer > 5) {
                        System.out.println("  Invalid answer, must be between 1 and 5.");
                    }
                } while (answer < 1 || answer > 5);
                survey[i][j] = answer;
            }
        }

        // Average per respondent (row average)
        System.out.println("\n===== Average score per respondent =====");
        double grandTotal = 0;
        for (int i = 0; i < NUM_RESPONDENTS; i++) {
            double totalPerRespondent = 0;
            for (int j = 0; j < NUM_QUESTIONS; j++) {
                totalPerRespondent += survey[i][j];
            }
            grandTotal += totalPerRespondent;
            System.out.printf("Respondent %2d: %.2f%n", i + 1, totalPerRespondent / NUM_QUESTIONS);
        }

        // Average per question (column average)
        System.out.println("\n===== Average score per question =====");
        for (int j = 0; j < NUM_QUESTIONS; j++) {
            double totalPerQuestion = 0;
            for (int i = 0; i < NUM_RESPONDENTS; i++) {
                totalPerQuestion += survey[i][j];
            }
            System.out.printf("Question %d: %.2f%n", j + 1, totalPerQuestion / NUM_RESPONDENTS);
        }

        // Overall average
        System.out.println("\n===== Overall average score =====");
        System.out.printf("%.2f%n", grandTotal / (NUM_RESPONDENTS * NUM_QUESTIONS));
        sc.close();
    }
}
```

### Sample output
Every respondent answered `5 4 3 2 1` for questions 1–5, and the sixth answer varied from 1 to 5 across respondents:
```
===== Average score per respondent =====
Respondent  1: 2.83
Respondent  2: 3.00
Respondent  3: 3.17
Respondent  4: 3.33
Respondent  5: 2.67
Respondent  6: 2.83
Respondent  7: 3.00
Respondent  8: 3.17
Respondent  9: 3.33
Respondent 10: 2.67

===== Average score per question =====
Question 1: 5.00
Question 2: 4.00
Question 3: 3.00
Question 4: 2.00
Question 5: 1.00
Question 6: 3.00

===== Overall average score =====
3.00
```
The program accepts 10 × 6 answers and displays 10 respondent averages, 6 question averages and one overall average, as required by the checkpoint.

---

## D. Reflection

1. **Two real-world situations modeled with a 2D array**
   - *Cinema / classroom seating chart:* rows = seat rows, columns = seats in each row; each cell holds the name of the person sitting there (or `null` if empty).
   - *Student score table (SIAKAD):* rows = students, columns = courses; each cell is the score of one student in one course. Row averages give each student's average, column averages give each course's average.
   (Other examples: a game board such as tic-tac-toe, pixels of an image, a monthly sales table of products × months.)

2. **Square (rectangular) vs. jagged array**
   - A *square/rectangular* 2D array has the **same number of columns in every row** (e.g. `new int[4][3]`). Use case: SIAKAD scores (every student has the same 3 courses), or a seating chart.
   - A *jagged array* has rows of **different lengths** (e.g. `new int[3][]` with rows of 5, 3 and 1). Use case: the number of exam attempts per student when each student attempted a different number of times, or Pascal's triangle, where each row is longer than the previous one. It saves memory when rows do not need the same size.

3. **Index mistakes (personal reflection – adjust to your own experience)**
   The most common index mistake was in **Experiment 2**, where the user types seat numbers starting at 1 but the array starts at 0, so forgetting `row - 1` / `col - 1` gave wrong seats or an `ArrayIndexOutOfBoundsException`. Another common mistake is mixing up rows and columns in nested loops (Experiment 4, Step 5: the outer loop runs over columns, the inner over rows) or using `<=` instead of `<` with `length`.
   To prevent them: always use `.length` as the loop limit (never a fixed number); remember the valid indices are `0` to `length - 1`; validate user input before using it as an index; and give loop variables meaningful roles (`i` for rows, `j` for columns) and double-check which `length` belongs to which dimension (`array.length` = rows, `array[i].length` = columns).

---

## Conclusion

A 2-dimensional array is an array of arrays: `array[i]` is a row and `array[i][j]` is one element, with indexes starting at 0. Nested loops are the natural way to process it, and `.length` should always be used for the loop limits (`array.length` for rows, `array[i].length` for columns), which also makes jagged arrays possible. Default values are `0` for `int` and `null` for `String`, so unfilled elements must be handled. Arrays are fixed in size and are reference types, so copying needs care (`clone()` is shallow). In the SIAKAD and survey cases, row sums give the average per student/respondent and column sums give the average per course/question.