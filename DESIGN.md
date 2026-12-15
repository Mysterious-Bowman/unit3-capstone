# Design explanation

**Why is this topic personal or humorous to you?**
i have a few cats at home and some of them have favorite toys

**What does each class represent and why does the primary class contain an object of the second class?**
First class repersents the cat while my secondary repersents their favorite toy which is owned by said cat

**What defaults does your no-argument constructor use, and why?**
"fluff", 1, "grey", false, 0.1, FavoriteToy(); 
i thought fluff sounds cute, 1 as it is small but makes sense, gray because one of my cats is, doesnt like wet food because two of my cats dont, 0.1 because i wanted to make them very small, and i just used a default constructor for the favorite toy

**What is the purpose of your third constructor? Which arguments does it accept?**
it is to maek a cat without typing every hting, just accepts name age and weight
**How do you ensure the creation counter increases exactly once per object?**
just have "numCats++;" on each constructor

**What does your tester demonstrate?**
that each constructor and varible works as do the two "toString()' methods