leetcode 6:

class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1 || numRows >= s.length()) return s;
        
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new StringBuilder();
        }
        
        int cur = 0;
        int dir = 1;
        
        for (int i = 0; i < s.length(); i++) {
            rows[cur].append(s.charAt(i));
            if (cur == 0) {
                dir = 1;
            } else if (cur == numRows - 1) {
                dir = -1;
            }
            cur = cur + dir;
        }
        
        StringBuilder res = new StringBuilder();
        for (int i = 0; i < numRows; i++) {
            res.append(rows[i]);
        }
        
        return res.toString();
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        
        String s = "PAYPALISHIRING";
        System.out.println("numRows = 3: " + sol.convert(s, 3)); // Output: PAHNAPLSIIGYIR
        System.out.println("numRows = 4: " + sol.convert(s, 4)); // Output: PINALSIGYAHRPI
    }
}
output:

Example 1:

Input: s = "PAYPALISHIRING", numRows = 3
Output: "PAHNAPLSIIGYIR"
Example 2:

Input: s = "PAYPALISHIRING", numRows = 4
Output: "PINALSIGYAHRPI"
Explanation:
P     I    N
A   L S  I G
Y A   H R
P     I
Example 3:

Input: s = "A", numRows = 1
Output: "A"
 
-------------------------------------------------------------------------------------------------------------
146:leetcode :
class LRUCache {
    LinkedHashMap<Integer, Integer> map;
    int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new LinkedHashMap<>(capacity, 0.75f, true);
    }

    public int get(int key) {
        return map.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        map.put(key, value);
        if (map.size() > capacity) {
            int k = map.keySet().iterator().next();
            map.remove(k);
        }
    }
}
// When the map's size exceeds capacity * 0.75, it automatically resizes and rehashes its internal table

output:

Input
["LRUCache", "put", "put", "get", "put", "get", "put", "get", "get", "get"]
[[2], [1, 1], [2, 2], [1], [3, 3], [2], [4, 4], [1], [3], [4]]
Output
[null, null, null, 1, null, -1, null, -1, 3, 4]

----------------------------------------------------------------------------------------------------------
1396:leetcode 
 
class UndergroundSystem {

    class Passenger {
        String station;
        int time;

        Passenger(String station, int time) {
            this.station = station;
            this.time = time;
        }
    }

    class Route {
        int totalTime = 0;
        int count = 0;
    }

    HashMap<Integer, Passenger> checkInMap;
    HashMap<String, Route> routeMap;

    public UndergroundSystem() {
        checkInMap = new HashMap<>();
        routeMap = new HashMap<>();
    }

    public void checkIn(int id, String stationName, int t) {
        checkInMap.put(id, new Passenger(stationName, t));
    }

    public void checkOut(int id, String stationName, int t) {
        Passenger p = checkInMap.get(id);
        String route = p.station + "-" + stationName;
        int travelTime = t - p.time;

        routeMap.putIfAbsent(route, new Route());
        Route r = routeMap.get(route);
        r.totalTime += travelTime;
        r.count++;

        checkInMap.remove(id);
    }

    public double getAverageTime(String startStation, String endStation) {
        String route = startStation + "-" + endStation;
        Route r = routeMap.get(route);
        return (double) r.totalTime / r.count;
    }
}

output:

Input
["UndergroundSystem","checkIn","checkIn","checkIn","checkOut","checkOut","checkOut","getAverageTime","getAverageTime","checkIn","getAverageTime","checkOut","getAverageTime"]
[[],[45,"Leyton",3],[32,"Paradise",8],[27,"Leyton",10],[45,"Waterloo",15],[27,"Waterloo",20],[32,"Cambridge",22],["Paradise","Cambridge"],["Leyton","Waterloo"],[10,"Leyton",24],["Leyton","Waterloo"],[10,"Waterloo",38],["Leyton","Waterloo"]]

Output
[null,null,null,null,null,null,null,14.00000,11.00000,null,11.00000,null,12.00000]

