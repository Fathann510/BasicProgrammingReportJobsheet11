# JOBSHEET 11 - 2-Dimensional Arrays

**Student Identity:**
* **Name:** Fathan Nur Hidayat
* **NIM:** 26410702084
* **Class / Student Attendance:** TI-1I / 12

---

## 1: OBJECTIVE

The objectives of this practical work are:

1. Understand how to declare, instantiate, initialize, and access two-dimensional arrays in Java.
2. Fill and process array elements using row and column indices.
3. Use nested `for` loops and `foreach` loops to process two-dimensional arrays.
4. Create jagged arrays in which each row has a different length.
5. Calculate row averages and column averages using a real case study.

---

## 2: THEORETICAL BACKGROUND

### 2.1 What Is a Two-Dimensional Array?

A two-dimensional array is an array whose elements are other arrays. It is commonly used to store data in rows and columns, like a table. In Java, an element is accessed using two indexes: `array[row][column]`. Both indexes start from 0.

For example, `audience[1][0]` accesses the first column of the second row. The number of rows is obtained using `array.length`, while the number of columns in a particular row is obtained using `array[row].length`.

### 2.2 Declaring and Initializing a 2-Dimensional Array

| Syntax | Explanation |
|---|---|
| `int[][] numbers = new int[3][4];` | Creates an array with 3 rows and 4 columns. |
| `int[][] numbers = {{1, 2}, {3, 4}};` | Declares and initializes a 2 × 2 array directly. |
| `int[][] numbers = new int[3][];` | Creates an outer array with 3 row references. Each row must be created separately. |

### 2.3 Accessing and Processing Elements

A nested `for` loop is commonly used to process every element. The outer loop controls the rows, while the inner loop controls the columns.

```java
for (int i = 0; i < numbers.length; i++) {
    for (int j = 0; j < numbers[i].length; j++) {
        System.out.println(numbers[i][j]);
    }
}
```

A `foreach` loop can also be used when the index is not needed:

```java
for (int[] row : numbers) {
    for (int value : row) {
        System.out.println(value);
    }
}
```

### 2.4 Jagged Arrays

A jagged array is a two-dimensional array whose rows can have different lengths. For example, the first row may contain 5 elements, the second row 3 elements, and the third row only 1 element. Each row has its own `.length` value.

### 2.5 Row and Column Averages

To calculate a row average, add all values in one row and divide by the number of columns in that row. To calculate a column average, add values from the same column across all rows and divide by the number of rows.

---

## 3. LAB EXERCISES

### 3.1 Experiment 1: Declaration, Initialization, and Displaying a 2-Dimensional Array

This experiment stores the names of the audience in a mini cinema with 4 rows and 2 columns.

#### 3.1.1 Program Code Java

**File name:** `Cinema12.java`

```java
public class Cinema12 {
    public static void main(String[] args) {
        String[][] audience = new String[4][2];

        audience[0][0] = "Amin";
        audience[0][1] = "Bena";
        audience[1][0] = "Candra";
        audience[1][1] = "Dela";
        audience[2][0] = "Eka";
        audience[2][1] = "Farhan";
        audience[3][0] = "Gisel";
        audience[3][1] = "Hana";

        for (int i = 0; i < audience.length; i++) {
            System.out.printf("%s\t%s%n", audience[i][0], audience[i][1]);
        }
    }
}
```

#### 3.1.2 Execution Result / Screenshot Output

```text
Amin    Bena
Candra  Dela
Eka     Farhan
Gisel   Hana
```

#### 3.1.3 Answers to Questions / Reflection Questions

* **Question 1:** Must the elements of an array be filled in order, starting from index 0? Explain!
  * **Answer:** No. Array elements do not have to be filled in order. Each element can be accessed directly using its row and column indexes. For example, `audience[2][1]` can be filled before `audience[0][0]`. However, the indexes must still be within the valid range.

* **Question 2:** Temporarily comment out `audience[3][1] = "Hana";`, then compile and run again. What is printed for row 4 now? Explain using the default values of arrays.
  * **Answer:** The fourth row will display `Gisel` followed by `null`. This happens because the default value of an element in a `String` array is `null`. Since the value `"Hana"` is not assigned, `audience[3][1]` remains `null`.

