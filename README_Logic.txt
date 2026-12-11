SECTION B – INTERMEDIATE ARRAY LOGIC (TASKS 9–16)
Short Java programs with simple logic notes

Task 9 – Triplets with Zero Sum
Logic:
1. Sort the array.
2. Fix one number using i.
3. Use left and right pointers for the other two numbers.
4. If sum is zero, print the triplet and move both pointers.
5. If sum is small, move left forward. If sum is large, move right backward.
6. Skip repeated values to avoid duplicate triplets.

Task 10 – Closest Pair to Target
Logic:
1. Sort the array.
2. Start left at the first element and right at the last.
3. Calculate their sum and its difference from K.
4. Save the pair if this difference is the smallest so far.
5. If sum is below K, move left. Otherwise move right.

Task 11 – Maximum Sum of Non-Adjacent Elements
Logic:
1. prev1 stores the best sum up to the previous position.
2. prev2 stores the best sum before the previous position.
3. For each number, compare skipping it (prev1) with taking it (prev2 + current number).
4. Keep the larger result.

Task 12 – Minimum Number of Jumps
Logic:
1. farthest stores the farthest index reachable so far.
2. end marks the end of the current jump range.
3. When i reaches end, take one jump and update end to farthest.
4. Stop when the last index is reached. If farthest cannot move forward, the end is unreachable.

Task 13 – Duplicate and Missing Number
Logic:
1. Create a count array for numbers 1 to N.
2. Count how many times each number appears.
3. Count 2 means duplicate; count 0 means missing.

Task 14 – Maximum Distance Between Same Elements
Logic:
1. Compare every pair of positions using two loops.
2. If the values are equal, calculate j - i.
3. Keep the largest distance.

Task 15 – Check Whether Two Arrays Are Disjoint
Logic:
1. Compare every element of the first array with every element of the second.
2. If any pair is equal, the arrays are not disjoint.
3. If no common value is found, the answer is true.

Task 16 – Maximum Sum Circular Rotation
Logic:
1. Calculate the total sum and the first rotation value: sum of i * a[i].
2. Calculate each next rotation using:
   nextValue = currentValue + totalSum - n * lastElementMovedToFront
3. Keep the maximum value.

How to run:
1. Open the folder in VS Code.
2. Open the Java file you want to run.
3. Run the file, or use:
   javac FileName.java
   java ClassName

Examples in the programs are the examples from the questions.
