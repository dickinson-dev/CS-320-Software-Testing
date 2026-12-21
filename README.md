# CS-320: Software Testing, Automation, and Quality Assurance

**Matthew Dickinson | Southern New Hampshire University**

## Project Overview

This repository contains selected coursework from CS-320.
Throughout this course, I developed Java services and used
JUnit 5 to test their functionality against specific software
requirements.

## Portfolio Artifacts

### Project One: Contact Service

- Contact.java
- ContactService.java
- ContactTest.java
- ContactServiceTest.java

### Project Two: Summary and Reflections Report

This report explains my testing approach, testing results,
software quality practices, and areas for future improvement.

## Testing Results

Across the Contact, Task, and Appointment services:

- Testing framework: JUnit 5
- Tests passed: 48 of 48
- Errors: 0
- Failures: 0
- Overall instruction coverage: 89.6%
- Required coverage: 80%

## Course Reflection

### How can I ensure that my code, program, or software is functional and secure?

I approach testing by looking at what the program should do
and what could go wrong. During this course, I used JUnit to
test valid inputs, invalid inputs, and boundary conditions.
For example, I tested whether the Contact class rejected
phone numbers containing letters, even when they met the
required character length.

I also learned that high code coverage does not automatically
mean a program is free of defects. The quality of the tests
and their assertions matters. Moving forward, I would combine
unit testing with integration testing, code reviews, and
security testing to identify problems before releasing software.

### How do I interpret user needs and incorporate them into a program?

I start by breaking the requirements down into individual
behaviors that I can implement and test. For the Contact
Service, this meant identifying which fields were required,
which values could be updated, and what restrictions applied
to each field.

Writing tests based on those requirements helped me verify
that the program behaved as expected rather than relying on
my own assumptions. This approach also makes it easier to
identify missing requirements and potential problems early
in development.

### How do I approach designing software?

I prefer to break a program into smaller components with
specific responsibilities. In Project One, I separated the
data models from the services responsible for managing
records. This made it easier to develop, test, and troubleshoot
each component independently.

One improvement I identified was how the Contact Service
handles updates. If an invalid phone number is provided after
other fields have already changed, the contact could be left
partially updated. In future projects, I would consider these
situations earlier in the design process and write tests to
verify that failed operations preserve existing data.

This course reinforced the importance of considering software
quality throughout development rather than treating testing
as the final step.