* **Question 3:** Restore the line commented out in Question 2. Why is it important to fill every element before the array is displayed?
  * **Answer:** It is important to fill every element so that the displayed data is complete and correct. If an element is not assigned, Java displays its default value, which is `null` for a `String` array. This may make the output incomplete or confusing.

* **Question 4:** Add statements to display `audience.length` and the length of every row. Explain their purposes.
  * **Answer:** `audience.length` returns the number of rows, which is 4. Meanwhile, `audience[0].length`, `audience[1].length`, and the other row-length expressions return the number of columns in each specific row.

```java
System.out.println(audience.length);
System.out.println(audience[0].length);
System.out.println(audience[1].length);
System.out.println(audience[2].length);
System.out.println(audience[3].length);
```

Expected output:

```text
4
2
2
2
2
```

* **Question 5:** Do `audience[0].length`, `audience[1].length`, `audience[2].length`, and `audience[3].length` have the same value? Why?
  * **Answer:** Yes. They all have the value 2 because the array was created with 4 rows and 2 columns. Therefore, every row contains two elements.

* **Question 6:** Modify the code in Question 4 to display the length of every row using a `for` loop.
  * **Answer:**

```java
System.out.println(audience.length);

for (int i = 0; i < audience.length; i++) {
    System.out.println("Length of row " + (i + 1) + ": " + audience[i].length);
}
```

* **Question 7:** Modify the code in Question 5 to display the length of every row using a `foreach` loop.
  * **Answer:**

```java
System.out.println(audience.length);

for (String[] rowAudience : audience) {
    System.out.println("Row length: " + rowAudience.length);
}
```

* **Question 8:** Add code to display the names in row 3 (index 2) using a `for` loop.
  * **Answer:**

```java
System.out.println("Audience in row 3:");

for (int i = 0; i < audience[2].length; i++) {
    System.out.println(audience[2][i]);
}
```

Expected output:

```text
Audience in row 3:
Eka
Farhan
```

* **Question 9:** Modify the code in Question 8 to use a `foreach` loop.
  * **Answer:**

```java
System.out.println("Audience in row 3:");

for (String name : audience[2]) {
    System.out.println(name);
}
```

* **Question 10:** Modify the code in Question 9 to display the audience of every row. Use `String.join()`.
  * **Answer:**

```java
for (int i = 0; i < audience.length; i++) {
    System.out.println("Audience in row " + (i + 1) + ": "
            + String.join(", ", audience[i]));
}
```

Expected output:

```text
Audience in row 1: Amin, Bena
Audience in row 2: Candra, Dela
Audience in row 3: Eka, Farhan
Audience in row 4: Gisel, Hana
```

* **Question 11:** In your opinion, what are the advantages and disadvantages of a `foreach` loop compared to a `for` loop?
  * **Answer:** A `foreach` loop is shorter and easier to read when the program only needs to access every element. However, it does not provide the index directly, so it is less suitable when the program needs to know or change an element at a specific position. A regular `for` loop provides more control because it uses indexes.

* **Question 12:** What is the maximum row index of the array `audience`? Where does this value come from?
  * **Answer:** The maximum row index is 3. The array has 4 rows, and Java indexes start from 0, so the valid row indexes are 0, 1, 2, and 3. It comes from `audience.length - 1`.

* **Question 13:** What is the maximum column index of the array `audience`? Is it the same for every row?
  * **Answer:** The maximum column index is 1 because each row has 2 columns. Yes, it is the same for every row in this array. The maximum column index is `audience[i].length - 1`.

* **Question 14:** What does `String.join()` do? Explain the parameters it receives.
  * **Answer:** `String.join()` combines several strings into one string using a separator. In `String.join(", ", audience[i])`, the first parameter `", "` is the separator, while `audience[i]` is the array of strings that will be combined.

**Discussion Questions**

