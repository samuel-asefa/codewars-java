# Codewars Java

These three kata use a `TreeSet` to keep distinct values in sorted order.

| Kata | Method | Example |
| --- | --- | --- |
| [Two to One](https://www.codewars.com/kata/5656b6906de340bd1b0000ac) | `TwoToOne.longest` | `"cab", "bad"` → `"abcd"` |
| [Form The Minimum](https://www.codewars.com/kata/5ac6932b2f317b96980000ca) | `Minimum.minValue` | `[9, 1, 2, 9]` → `129` |
| [Which are in?](https://www.codewars.com/kata/550554fd08b86f84fe000a58) | `WhichAreIn.inArray` | `["one", "two"], ["stone"]` → `["one"]` |

Run the checks with JDK 17 or newer.

```sh
javac -d out src/*.java tests/*.java
java -cp out KataTest
```
