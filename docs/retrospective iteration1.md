# Retrospective

Here is a list of things that our team learned from the first iteration, and how we plan on changing our approach.

**1. Git is hard when there are multiple people working on one thing.**

We realized very quickly that merge conflicts are normal. Merge conflicts will happen, but there needs to be some way of using Git in a way we can minimize the amount of merge conflicts.

We plan on doing this by designing our developer tasks in a way they can be completed on separate branches instead of one feature branch.

In the first iteration, we all worked on feature branches, which ended up getting hectic and confusing very quickly. Using developer-task/some-task branches might make Git usage simpler in future iterations.

More version control information is available in [docs/version-control.md](docs/version-control.md)

**2. Commenting needs a structure to make code cleaner, readable, and understandable.**

All three of our members have their own commenting styles, which is why towards the end of the iteration, we included a [programming-standard.md](programming-standard.md) file to keep our code cohesive and readable for other teammates, since now we know what to expect with comments.

**3. Technical debt is scary.**

A lot of our code was initially done in a "Let's write code so the app works" way. This ended up costing us precious time, and towards the end of the iteration, there were too many code smells like long methods and SOLID principle violations like Single Responsibility Principle violations.

From the next iteration onwards, we plan on doing less, but doing it correctly. We do not want to leave technical debt to be fixed in the last week before submission, since it is impossible to do that while having other university courses, midterms, and time management issues because of jobs.