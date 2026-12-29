# Picking Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array of integers, find the longest subarray where the absolute difference between any two elements is less than or equal to $1$.  

**Example**  

$a=[1,1,2,2,4,4,5,5,5]$  

There are two subarrays meeting the criterion: $[1,1,2,2]$ and $[4,4,5,5,5]$.  The maximum length subarray has $5$ elements.

**Function Description**  

Complete the *pickingNumbers* function in the editor below.  

pickingNumbers has the following parameter(s):  

- *int a[n]:* an array of integers  

**Returns**  

- *int:*  the length of the longest subarray that meets the criterion  

**Input Format**

The first line contains a single integer $n$, the size of the array $a$.   	
The second line contains $n$ space-separated integers, each an $a[i]$.

**Constraints**

- $2 \le n \le 100$
- $0 < a[i] < 100$
- The answer will be $\ge 2$. 

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-29T18:39:10.282Z  

```java
import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

class Result {

    /*
     * Complete the 'pickingNumbers' function below.
     *
     * The function is expected to return an INTEGER.
     * The function accepts INTEGER_ARRAY a as parameter.
     */

    public static int pickingNumbers(List<Integer> a) {
   Collections.sort(a);
    int left = 0;
    int maxLength = 0;
    for (int right = 0; right < a.size(); right++) {
        while (a.get(right) - a.get(left) > 1) left++;
        maxLength = Math.max(maxLength, right - left + 1);
    }
    return maxLength;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        String[] aTemp = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

        List<Integer> a = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int aItem = Integer.parseInt(aTemp[i]);
            a.add(aItem);
        }

        int result = Result.pickingNumbers(a);

        bufferedWriter.write(String.valueOf(result));
        bufferedWriter.newLine();

        bufferedReader.close();
        bufferedWriter.close();
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/picking-numbers/problem)