export default function Development() {
	return (
		<div className='space-y-6'>
			<h2 className='text-3xl font-bold'>Development Reflection</h2>

			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>Overview</h3>
				<p>
					ForkStack is a recipe collection app built to make managing a personal cookbook simple and
					offline. The core idea from Iteration 0 was to give users a clean way to store, organize,
					and browse recipes with features like tagging, filtering, sorting, and difficulty
					estimation. Most of that vision made it into the final product. CRUD operations,
					duplication, tag filtering, sorting by time and calories, and difficulty estimation all
					work as intended. The one feature that did not land was AI integration.
				</p>
			</section>

			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>AI Integration</h3>
				<p>
					The AI plan went through a few versions. Early on the goal was to hook into an external
					API or run a local LLM on-device using llama.cpp. Both options were eventually dropped. An
					external API breaks the offline requirement the app was designed around, and a local LLM
					would have meant requiring the grader to install an NDK and download a model before even
					running the app. Rather than ship nothing, we built a rule-based difficulty estimator that
					scores each recipe based on the number of steps, ingredients, and total time. It is not
					machine learning but it works consistently and fits the offline constraint. The lesson
					there was that a simpler solution that actually ships is better than an ambitious one that
					creates dependency problems.
				</p>
			</section>

			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>Retrospective Improvements</h3>
				<p>
					The retrospective after Iteration 2 pushed us to address things we had been putting off.
					Unit testing coverage was low, there were code smells we had noticed but not dealt with,
					and the presentation layer had grown too large and was reaching into the persistence layer
					in ways it should not have been. We addressed all three of these at the start of the
					iteration rather than at the end, which made the rest of development cleaner. Having fewer
					tangled dependencies between layers meant changes in one area stopped breaking things in
					another. The improvement was real and the evidence is straightforward: fewer bugs caused
					by cross-layer side effects and tests that could actually run in isolation without setting
					up the full app.
				</p>
			</section>

			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>Project Organization</h3>
				<p>
					Task organization also improved after the retrospective. We shifted toward using more
					developer tasks on the issue board rather than relying on user stories to track day-to-day
					progress. Issues started getting comments and updates as work moved forward instead of
					just being opened and closed. Time tracking became more consistent as the iteration went
					on. None of this changed what we were building but it made it easier to know where things
					stood at any given point.
				</p>
			</section>

			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>Teamwork</h3>
				<p>
					Work was split based on what each person was strongest at. Amir handled the database
					layer, Will took on testing, and Hayyan handled the frontend. This worked well for
					productivity but it also meant each person had less visibility into the other parts of the
					codebase. That said, each one of us helped each other become better engineers throughout
					the course and we are happy with each other's performances. The scrums happened
					informally, usually after class when everyone was already together. The bigger challenge
					was that each team member has different coding habits and a different sense of what done
					means. Aligning on that took longer than the technical work in some cases.
				</p>
			</section>

			<section className='space-y-3'>
				<h3 className='text-xl font-semibold'>Overall</h3>
				<p>
					The project is close to what we planned. The architecture held up, the features work, and
					the codebase is in better shape now than it was after Iteration 2. The gap between the
					vision and the result is almost entirely the AI feature, and given the constraints we ran
					into, cutting scope there was the right call.
				</p>
			</section>
		</div>
	)
}
