# CSC 240 - Text Processing Project (A Red Record, by Ida B. Wells)

[![Points badge](../../blob/badges/.github/badges/points.svg)](../../actions)


## Table of Contents

- [Purpose](#purpose)
- [Schedule](#schedule)
- [Task](#task)
- [Stage 1 Planning](#stage-1-planning) - Week 1-3
- [Stage 2 Plan Critique and Revision](#stage-2-plan-critique-and-revision) - Week 3
- [Stage 3 Implementation](#stage-3-implementation) Weeks 4-8
- Supplementary information
   - [Exploring the Data](#exploring-the-data)
   - [Visualization Methods](#visualization-methods)
- [Submission](#submission)

## Purpose


Many programming tasks require processing text from increasingly large data sources. This project is meant to exercise the design and programming tasks required to successfully complete any similar project that you choose to take on. In this project, you will produce at least one of each of the exemplars of our learning and program outcomes for this course. These exemplars must be applied for the purpose of text processing, since this is the focus of the project.

1. [Plan program solutions using pseudo-code](#stage-1-planning)
2. Write program solutions using Java
3. Document code with appropriate explanatory information
4. Analyze problem situations
5. Use mathematical models to develop solutions
6. Develop algorithmic solutions
7. Implement and test problem solutions

## Schedule

1. Week 1 - Read Text processing Project
2. Week 2 - [Submit](#submission) First Draft of Proposal ([Stage 1 Planning](#stage-1-planning)), Begin critiquing colleagues proposals ([Stage 2](#stage-2-plan-critique-and-revision)).
3. **Week 3** - [Submit](#submission) Second Draft of Proposal ([Stage 2](#stage-2-plan-critique-and-revision)) continue critiques, Final Draft of Proposal
4. Week 4 - Begin [Implementation](#stage-3-implementation) based on proposal.
5. Week 5 - Continue work on [Implementation](#stage-3-implementation)
6. Week 6 - Continue work on [Implementation](#stage-3-implementation)
7. **Week 7** - Complete [Implementation](#stage-3-implementation)
8. Week 8 - [Submit](#submission)  [Implementation](#stage-3-implementation)

## Task

### Introduction

> The investigative journalist and activist Ida B. Wells, later Wells-Barnett, spearheaded the anti-lynching movement in the United States. Expanding on
> her groundbreaking exposé Southern Horrors: Lynch Law in All Its Phases (1892), A Red Record used mainstream white newspapers to document a resurgence
> of white mob violence, finding that ­more than 10,000 African Americans had been killed by lynching in the South between 1864 and 1894. Wells compiled
> statistics on alleged offenses and the geographic distribution and extent of lynching, and tied whites’ increased brutality and violence to their fear
> of African Americans’ increased political power. Her conclusion exhorts anti-lynching advocates to “[t]ell the world the facts,” for “When the
> Christian world knows the alarming growth and extent of outlawry in our land, some means will be found to stop it.”

Source: [New York Public Library](https://www.nypl.org/events/exhibitions/galleries/beginnings/item/3548)
  
You will write a program to read the [A Red Record, by Ida B. Wells](RedRecordIdaBWells.txt), and then process the 2 chapters on Lynching statistics.

The data set is mostly structured as prose, however there are sections that have a specific format to describe individual statistics separated by semicolons. Specifically, there are 2 chapters that have data in the following format:

```
LYNCH-LAW STATISTICS


From the record published in the _Chicago Tribune_, January 1, 1894, the
following computation of lynching statistics is made referring only to the
colored victims of Lynch Law during the year 1893:

ARSON

Sept. 15, Paul Hill, Carrollton, Ala.; Sept. 15, Paul Archer, Carrollton,
Ala.; Sept. 15, William Archer, Carrollton, Ala.; Sept. 15, Emma Fair,
Carrollton, Ala.


SUSPECTED ROBBERY

Dec. 23, unknown negro, Fannin, Miss.


ASSAULT

Dec. 25, Calvin Thomas, near Brainbridge, Ga.


ATTEMPTED ASSAULT

Dec. 28, Tillman Green, Columbia, La.

```
Once the two chapters are processed, you should have statistics for 1892, 1893, and 1894. Some of the paragraphs have summary statistics based on crime or state, while others specify each individual crime that led to the lynching.
Your solution should create classes that can handle each type of data.

Your finished program should be able to read in the file to create the classes. Then they should have a set of methods for querying the statistics and getting results either printed or returned as a value. Finally they should have methods to save the cleaned data into a format that is easier to process such as a set of CSV files with each of the summaries, and a set of csv files with the individual lynching data sorted by date and location (alphabetized state, then city).




## Stage 1 Planning

First, based on the [Task Description](#task) above, create a list of requirements for your program. Next, for each requirement, describe specifically what the code will do for that requirement. Include UML for classes that will be needed. Include pseudocode and/or an algorithm description when it would clarify the requirement. 
Questions that you may want to answer (answers should be included in your plan):

1. How do you plan to read the .txt file and process the individual different lines of useful data? (Describe how you will separate the useful data from the formatting as well as ignoring the text that is prose.)
2. Which parts of the data you are reading are already in summary statistic form?
3. Which parts are details that need to be summarized for comparison?
4. How do you plan to save the extracted features and summaries?
4. How do you plan to display the extracted features and the summaries?
5. How will you confirm that your program has read in all of the correct data and none of the extraneous data?
   

Once you have a plan of requirements and how to code them, make a plan of how to test that each requirement is met. For a first step, one test per requirement is sufficient.

Finally, create a tentative schedule for the first draft and completion of each requirement.

While writing up your plan, think about how you'll be fulfilling the other six exemplars of the learning outcomes for this course.

## Stage 2 Plan critique and revision

Once your plan is submitted read the other plans from your group, write down comments, and discuss one plan at a time with your group. You should then revise your plan based on the discussion provided by your group. It's okay to use ideas from a plan from a group member, just make sure to give them credit for the ideas. Also, implementation of the code will need to be your own. 

## Stage 3 Implementation

Once your plan is in place, you'll be spending the first half of the semester completing your implementation based on your schedule. 

During the implementation phase, you may want to explore additional functionality in your project. It is ok to share implementation modules with your classmates, however the implementations should be self contained. Integrating the module should not involve changing any code to the module. Instead, if the module is not working to a specification, then notify the author of the module, let them know your test results, and ask them to provide a working module.

Any implementation that you didn't write should be documented as such, and the project should not rely on the implementation. That is, it should be supplemental to your program. The requirements in your plan should still be met without it.

To demonstrate that your program works, you will implement testing code based on your testing plan.  Your program will need to read the input file and create at least 2 output files per Year: the summaries by crime and the summaries by state. In addition you should have the testing program test the API to your classes by making sure that specific values are correct while the code is still running. The testing program should also read the files that are produced to make sure that they have the right summary values as well.

## Exploring the data

This project is meant to create an end to end data analysis system. However, most of the time a person views the data along the way. I suggest you start by looking at the data, and coming up with a description of the format of the important lines that need to be processed.

In addition, you may want to consider reading the parts that aren't tabulated to see if you have any ideas for including the extra context around the statistics.

## Visualization methods

One way to extend this project would be to add some visualization of the data beyond showing the text cleaned up in a CSV. One way to do this would to show it as interactive tables in a GUI. Another way could be to display it on a map by using the city names and getting the latitude and longitude of the cities as a way to display the statistics on an image.

## Submission

You will have one submission area, your *D2L Group Locker*, for your project plan that will be shared with your group. All Planning documents and critiques will be put there. When you submit your plan, create a folder with the word Plan followed by your name such as Plan-DrCooper, and then place your plan file as a .pdf file or a markdown file(.md) if you know markdown. ***When submitting critiques, they should be in the same folder as the plan that they are critiquing***. 

You will have a submission area for your project implementation, that will be where you put your work. This should include your *finalized plan*, the **program**, the ***testing programs***, and a *self assessment narrative write-up* describing **how much of your plan you completed**, your *prediction methods*, the *program accuracy*, and ***which learning exemplars you completed*** and *how they are shown in your project*.
