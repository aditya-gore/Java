# Coding Problems

Common coding problems asked in Java interviews.

---

## String Problems

### 1. Reverse a String
```java
public String reverse(String str) {
    return new StringBuilder(str).reverse().toString();
}

// Without StringBuilder
public String reverseManual(String str) {
    char[] chars = str.toCharArray();
    int left = 0, right = chars.length - 1;
    while (left < right) {
        char temp = chars[left];
        chars[left] = chars[right];
        chars[right] = temp;
        left++;
        right--;
    }
    return new String(chars);
}
```

### 2. Check if String is Palindrome
```java
public boolean isPalindrome(String str) {
    str = str.toLowerCase().replaceAll("[^a-z0-9]", "");
    int left = 0, right = str.length() - 1;
    while (left < right) {
        if (str.charAt(left++) != str.charAt(right--)) {
            return false;
        }
    }
    return true;
}
```

### 3. Check Anagram
```java
public boolean isAnagram(String s1, String s2) {
    if (s1.length() != s2.length()) return false;
    
    int[] count = new int[26];
    for (int i = 0; i < s1.length(); i++) {
        count[s1.charAt(i) - 'a']++;
        count[s2.charAt(i) - 'a']--;
    }
    
    for (int c : count) {
        if (c != 0) return false;
    }
    return true;
}
```

### 4. Find First Non-Repeating Character
```java
public char firstNonRepeating(String str) {
    Map<Character, Integer> count = new LinkedHashMap<>();
    for (char c : str.toCharArray()) {
        count.put(c, count.getOrDefault(c, 0) + 1);
    }
    for (Map.Entry<Character, Integer> entry : count.entrySet()) {
        if (entry.getValue() == 1) {
            return entry.getKey();
        }
    }
    return '\0';
}
```

---

## Array Problems

### 5. Find Duplicate in Array
```java
public int findDuplicate(int[] nums) {
    Set<Integer> seen = new HashSet<>();
    for (int num : nums) {
        if (!seen.add(num)) {
            return num;
        }
    }
    return -1;
}
```

### 6. Find Missing Number (1 to N)
```java
public int findMissing(int[] nums, int n) {
    int expectedSum = n * (n + 1) / 2;
    int actualSum = Arrays.stream(nums).sum();
    return expectedSum - actualSum;
}
```

### 7. Two Sum
```java
public int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> map = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
        int complement = target - nums[i];
        if (map.containsKey(complement)) {
            return new int[]{map.get(complement), i};
        }
        map.put(nums[i], i);
    }
    return new int[]{};
}
```

### 8. Merge Two Sorted Arrays
```java
public int[] merge(int[] a, int[] b) {
    int[] result = new int[a.length + b.length];
    int i = 0, j = 0, k = 0;
    
    while (i < a.length && j < b.length) {
        if (a[i] <= b[j]) {
            result[k++] = a[i++];
        } else {
            result[k++] = b[j++];
        }
    }
    
    while (i < a.length) result[k++] = a[i++];
    while (j < b.length) result[k++] = b[j++];
    
    return result;
}
```

---

## Number Problems

### 9. Check Prime Number
```java
public boolean isPrime(int n) {
    if (n < 2) return false;
    if (n == 2) return true;
    if (n % 2 == 0) return false;
    
    for (int i = 3; i <= Math.sqrt(n); i += 2) {
        if (n % i == 0) return false;
    }
    return true;
}
```

### 10. Fibonacci Series
```java
// Iterative
public int fibonacci(int n) {
    if (n <= 1) return n;
    int a = 0, b = 1;
    for (int i = 2; i <= n; i++) {
        int c = a + b;
        a = b;
        b = c;
    }
    return b;
}

// Stream
public List<Integer> fibonacciSeries(int n) {
    return Stream.iterate(new int[]{0, 1}, arr -> new int[]{arr[1], arr[0] + arr[1]})
        .limit(n)
        .map(arr -> arr[0])
        .collect(Collectors.toList());
}
```

### 11. Factorial
```java
// Iterative
public long factorial(int n) {
    long result = 1;
    for (int i = 2; i <= n; i++) {
        result *= i;
    }
    return result;
}

// Recursive
public long factorialRecursive(int n) {
    return (n <= 1) ? 1 : n * factorialRecursive(n - 1);
}
```

---

## Stream Problems

### 12. Find Second Highest Number
```java
public int secondHighest(List<Integer> numbers) {
    return numbers.stream()
        .distinct()
        .sorted(Comparator.reverseOrder())
        .skip(1)
        .findFirst()
        .orElseThrow();
}
```

### 13. Group Strings by Length
```java
public Map<Integer, List<String>> groupByLength(List<String> strings) {
    return strings.stream()
        .collect(Collectors.groupingBy(String::length));
}
```

### 14. Count Word Frequency
```java
public Map<String, Long> wordFrequency(String text) {
    return Arrays.stream(text.toLowerCase().split("\\s+"))
        .collect(Collectors.groupingBy(
            Function.identity(),
            Collectors.counting()
        ));
}
```

### 15. Filter and Transform
```java
// Get names of employees older than 30, sorted alphabetically
public List<String> filterEmployees(List<Employee> employees) {
    return employees.stream()
        .filter(e -> e.getAge() > 30)
        .map(Employee::getName)
        .sorted()
        .collect(Collectors.toList());
}
```

---

## LinkedList Problems

### 16. Reverse LinkedList
```java
public ListNode reverse(ListNode head) {
    ListNode prev = null;
    ListNode current = head;
    
    while (current != null) {
        ListNode next = current.next;
        current.next = prev;
        prev = current;
        current = next;
    }
    return prev;
}
```

### 17. Detect Cycle in LinkedList
```java
public boolean hasCycle(ListNode head) {
    if (head == null) return false;
    
    ListNode slow = head;
    ListNode fast = head;
    
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) return true;
    }
    return false;
}
```

### 18. Find Middle of LinkedList
```java
public ListNode findMiddle(ListNode head) {
    ListNode slow = head;
    ListNode fast = head;
    
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
}
```

---

## Tips for Coding Interviews

1. **Clarify requirements** before coding
2. **Think out loud** - explain your approach
3. **Start with brute force**, then optimize
4. **Consider edge cases**: null, empty, single element
5. **Test your code** with examples
6. **Analyze time and space complexity**
7. **Use meaningful variable names**
8. **Don't panic** - it's okay to ask for hints
