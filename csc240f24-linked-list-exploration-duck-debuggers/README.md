# CSC 240 - Linked List Exploration Project

[![Points badge](../../blob/badges/.github/badges/points.svg)](../../actions)


## Table of Contents

- [Purpose](#purpose)
- [Schedule](#schedule)
- [Task](#task)
- [Part 1 Dimensions](#implementation-dimensions) 
- [Part 2 Testing](#testing) 
- [Part 3 Displaying](#displaying) 
- [Submission](#submission)

## Purpose


Many programming tasks require the use of data structures. A linked list is a fundamental data structure of computer science. Though it is pretty rare to need to implement a linked list in a modern program, understanding the implementation of linked lists will help you to understand many other data structures. 

This project is meant to exercise the design and programming tasks required to successfully complete any similar project that you choose to take on. In this project, you will produce at least one of each of the exemplars of our learning and program outcomes for this course. These exemplars must be applied while exploring linked lists, since this is the focus of the project.

1. Plan program solutions using pseudo-code
2. Write program solutions using Java
3. Document code with appropriate explanatory information
4. Analyze problem situations
5. Use mathematical models to develop solutions
6. Develop algorithmic solutions
7. Implement and test problem solutions

## Schedule

1. Week 8 - Select Groups
2. Week 9 - Plan exploration.
3. Week 10 - Decide responsibilities of teammates
4. Week 11 - Explore the [Task](#task) based on your plan.
5. Week 12 - Continue work on the [Task](#task)
6. Week 13 - Continue work on the [Task](#task)
7. **Week 14** - Complete and [Submit](#submission) the project based on your plan.


## Task

In a group of 2 to 4 students, you will explore different ways of implementing, testing, and displaying linked lists. 

### Implementation Dimensions

There are a number of dimensions that you can explore. 

1. The first dimension is the type of value that the linked list is storing. Are you storing Objects, a basic data type, a specific class of objects, or a generic type?
2. Another dimension is the complexity of the link structure. Are you using a singly linked list, a doubly linked list, or a circular list? Does your List have only a head node or both a head and a tail node?
3. A third dimension is the API for your list. That is, the functions that your list will provide to users of it. This is explored by considering what you are creating the data structure for.

### Testing

There are 2 types of testing that you'll want to consider. 

1. functional testing: Does the list allow you do add, find, and remove items as specified?
2. performance testing: How much time does it take to do different operations with thousands to millions of items in it?

### Displaying

1. When displaying a linked list, are you showing this as text or graphically?
2. Will you display the whole list or a portion of it?
3. Will you display the values or the index into the list?
4. If you display the values, how do you handle values that are complex objects?

**Note:** The display choices may affect the API of your linked list.


### Group member responsibility

For each part, each member should take responsibility for exploring one aspect of the implementation. For instance one group member could explore a singly linked list of Integers with a Stack API, while another group member could explore a circular linked list of Strings with a scrolling scoreboard API. All group members should be involved with some functional and some performance testing. For instance, one group member could be testing find using a sorted singly linked list vs testing find using a sorted doubly linked list, and they could also be testing the that the Stack push/pop API works as expected, while another group member could be testing whether the speed of insertion changes depending on the size of the list and also checking that the grow/collide api works as expected. It's okay if only one type of display is created (text or graphical), but each group member should contribute to the a part of the display.

### Submission

All code produced, including testing code, during the exploration should be submitted to the group GitHub repositories. Each java file should be in a package with the last name of the group member responsible for that file. Test files can be in separate test packages if desired, but those packages should also have the last name of the person responsible for it included in the package name. In addition, a report should be submitted that describes the exploration process, what your final code does, how it was tested, and what performance you found with your implementation.

In addition each student needs to submit a self evaluation narrative about their own learning and a group evaluation narrative that discusses group responsibilities and performance. These will be submitted individually to a D2L assignment.
