# Airline Performance Analysis System

A Java console application that compares airlines by flight delay rate and ticket price,
helping users find the most punctual and affordable options.

## Features
- View all flights
- Rank airlines by punctuality
- Rank airlines by average ticket price
- Search for an airline by name
- Find the cheapest flights on a route
- Add a new flight

## Tech Stack
- **Language:** Java (JDK 17 or newer)
- **Database:** MySQL, connected through JDBC
- **Editor:** VS Code

## DSA Concepts Used
| Concept | Used for |
|---|---|
| Merge sort | Ranking airlines and sorting flights by price |
| Binary search | Finding an airline by name |
| Linear search | Finding flights on a route |
| HashMap | Grouping flights by airline |

## Sample Output
Punctuality ranking with the sample data:

```
Rank  Airline       Flights   Delay Rate    Avg Price
1     AeroIndus           4         0.0%      6050.00
2     SkyJet              4        25.0%      5250.00
3     CloudAir            4        50.0%      4800.00
4     BlueWings           4        75.0%      4500.00
```

A flight is counted as delayed if it is more than 15 minutes late.

## Getting Started
1. Clone or download this repository.
2. Download [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/) (Platform Independent),
   create a folder named `lib` in the project, and copy the `.jar` file into it.
3. Run `sql/setup.sql` in MySQL Workbench to create the database and sample data.
4. In `src/DBConnection.java`, replace `your_password` with your MySQL password.
5. Open the project folder in VS Code (with the Extension Pack for Java) and run `src/Main.java`.

## Project Structure
```
AirlineProject/
├── sql/
│   └── setup.sql            Database and sample data
└── src/
    ├── Main.java            Menu and features
    ├── Flight.java          Flight details
    ├── AirlineStats.java    Delay rate and average price
    ├── FlightDAO.java       SQL queries
    ├── DBConnection.java    Database connection
    └── DSAUtils.java        Merge sort and binary search
```

## Future Improvements
- Update and delete flights
- Compare airline prices route by route