------------------------------------------------------------------------------------------------------------------
15: leetcode 
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i - 1] == nums[i])
                continue;
            int L = i + 1, R = nums.length - 1;
            while (L < R) {
                int sum = nums[i] + nums[L] + nums[R];
                if (sum == 0) {
                    res.add(Arrays.asList(nums[i], nums[L], nums[R]));
                    L++;
                    R--;
                    // Skip duplicates
                    while (L < R && nums[L] == nums[L - 1])
                        L++;
                    while (L < R && nums[R] == nums[R + 1])
                        R--;
                }
                else if (sum < 0)
                    L++;
                else
                    R--;
            }
        }
        return res;
    }
}
------------------------------------------------------------------------------------------------------------------
Inheritance

> creating a new class from an existing class
> A existing class may call parent class | base class | super class
> A new class is called sub class | child class | derived class

Adv Inheritance
sub class also can use base class properties and methods .
--------------------
Types of Inheritance
1. single 2. multilevel 3. multiple (java doesn't support) 4. hierarchal 5. hybrid 6. Multipath
---------------------------------------------------------------------------------------------------------------
example:
//single inheritance:
class Emp {
    public void displayEmp() {
        System.out.println("From Emp");
    }
}

class Manager extends Emp {
    public void displayMan() {
        System.out.println("From Manager");
    }
}

class Main {
    public static void main(String args[]) {
        Manager m = new Manager();
        m.displayEmp();
        m.displayMan();
    }
}

output:

From Emp
From Manager
-----------------------------------------------------------------------------------------------------------------
//multilevel 

// Grandparent and Parent classes (implied by the top closing braces and method calls)
class Employee {
    public void displayEmp() {
        System.out.println("Employee Details");
    }
}

class Manager extends Employee {
    public void displayMan() {
        System.out.println("Manager Details");
    }
}

// Child class shown in the image
class Client extends Manager {
    public void displayClient() {
        System.out.println("Client Address");
    }
}

class Main {
    public static void main(String args[]) {
        Client c = new Client();
        c.displayEmp(); // Inherited from Employee (via Manager)
        c.displayMan(); // Inherited from Manager
        c.displayMan(); // Called a second time
    }
}
 
output:

From Emp
From Manager
From Emp
From Client
---------------------------------------------------------------------------------------------
//hierarchical  

// Parent Class
class Vehicle {
    public void startEngine() {
        System.out.println("Engine started.");
    }
}

// Child Class 1
class Car extends Vehicle {
    public void drive() {
        System.out.println("Driving the car.");
    }
}

// Child Class 2
class Bike extends Vehicle {
    public void ride() {
        System.out.println("Riding the bike.");
    }
}

public class Main {
    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.startEngine(); // Inherited from Vehicle
        myCar.drive();       // Specific to Car

        Bike myBike = new Bike();
        myBike.startEngine(); // Inherited from Vehicle
        myBike.ride();        // Specific to Bike
    }
}

Output:

Engine started.
Driving the car.
Engine started.
Riding the bike.

------------------------------------------------------------------------------------------------------------
  //hybrid:

// Base Superclass
class Emp {
    public void displayEmp() {
        System.out.println("From Emp");
    }
}

// Child 1 of Emp (Hierarchical)
class Manager extends Emp {
    public void displayMan() {
        System.out.println("From Manager");
    }
}

// Child 2 of Emp (Hierarchical)
class Client extends Emp {
    public void displayClient() {
        System.out.println("From Client");
    }
}

// Child of Manager (Multilevel)
class TeamLead extends Manager {
    public void displayLead() {
        System.out.println("From TeamLead");
    }
}

public class Main {
    public static void main(String[] args) {
        // Object of TeamLead accesses Emp, Manager, and TeamLead methods
        TeamLead tl = new TeamLead();
        tl.displayEmp();  // From Emp
        tl.displayMan();  // From Manager
        tl.displayLead(); // From TeamLead

        // Object of Client accesses Emp and Client methods
        Client c = new Client();
        c.displayEmp();    // From Emp
        c.displayClient(); // From Client
    }
}

output:

From Emp
From Manager
From TeamLead
From Emp
From Client

-------------------------------------------------------------------------------------------------------
