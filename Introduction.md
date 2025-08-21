# Automation Framework
- We organize automation project files/folders in a structured manner.
- We group similar types of files in a package, like testing files in testing package , utilities files in utility package.
- The key purpose for the above is easy maintenance(easy addition of new test cases , without impacting the existing test cases) and reusability(avoid duplication), and readibility.

# Types of Automation Frameworks
- Built in : eg: testng , junit, cucumber , robot etc.
- Customized(User defined) : modular framework , data driven , keyword driven, hybrid driven etc. These frameworks will be using the built in frameworks + some modifications.

# Phases/Stages of Developement of Automation framework.
- 1. Analysing the Application Under Test.
	- Number of Pages
	- What are all elements / how / type
	- What to automate / what we cannot automate from the application point of view.
	
- 2. Choose test cases for Automation : Before starting the automation all the manual test case should be ready.
	- Sanity test cases - Priroity1 (the basic functionality test cases)
	
	- Data Driven Test Cases / Retests : Priority 2
	- Regression test Cases - Priority 3
	- Any Other Test Cases : Priority4 can be skipped


- What is 100% Automation : Say there are 100 testcases 90 Automatable , 10 cannot be automatable. For 100% automation 90 automable test cases should get automated.So if you are considering entire application to be automated as 100% then that is not possible.

-3. Design and Developement of Framework: 

- 4. Execution : local,remotely

- 5. Maintenance

#  Testing URL
- https://tutorialsninja.com/demo/


# Logging:
- recording all the events in the form of text.

# Log Levels:
- ALL < Trace < Debug < Info < Warn < Error < Fatal < Off
- ie say if we keep log level as the warn we will get as: warn error fatal off.

# Appenders:
- where to generate logs(console/file)

# Loggers
- what types of log generate(ALL < Trace < Debug < Info < Warn < Error < Fatal < Off)

# 