* **Question 1:** If `audience[1] = null;` is written and then `audience[1].length` is accessed, what happens? Compare it with `audience[1][0] = null;`.
  * **Answer:** If `audience[1] = null` is executed, the entire second row becomes `null`. Accessing `audience[1].length` then causes a `NullPointerException` because the row does not refer to an array anymore. In contrast, `audience[1][0] = null` only sets the first element of the second row to `null`; the row itself still exists and its length can still be accessed.

* **Question 2:** Can `audience.length` change after the array has been created? What if you want to add a row?
  * **Answer:** No. The size of an array is fixed after it is created. To add another row, a new array with a larger number of rows must be created and the existing data must be copied. Another option is to use a dynamic collection such as `ArrayList`.

---

### 3.2 Experiment 2: Scanner and Loops for Input and Output of a 2-Dimensional Array

This experiment uses `Scanner` to enter audience names and their seat positions.

#### 3.2.1 Program Code Java

**File name:** `CinemaWithScanner12.java`

The following version includes the menu, input validation, occupied-seat checking, and empty-seat display requested in the questions.

```java
import java.util.Scanner;

public class CinemaWithScanner12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] audience = new String[4][2];
        int choice;

        do {
            System.out.println("\n===== MINI CINEMA =====");
            System.out.println("1. Enter audience data");
            System.out.println("2. Show the audience list");
            System.out.println("3. Exit");
            System.out.print("Choose menu: ");

            while (!sc.hasNextInt()) {
                System.out.print("Please enter a number: ");
                sc.nextLine();
            }
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                boolean addMore = true;

                while (addMore) {
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    int row;
                    int col;

                    while (true) {
                        System.out.print("Enter row (1-4): ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Enter a valid row number: ");
                            sc.nextLine();
                        }
                        row = sc.nextInt();

                        System.out.print("Enter column (1-2): ");
                        while (!sc.hasNextInt()) {
                            System.out.print("Enter a valid column number: ");
                            sc.nextLine();
                        }
                        col = sc.nextInt();
                        sc.nextLine();

                        if (row < 1 || row > audience.length
                                || col < 1 || col > audience[row - 1].length) {
                            System.out.println("Invalid seat. Please try again.");
                        } else if (audience[row - 1][col - 1] != null) {
                            System.out.println("That seat is already taken. Choose another seat.");
                        } else {
                            break;
                        }
                    }

                    audience[row - 1][col - 1] = name;
                    System.out.println("Audience data saved.");

                    System.out.print("Add another audience member? (y/n): ");
                    addMore = sc.nextLine().equalsIgnoreCase("y");
                }
            } else if (choice == 2) {
                System.out.println("\n===== AUDIENCE LIST =====");
                for (int i = 0; i < audience.length; i++) {
                    System.out.print("Row " + (i + 1) + ": ");
                    for (int j = 0; j < audience[i].length; j++) {
                        if (audience[i][j] == null) {
                            System.out.print("***\t");
                        } else {
                            System.out.print(audience[i][j] + "\t");
                        }
                    }
                    System.out.println();
                }
            } else if (choice == 3) {
                System.out.println("Program closed.");
            } else {
                System.out.println("Invalid menu. Choose 1, 2, or 3.");
            }
        } while (choice != 3);

        sc.close();
    }
}
```

#### 3.2.2 Execution Result / Screenshot Output

Example input session based on the jobsheet:

```text
Enter name: Agus
Enter row: 1
Enter column: 2
Add another audience member? (y/n): y
Enter name: Indah
Enter row: 2
Enter column: 1
Add another audience member? (y/n): y
Enter name: Sonya
Enter row: 3
Enter column: 1
Add another audience member? (y/n): y
Enter name: Fuady
Enter row: 3
Enter column: 2
Add another audience member? (y/n): n
```

Example audience list after entering the data:

```text
===== AUDIENCE LIST =====
Row 1: ***     Agus
Row 2: Indah   ***
Row 3: Sonya   Fuady
Row 4: ***     ***
```

#### 3.2.3 Answers to Questions / Reflection Questions

