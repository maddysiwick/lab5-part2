TechSupport - the DodgySoft Technical support system, version #2.

This project is part of the material for the book

   Objects First with Java - A Practical Introduction using BlueJ
   Seventh edition
   David J. Barnes and Michael Kölling

This project is discussed in chapter 6.


This project implements a second version of the technical support system 
example. It is an intermediate version intended to demonstrate the first
few changes discussed in this book chapter.


To start this program, create a SupportSystem object and execute the "start" 
method.

Then start describing your problem by typing in the terminal window.

24. A map is a collection of key-value pairs. It functions a lot like an ArrayList, except instead of the items 
being associated to indexes they are associated to a key, which could be any type of object. A HashMap is a specific
type of map that seems to make use of something called a hash function, but I don't really understand what that is.
Creating a hash map involves specifying a type for the keys and the values.

25. Methods such as get() and containsKey() or containsValue() rely on the keys and values having an equals() method,
meaning that they must be of type Object and not primitive types. This can be gotten around by using wrapper classes
such as Integer.

26. You can use the size() method
28. it replaces the original value for the key with the new value
29. This causes no issues, you can access the value from either key
30. phonebook.containsKey("Madeleine Siwick");
31. it returns a null value
32. System.out.println(hashMap.keySet());

34. A Set is a type of collection that does not allow repeat values, contrary to a List which does. A set also doesn't keep 
items in order, unlike a List which has them ordered and allows items to be accessed via their index. A HashSet is a subclass 
of Set that seems to make use of the hash function (?) to make accessing elements faster. The ArrayList is a subclass
of List. Neither list or set can be used on their own, you need to create an instance of a subclass, and both are dynamic (you
can increase the size) collections.

35. returning the words from the input as a HashSet versus as an ArrayList would have no impact on the result.
36. no, as the regex "\s" splits by whitespace regardless of length


43. the 