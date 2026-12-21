# pascal-triangle0652

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** 0.06 s  
**Memory:** N/A  
**Submitted:** 2026-12-21T17:10:58.155Z  

```java
class Solution {
    ArrayList<Integer> nthRowOfPascalTriangle(int n) {
        // code here
        ArrayList<Integer> row=new ArrayList<>();
        long value=1;
        for(int i=0;i<n;i++){
            row.add((int)value);
            value=value*(n-1-i)/(i+1);
        }
        return row;
        
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/pascal-triangle0652/1)