* **Question 1:** Must the elements of an array be filled from `Scanner` in order, starting from index 0? Explain!
  * **Answer:** No. The user can enter data for any valid seat because each element can be accessed directly by its row and column indexes. For example, the user can fill row 3, column 2 before filling row 1, column 1.

* **Question 2:** Modify the program so that it shows a menu with options to enter audience data, show the audience list, and exit.
  * **Answer:** The menu is implemented in the program above using a `do-while` loop. Option 1 enters audience data, option 2 displays the audience list, and option 3 ends the program.

* **Question 3:** Modify the program to handle a row or column number that does not exist, for example row 7 or column 0.
  * **Answer:** The program checks whether `row` is between 1 and `audience.length`, and whether `col` is between 1 and `audience[row - 1].length`. If the input is outside these ranges, it displays an error message and asks the user to enter the seat again.

* **Question 4:** In menu 1, display a warning if the chosen seat is already taken, then ask for the row and column again.
  * **Answer:** The program checks `audience[row - 1][col - 1] != null`. If the condition is true, the seat is already occupied, so the program displays a warning and repeats the seat input.

* **Question 5:** In menu 2, if a seat is empty (`null`), display `***` instead of `null`.
  * **Answer:** The program checks whether each element is `null`. If it is, the program prints `***`. Otherwise, it prints the audience member's name.

**Discussion Questions**

* **Question 1:** If the user types letters at the row prompt, `nextInt()` throws an `InputMismatchException`. How should the program handle this input error?
  * **Answer:** The program should check the input using `hasNextInt()` before calling `nextInt()`. If the input is not an integer, it should display an error message and consume the invalid input using `nextLine()`. This prevents the program from terminating unexpectedly. The provided program applies this validation to the menu, row, and column inputs.

* **Question 2:** If the user decides the number of rows and columns at run time, which part of the code must change? Why can a 2-dimensional array not change its size after it is created?
  * **Answer:** The array declaration must use the values entered by the user, for example `new String[numRows][numColumns]`. The loop limits must then use `.length` and each row's `.length`. A Java array has a fixed size after instantiation, so its dimensions cannot be increased or decreased directly.

---

### 3.3 Experiment 3: 2-Dimensional Array with Rows of Different Lengths

This experiment creates a jagged array with 3 rows. The first row has 5 columns, the second row has 3 columns, and the third row has 1 column.

#### 3.3.1 Program Code Java

**File name:** `Numbers12.java`

```java
import java.util.Arrays;

public class Numbers12 {
    public static void main(String[] args) {
        int[][] myNumbers = new int[3][];

        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }

        System.out.println(Arrays.deepToString(myNumbers));
    }
}
```

#### 3.3.2 Execution Result / Screenshot Output

```text
[0, 0, 0, 0, 0]
[0, 0, 0]
[0]
[[0, 0, 0, 0, 0], [0, 0, 0], [0]]
```

#### 3.3.3 Answers to Questions / Reflection Questions

* **Question 1:** What does `Arrays.toString()` do?
  * **Answer:** `Arrays.toString()` converts the elements of a one-dimensional array into a readable string representation. For example, an array containing 1, 2, and 3 is displayed as `[1, 2, 3]`.

* **Question 2:** In Code 16, `Arrays.toString()` is called on `myNumbers[i]`. Change the call to `Arrays.toString(myNumbers)`, then compile and run the program. What is displayed? Explain.
  * **Answer:** It displays the array elements as references to the inner arrays, rather than showing the values inside each row. This happens because `myNumbers` is a two-dimensional array, which is an array containing other arrays. `Arrays.toString()` only converts the outer array elements to strings and does not recursively display the contents of each inner array.

* **Question 3:** Also run `System.out.println(Arrays.deepToString(myNumbers));`. Compare the result with Code 16. Why is `deepToString()` needed for a 2-dimensional array?
  * **Answer:** `Arrays.deepToString()` displays the contents of all rows in one nested format, such as `[[0, 0, 0, 0, 0], [0, 0, 0], [0]]`. It is useful for a two-dimensional array because it recursively displays the contents of the inner arrays. In comparison, Code 16 displays each row separately using `Arrays.toString(myNumbers[i])`.

