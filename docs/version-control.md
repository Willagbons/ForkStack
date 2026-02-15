Starting after Iteration 1 release, our team will follow the workflow below for all new work. Iteration 1 did not consistently use a branching strategy, but going forward this is the standard.

# Branching

We will maintain two long-lived branches:

- `main` → Stable release branch (for iteration releases only)
- `develop` → Active integration branch

There should be no direct commits to `main` or `develop`. All changes must go through a Merge Request, unless you are simply adding a document or editing the README.md.

All work must branch off of `develop`.

We will use the following naming conventions for branches:

- **Developer task branches:**  
  `developer-task/<name>`

- **Feature branches:**  
  `feature/<name>`

Names should be kept short and be descriptive. Use kebab-case if needed.

# Merge Requests

Each MR must include the following:

- Brief summary of what was added/changed
- Any important technical details (new classes, refactors, etc.)
- Link to associated **User Story issue**
-  Link to associated **Developer Task issue**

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

When merging, check off `squash commits` and `delete source branch`.