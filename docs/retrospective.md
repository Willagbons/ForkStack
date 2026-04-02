## Iteration 3 Final Retrospective

### Weakness from Previous Iteration

One meaningful weakness from Iteration 2 was that users did not have a way to upload images for their recipes. The app always displayed a placeholder image.
From a user perspective, this was frustrating because recipes are naturally visual, and not being able to attach an image made the app feel less engaging. From a technical perspective, it also showed that our feature was not fully implemented across all layers of the system. Even though we had some support for images in the code, it was not properly connected to the UI or persisted in a reliable way.

## Corrective Actions Taken

To fix this, we implemented a complete image upload flow across the presentation, business, and persistence layers.

First, we improved the UI by adding a clear “choose image” button in the recipe form. We also made sure that once a user selects an image, it is previewed immediately. This gives users instant feedback and makes the interaction feel smooth and intuitive.

Next, we updated the business layer so that image data is treated as part of a recipe’s core information. We added support for storing an image URI when creating or updating a recipe, and ensured this data flows correctly through the system.

We then updated the persistence layer so that image paths are saved in the database and loaded correctly when recipes are retrieved. This makes sure that images persist even after the app is closed and reopened.

Finally, we made sure that all screens display the correct image. If a recipe has an uploaded image, it is shown. If not, the placeholder image is still used as a fallback.

## Measurable Evidence of Improvement

- Users can now upload images when creating or editing a recipe, and the image appears immediately in the form.
- Uploaded images persist after restarting the app, showing that the data is correctly saved and retrieved from the database.
- All recipe screens consistently display the correct image or a placeholder when no image is provided.
- Integration tests now verify that image paths are properly stored and retrieved through SQLite.
- End-to-End tests confirm that the full image upload flow works as expected from the user’s perspective.


## Velocity Chart
We measured our velocity using total hours worked per iteration. Overall, the chart shows that we did a pretty good job managing and delegating tasks across all three iterations, with time spent remaining relatively consistent and close to our estimates in Iterations 1 and 2. In Iteration 3, however, we had to reduced our workload after realizing that some planned features were outside the scope of the course. We moved these items to a “Future” iteration. As a result, the total hours spent in Iteration 3 were lower than in previous iterations.
![Velocity Graph](velocity-graph.png)