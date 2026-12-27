Campus Cafe Inventory System
Project Description
This is a simple Java program for managing products in a campus cafe. 
We can add products, view them, check their total value, find the average price, restock products and make copies of existing products.

Run the inventory application:
```bash
java Main
```
Run the warm-up program:
```bash
java Warmup
```

Assignment Questions
1. What did you predict for Warmup.java, and what did it actually print? Explain the lines that surprised you.
   Example predicted output (replace with your own prediction):
```text
7 5.0 130
Two
```
The Switch case line surprised me.<br>
Expected actual output:
```text
7 5.0 -126
Two
Three
```
The value 130 becomes -126 because narrowing an int to a byte retains only the lowest eight bits, and 130 is outside the byte range of -128 to 127.
Both Two and Three are printed because there is no break statement after case 2, causing switch-case fall-through.
******

2. What is the difference between the static variable totalProducts and the instance variable name?<br>
   **Answer:** The static variable `totalProducts` belongs to the Product class and is shared by all Product objects. The instance variable `name` belongs to an individual Product object, so each product can have its own name.
******

3. What does the copy constructor do, and why does changing p2.name not change p1.name?<br>
   **Answer:** The copy constructor creates a new Product object by copying the name, price and quantity from an existing object and increments `totalProducts`. Changing `p2.name` does not change `p1.name` because the objects have separate instance fields, and assigning a new String to one field does not modify the other.
******

4. Why does Java force you to write (int) average when converting a double to an int, and what happens to the decimal part?<br>
   **Answer:** Java requires explicit casting because converting a double to an int is a narrowing conversion that can cause data loss. The decimal part is discarded toward zero rather than rounded, so an average of 12.75 becomes 12.<br>
******

Project Files <br>
   `Product.java` - Product fields, constructors, stock value and display methods. <br>
   `Main.java` - Menu, input validation and inventory operations. <br>
   `Warmup.java` - Type casting and switch-case practice. <br>
   `output.txt` - Console test session. <br>
   `README.md` - Project instructions and assignment answers. <br>