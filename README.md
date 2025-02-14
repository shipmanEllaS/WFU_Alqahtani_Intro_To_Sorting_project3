## Question: Out of all the Big-Oh running times you have seen so far, what you do you think are the running times for...
### (a) linearSearch
This method is recursive, and the input for the linearSearch method call is subracted by one (it functionally behaves like a for 
loop), meaning that the complexity of the method is O(n).

### (b) binarySearch
This method is recursive, and the input for the binarySearch method call is divided, indicating that the complexity of
the method is O(log(n)).

### (c) isSorted
This method uses the .equals method to compare two ArrayLists, which iterates through the elements of the ArrayLists to reach a 
conclusion (boolean). The complexity of the function scales directly depending on how large both ArrayLists are, meaning the 
method has a complexity of O(n).