* **Question 4:** What is the default value of an array element of type `int`?
  * **Answer:** The default value is `0`. Therefore, all elements in the newly created `int` rows contain zero before another value is assigned.

* **Question 5:** Add code to display the length of each row.
  * **Answer:**

```java
for (int i = 0; i < myNumbers.length; i++) {
    System.out.println("Length of row " + (i + 1) + ": " + myNumbers[i].length);
}
```

Expected output:

```text
Length of row 1: 5
Length of row 2: 3
Length of row 3: 1
```

* **Question 6:** The array `myNumbers` has a different length for each row. Can the length of an array be changed after it has been instantiated? Explain.
  * **Answer:** The length of an existing array cannot be changed after it has been instantiated. However, in a jagged array, an individual row reference can be assigned to a new array with a different length. This replaces that row array; it does not resize the original array object.

* **Question 7:** After instantiation, run `myNumbers[0] = new int[7];`, then print `myNumbers.length` and `myNumbers[0].length`. Which value changes? Why?
  * **Answer:** `myNumbers.length` remains 3 because the outer array still has 3 rows. `myNumbers[0].length` changes from 5 to 7 because the first row now refers to a newly created array containing 7 elements.

**Discussion Questions**

* **Question 1:** Run `int[][] copy = myNumbers; copy[0][0] = 99; System.out.println(myNumbers[0][0]);`. Why does the value in `myNumbers` change too? What is the difference from copying the values one by one with a loop?
  * **Answer:** The value changes because `copy` and `myNumbers` refer to the same outer array object. Therefore, changing an element through `copy` also changes the data accessed through `myNumbers`. Copying values one by one into newly created arrays makes separate row arrays, so changing one copy does not change the original values.

* **Question 2:** If you want to copy a 2-dimensional array correctly, what would the copying code look like? Is `clone()` enough? Test it with an array that contains arrays.
  * **Answer:** A deep copy can be made by creating a new outer array and a new array for each row, then copying every element. Calling `clone()` on the outer array alone is not enough because it only makes a shallow copy; the inner row arrays are still shared.

```java
int[][] copy = new int[myNumbers.length][];

for (int i = 0; i < myNumbers.length; i++) {
    copy[i] = new int[myNumbers[i].length];

    for (int j = 0; j < myNumbers[i].length; j++) {
        copy[i][j] = myNumbers[i][j];
    }
}
```

---

### 3.4 Experiment 4: SIAKAD Case Study

This experiment stores the scores of 4 students in 3 courses: Programming Fundamentals, Mathematics, and CTPS. It calculates the average score for each student and for each course.

#### 3.4.1 Program Code Java

**File name:** `SIAKAD12.java`

```java
import java.util.Scanner;

public class SIAKAD12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] scores = new int[4][3];

        for (int i = 0; i < scores.length; i++) {
            System.out.println("Enter scores for student no. " + (i + 1));
            double totalPerStudent = 0;

            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Score for course " + (j + 1) + ": ");
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }

            System.out.println("Average score: "
                    + totalPerStudent / scores[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Average score of each course:");

        for (int j = 0; j < scores[0].length; j++) {
            double totalPerCourse = 0;

            for (int i = 0; i < scores.length; i++) {
                totalPerCourse += scores[i][j];
            }

            System.out.println("Course " + (j + 1) + ": "
                    + totalPerCourse / scores.length);
        }

        sc.close();
    }
}
```

#### 3.4.2 Execution Result / Screenshot Output

Example input:

```text
Student 1: 80 85 90
Student 2: 70 75 80
Student 3: 90 90 85
Student 4: 60 70 75
```

Expected averages:

```text
Student 1 average: 85.0
Student 2 average: 75.0
Student 3 average: 88.33333333333333
Student 4 average: 68.33333333333333

Average score of each course:
Course 1: 75.0
Course 2: 80.0
Course 3: 82.5
```

#### 3.4.3 Answers to Questions / Reflection Questions

* **Question 1:** What if the number of students and the number of courses change? Modify the SIAKAD program so that both numbers can be decided while the program runs.
  * **Answer:** The program can ask the user to enter the number of students and courses first. Those values are then used to create the array dynamically. All loops use `.length`, so they can process different dimensions without fixed loop limits.

