export default function Development() {
	return (
		<div className='space-y-6'>
			<h2 className='text-3xl font-bold'>Development Reflection</h2>
			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>What Went Well</h3>
				<p>
					The layered architecture held up. Keeping persistence, business logic, and presentation
					separate meant adding features in later iterations did not break things that already
					worked. Every planned feature outside of AI shipped and works.
				</p>
			</section>
			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>AI Integration</h3>
				<p>
					The AI plan went through a few versions. Early on the goal was to hook into an external
					API or run a local LLM on-device using llama.cpp. Both options were dropped. An external
					API breaks the offline requirement, and a local LLM would have meant requiring the grader
					to install an NDK and download a model before running the app. Rather than ship nothing,
					we built a rule-based difficulty estimator that scores each recipe based on the number of
					steps, ingredients, and total time. It is not machine learning but it works consistently
					and fits the constraint. A simpler solution that actually ships is better than one that
					creates dependency issues.
				</p>
			</section>

			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>Retrospective Improvements</h3>
				<p>
					Iteration 2 feedback covered three areas: code quality, layering violations, and UX. We
					addressed all of it at the start of Iteration 3. On the code side, duplicated column name
					strings in persistence were consolidated, a layering violation where persistence depended
					on the business layer was fixed, and RecipeManagerImpl was refactored to use dependency
					injection. Presentation layer strings were moved into a single XML resource file. On the
					UX side, back buttons were added to screens that were missing them, the profile icon was
					replaced with a clearer logout icon, the filtering UI was adjusted to be less confusing,
					and users can now upload images for their recipes. Fixing these early in the iteration
					rather than at the end kept the rest of development cleaner. Fewer tangled dependencies
					meant changes in one area stopped breaking things in another.
				</p>
			</section>

			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>Project Organization</h3>
				<p>
					Not a lot changed after Iteration 2 because we were already comfortable with how we had
					things set up. Features had user stories and developer tasks belonging to them. Each
					developer task had its own branch that merged into the feature branch (not a lot of this
					was necessary), which then merged into develop. This kept merge conflicts minimal and let
					each person work at their own pace without blocking anyone else. Time management improved
					because we agreed on a deadline ahead of the actual due date and knew what needed to be
					done by then. We aimed to finish a week early. That slipped by two days for personal
					reasons but the remaining time was spent cleaning up the codebase, fixing code smells and
					SOLID violations rather than rushing to finish features.
				</p>
			</section>

			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>Teamwork</h3>
				<p>
					Work was split based on what each person was strongest at. Amir handled the database
					layer, Will took on testing, and Hayyan handled the frontend. This worked well for
					productivity but meant each person had less visibility into the rest of the codebase.
					Scrums happened informally, usually after class. The bigger challenge was that different
					coding habits and different definitions of done took more time to align on than the
					technical work in some cases. These roles were not strict and there was crossover, which
					was not a bad thing since it allowed each of us to learn from each other and communicate
					better. Other things that don't belong in these categories were handled voluntarily, which
					worked well and meant we didn't have to spend time assigning work.
				</p>
			</section>
			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>Overall</h3>
				<p>
					The project is close to what we planned. The architecture held up, the features work, and
					the codebase is in better shape than it was after Iteration 2. The gap between the vision
					and the result is almost entirely the AI feature, and given the constraints we ran into,
					cutting scope there was the right call.
				</p>
			</section>
		</div>
	)
}
