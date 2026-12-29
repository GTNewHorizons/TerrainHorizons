# About the project
Terrain Horizons is a terrain generator generator, meaning it is used to define terrain generators based on a standardized framework.
The goal is to create a highly flexible API where it is easy to modify and expand terrain generators. Many tedious and repititive tasks get
eliminated by allowing different projects to use the same terrain generator and the same terrain preset system, preventing
reinventions of the wheel. See the Wiki for more technical information.

# Contribution rules
## Correctly organizing contributions
Features should be done on branches dedicated to them to prevent developers from colliding into each other with their code changes.
**The main branch may only be modified in the form of pull requests.** Pull requests must be reviewed before merging to prevent
accidental API breaking changes and ensure the new features and fixes are meeting expectations of reliability and functionality.

## Feature documentation
The code should get class and method documentation alongside comments in the methods to make complex logic easier to figure out.
The architecture of new features should be documented on the Wiki. Pages related to affected features need to be adjusted whenever
existing information becomes outdated.

## LLM and agent usage
LLMs and agents may only be used as assistants to offer suggestions for hard to solve problems or in case some API
functionality is hard to find. You must understand the generated code and be able to explain what it does.
Reckless usage leading to random changes getting scattered all over the project is **unacceptable**.
The act of "vibecoding" (using AI to write code without being able to write code yourself or being
unable to inspect and fix it on your own) is **absolutely not allowed under any circumstance**.
**Using AI to irresponsibly force spaghetti code into existence will get you excluded from the project**.

## Asset contributions
Assets **must** be handcrafted. The usage of generative AI for this purpose is **completely forbidden**.
Generated assets not only contain many artistic flaws, they are also often very unethically sourced.