```java
import java.util.Scanner;

public class SIAKAD12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numStudents = sc.nextInt();

        System.out.print("Enter number of courses: ");
        int numCourses = sc.nextInt();

        while (numStudents <= 0 || numCourses <= 0) {
            System.out.println("Both values must be greater than 0.");
            System.out.print("Enter number of students: ");
            numStudents = sc.nextInt();
            System.out.print("Enter number of courses: ");
            numCourses = sc.nextInt();
        }

        int[][] scores = new int[numStudents][numCourses];

        for (int i = 0; i < scores.length; i++) {
            double totalPerStudent = 0;
            System.out.println("Enter scores for student " + (i + 1));

            for (int j = 0; j < scores[i].length; j++) {
                System.out.print("Course " + (j + 1) + ": ");
                scores[i][j] = sc.nextInt();
                totalPerStudent += scores[i][j];
            }

            System.out.println("Student average: "
                    + totalPerStudent / scores[i].length);
        }

        System.out.println("\nAverage score of each course:");
        for (int j = 0; j < scores[0].length; j++) {
            double totalPerCourse = 0;

            for (int i = 0; i < scores.length; i++) {
                totalPerCourse += scores[i][j];
            }

            System.out.println("Course " + (j + 1) + ": "
                    + totalPerCourse / scores.length);
        }

        sc.close();
    }
}
```

**Discussion Questions**

* **Question 1:** In Code 20, the variable `totalPerStudent` is declared inside the outer loop. What happens if you move the declaration outside the loop? Explain with an example of scores.
  * **Answer:** If `totalPerStudent` is declared outside the outer loop and is not reset to zero for each student, the total from the previous student will be included in the next student's average. For example, if the first student's total is 240 and the second student's total is 210, the second average would incorrectly use 450 instead of 210. Therefore, the variable should be initialized to zero inside the outer loop for every student.

* **Question 2:** If some scores have not been entered yet (they hold the default value 0), how does this affect the average? Discuss whether the program should distinguish "not entered" from "a score of 0".
  * **Answer:** An unentered element with the default value 0 is included in the total and in the number of columns when calculating the average. This can make the average lower than the actual average of the entered scores. The program should distinguish between a score of 0 and a score that has not been entered, for example by using a separate boolean array to record whether each score has been entered.

---

## 4: INDEPENDENT ASSIGNMENT

### 4.1 Assignment: Student Survey

The assignment implements the survey exercise from the Programming Fundamentals theory slides. There are 10 respondents and 6 questions. Each answer must be a value from 1 to 5. The program stores the answers in a two-dimensional array and calculates the average for each respondent, each question, and the overall survey.

#### 4.1.1 Program Code Java

**File name:** `Survey12.java`

```java
import java.util.Scanner;

public class Survey12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int NUM_RESPONDENTS = 10;
        final int NUM_QUESTIONS = 6;

        int[][] answers = new int[NUM_RESPONDENTS][NUM_QUESTIONS];

        // Input survey answers
        for (int i = 0; i < answers.length; i++) {
            System.out.println("\nRespondent " + (i + 1));

            for (int j = 0; j < answers[i].length; j++) {
                int value;

                do {
                    System.out.print("Answer for question " + (j + 1)
                            + " (1-5): ");
                    value = sc.nextInt();

                    if (value < 1 || value > 5) {
                        System.out.println("Invalid answer. Enter a value from 1 to 5.");
                    }
                } while (value < 1 || value > 5);

                answers[i][j] = value;
            }
        }

        // Calculate average for each respondent
        System.out.println("\n===== AVERAGE SCORE PER RESPONDENT =====");
        double overallTotal = 0;

        for (int i = 0; i < answers.length; i++) {
            int respondentTotal = 0;

            for (int j = 0; j < answers[i].length; j++) {
                respondentTotal += answers[i][j];
            }

            double respondentAverage =
                    (double) respondentTotal / answers[i].length;

            System.out.println("Respondent " + (i + 1) + ": "
                    + respondentAverage);

            overallTotal += respondentTotal;
        }

        // Calculate average for each question
        System.out.println("\n===== AVERAGE SCORE PER QUESTION =====");

        for (int j = 0; j < answers[0].length; j++) {
            int questionTotal = 0;

            for (int i = 0; i < answers.length; i++) {
                questionTotal += answers[i][j];
            }

            double questionAverage =
                    (double) questionTotal / answers.length;

            System.out.println("Question " + (j + 1) + ": "
                    + questionAverage);
        }

        // Calculate overall average
        double overallAverage =
                overallTotal / (NUM_RESPONDENTS * NUM_QUESTIONS);

        System.out.println("\nOverall average score: " + overallAverage);

        sc.close();
    }
}
```

