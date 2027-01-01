# Maximum Subarray Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

We define the following:

- A *subarray* of array $a$ of length $n$ is a contiguous segment from $a[i]$ through $a[j]$ where $0 \le i \le j \lt n$.
- The *sum* of an array is the sum of its elements.

Given an $n$ element array of integers, $a$, and an integer, $m$, determine the maximum value of the sum of any of its subarrays modulo $m$. 

**Example**    
$a=[1,2,3]$    
$m=2$     

The following table lists all subarrays and their moduli:

```
		sum	%2
[1]		1	1
[2]		2	0
[3]		3	1
[1,2]		3	1
[2,3]		5	1
[1,2,3]		6	0
```
The maximum modulus is $1$.

**Function Description**

Complete the *maximumSum* function in the editor below.  

maximumSum has the following parameter(s):

- *long a[n]:* the array to analyze   
- *long m:* the modulo divisor   

**Returns**   
- *long:* the maximum (subarray sum modulo $m$)   

**Input Format**

The first line contains an integer $q$, the number of queries to perform.

The next $q$ pairs of lines are as follows:

- The first line contains two space-separated integers $n$ and (long)$m$, the length of $a$ and the modulo divisor.  
- The second line contains $n$ space-separated long integers $a[i]$.

**Constraints**

- $2 \le n \le 10^{5}$  
- $1 \le m \le 10^{14}$  
- $1 \le a[i] \le 10^{18}$  
- $2 \le $ the sum of $n$ over all test cases $ \le 5 \times 10^5$   

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2027-01-01T09:00:24.560Z  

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
     * Complete the 'maximumSum' function below.
     *
     * The function is expected to return a LONG_INTEGER.
     * The function accepts following parameters:
     *  1. LONG_INTEGER_ARRAY a
     *  2. LONG_INTEGER m
     */

    public static long maximumSum(List<Long> a, long m) {
    long difference=0;
    for(int low=0;low<a.size();low++){
        long sum=0;
    for(int high=low;high<a.size();high++){
        sum +=a.get(high);
        long modulo=sum%m;
        difference=Math.max(difference,modulo);
    }
    }
    return difference;
    }

}

public class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int q = Integer.parseInt(bufferedReader.readLine().trim());

        for (int qItr = 0; qItr < q; qItr++) {
            String[] firstMultipleInput = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

            int n = Integer.parseInt(firstMultipleInput[0]);

            long m = Long.parseLong(firstMultipleInput[1]);

            String[] aTemp = bufferedReader.readLine().replaceAll("\\s+$", "").split(" ");

            List<Long> a = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                long aItem = Long.parseLong(aTemp[i]);
                a.add(aItem);
            }

            long result = Result.maximumSum(a, m);

            bufferedWriter.write(String.valueOf(result));
            bufferedWriter.newLine();
        }

        bufferedReader.close();
        bufferedWriter.close();
    }
}

```

---

[View on HackerRank](https://www.hackerrank.com/challenges/maximum-subarray-sum/problem)