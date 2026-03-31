# Version Control

Starting after Iteration 1 release, our team will follow the workflow below for all new work. Iteration 1 did not consistently use a branching strategy, but going forward this is the standard.

### Commits

Commits need to follow a standard as follows:

- All commits in some feature branch **must** look like this:
  - Feature: Message e.g. User Auth: Implement login functionality
  
- All commits in some developer task branch **must** look like this:
  - Developer Task: Message e.g. Login: Create login method
  
- Bug fixes should include a `Bug fix` prefix.
  - User Auth: Bug fix - App crashes after login
  
- Commits must be short-lived.
- All commit messages must be in present tense.
- Commits with multiple updates must include all updates in the message separated by `+`. This should be avoided and used only when necessary.
  - Feature: Update 1 + Update 2 + Update 3

### Issues

Issues need to be specific and detailed. Having an issue like: "Add more information to the Recipe model", must include specifics like so:

- Add timestamps
  - createdAt (LocalDateTime)
  - updatedAt (LocalDateTime)
  - lastViewedAt (LocalDateTime)
- InstructionStep
  - description (String)
- TimedInstructionStep extends InstructionStep
  - seconds (int)

etc.

### Branching

We will maintain two long-lived branches:

- `main` → Stable release branch (for iteration releases only)
- `develop` → Active integration branch

There should be no direct commits to `main` or `develop`, except documentation updates. All changes must go through a Merge Request, unless you are simply adding a document or editing the README.md.

All work must branch off of `develop`.

We will use the following naming conventions for branches:

- **Developer task branches:**  
  `developer-task/<name>`

- **Feature branches:**  
  `feature/<name>`

Names should be kept short and be descriptive. Use kebab-case if needed.

### Merge Requests

Each MR must include the following:

- Brief summary of what was added/changed
- Any important technical details (new classes, refactors, etc.)
- Link to associated **User Story**
- Link to associated **Developer Task**

In addition to this, test MUST pass before merge.

Before requesting approval:

1. Merge `develop` into your branch
2. Resolve any conflicts
3. Perform a final sanity check:
   - App builds successfully
   - Core functionality works
   - Unit tests pass

Only then request approval

In terms of approvals, since we are a small group of 3 members, you only need to get 1 approval for a merge to `develop`.

When merging, check off `squash commits` and `delete source branch` for developer task branches. Feature branches should only `squash commits`.