#### 4.1.2 Execution Result / Screenshot Output

Example input data (10 respondents × 6 questions):

```text
Respondent 1:  5 4 3 4 5 4
Respondent 2:  4 4 4 3 4 5
Respondent 3:  3 4 5 4 3 4
Respondent 4:  5 5 4 4 5 5
Respondent 5:  4 3 4 5 4 3
Respondent 6:  3 3 4 4 4 4
Respondent 7:  5 4 5 5 4 5
Respondent 8:  4 5 4 3 4 4
Respondent 9:  3 4 3 4 5 4
Respondent 10: 4 4 4 4 4 4
```

Expected output calculated from the sample data:

```text
===== AVERAGE SCORE PER RESPONDENT =====
Respondent 1: 4.166666666666667
Respondent 2: 4.0
Respondent 3: 3.8333333333333335
Respondent 4: 4.666666666666667
Respondent 5: 3.8333333333333335
Respondent 6: 3.6666666666666665
Respondent 7: 4.666666666666667
Respondent 8: 4.0
Respondent 9: 3.8333333333333335
Respondent 10: 4.0

===== AVERAGE SCORE PER QUESTION =====
Question 1: 4.0
Question 2: 4.0
Question 3: 4.0
Question 4: 4.0
Question 5: 4.2
Question 6: 4.2

Overall average score: 4.066666666666666
```

---

## 5: REFLECTION

* **Question 1:** Name two real-world situations that can be modeled with a 2-dimensional array, and explain what the rows and columns represent.
  * **Answer:** First, a classroom seating arrangement can be represented using a two-dimensional array. The rows represent the seating rows, while the columns represent the seat positions in each row. Second, student grades can be stored in a two-dimensional array. The rows represent students, while the columns represent different courses.

* **Question 2:** What is the main difference between a square 2-dimensional array and a jagged array? Give one example use case for each.
  * **Answer:** A square two-dimensional array has the same number of rows and columns, such as a 3 × 3 matrix used in mathematical calculations. A jagged array has rows with different lengths, such as storing the number of subjects taken by students when each student may take a different number of subjects.

* **Question 3:** In which part of this jobsheet did you make index mistakes most often? How can you prevent them?
  * **Answer:** The most confusing part for me is accessing elements in Experiment 2 because the row and column numbers entered by the user start from 1, while Java array indexes start from 0. I can prevent this mistake by subtracting 1 from the user's row and column values, checking the valid range before accessing the array, and using `.length` instead of fixed loop limits.

---

## 6: CONCLUSION

In this lab, I learned that a two-dimensional array stores data in rows and columns, and each element is accessed using two indexes. The first index represents the row, while the second index represents the column. Java array indexes start from 0, and the `.length` attribute can be used to determine the number of rows or the length of a specific row.

I also learned how to process two-dimensional arrays using nested `for` loops and `foreach` loops. A regular `for` loop is useful when the index is needed, while a `foreach` loop is simpler when the program only needs to read each element. In addition, a jagged array allows each row to have a different length.

The experiments showed how two-dimensional arrays can be used in practical situations, such as managing cinema seats and storing student scores in SIAKAD. By using nested loops, the program can calculate averages for each student and each course. The independent survey assignment also demonstrated how a two-dimensional array can store multiple respondents' answers and calculate respondent, question, and overall averages.
