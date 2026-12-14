# Airline Performance Analysis System

A Java console application that compares airlines by flight delay rate and ticket price,
using JDBC with MySQL, merge sort, binary search, linear search and a HashMap.

## Setup (one time)
1. Install: JDK 17 or newer, MySQL Server (with MySQL Workbench), VS Code.
2. In VS Code, install the extension "Extension Pack for Java".
3. Download MySQL Connector/J from https://dev.mysql.com/downloads/connector/j/
   (choose "Platform Independent", ZIP). Unzip it and copy the `.jar` file into the `lib` folder.
4. In MySQL Workbench, open `sql/setup.sql` and run the whole script (lightning icon).
5. In `src/DBConnection.java`, replace `your_password` with your MySQL password.

## Run
In VS Code: File > Open Folder > choose `AirlineProject` (this folder itself),
open `src/Main.java`, and click Run.

## Common errors
| Message | Fix |
|---|---|
| No suitable driver found | The connector jar is not in `lib`. Add it, then run "Java: Clean Java Language Server Workspace" from Ctrl+Shift+P |
| Access denied for user | Wrong password in DBConnection.java |
| Communications link failure | MySQL server is not running |
| Unknown database 'airline_db' | Run sql/setup.sql |

## Files
| File | Job |
|---|---|
| Flight.java | Data of one flight |
| AirlineStats.java | Totals, delay rate and average price of one airline |
| DBConnection.java | Connects to MySQL |
| FlightDAO.java | SQL queries (SELECT, INSERT) |
| DSAUtils.java | Merge sort and binary search |
| Main.java | Menu and features |

## How it works
Menu choice -> FlightDAO reads rows from MySQL -> each row becomes a Flight object
(stored in an ArrayList) -> a HashMap groups flights by airline -> merge sort ranks them -> print.

- Delayed flight: more than 15 minutes late (a rule chosen for this project).
- Delay rate = delayed flights / total flights x 100
- Average price = total price / total flights

Example: SkyJet has delays 5, 25, 0, 10. One is above 15, so delay rate = 1/4 = 25%.

## Questions you may be asked
**Why merge sort?** It is O(n log n) in all cases. Bubble sort is O(n^2). It is also stable
(equal items keep their order).

**How does merge sort work?** Split the list into halves until each has one item,
then merge the halves back in sorted order.

**What is a Comparator?** It tells the sort which of two items comes first, so one merge sort
can sort by delay, price or name. `(a, b) -> ...` is a lambda, a short way to write it.

**What does `<T>` mean?** Generics: the same method works for Flight and AirlineStats lists.

**How does binary search work?** Check the middle item; if the name is smaller, search the left half,
else the right half. O(log n). The list must be sorted first.

**Is binary search really faster here?** Not for this program: we sort (O(n log n)) before each
search, so one linear search (O(n)) would be cheaper. Binary search pays off when you sort once
and search many times. It is used here to demonstrate the concept.

**Why HashMap?** It finds an airline's totals in O(1) average time while grouping.

**What is JDBC?** The Java API for talking to a database: Connection, PreparedStatement, ResultSet.

**Why PreparedStatement?** Values go in through `?` placeholders, which prevents SQL injection.

**executeQuery vs executeUpdate?** executeQuery is for SELECT; executeUpdate is for INSERT, UPDATE, DELETE.

**Limitations / future work:** sample data is made up; prices are averaged across different routes;
no update or delete option yet.
