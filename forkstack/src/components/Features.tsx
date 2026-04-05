import FeatureCard from "./FeatureCard"
import crud from "../assets/manual-crud.jpg"
import servings from "../assets/servings.jpg"
import sorting from "../assets/sorting.jpg"
import filtering from "../assets/filtering.jpg"
import tags from "../assets/tags.jpg"
import timer from "../assets/timer.jpg"
import difficulty from "../assets/difficulty.jpg"
import duplication from "../assets/duplication.jpg"

export default function Features() {
	return (
		<div className='flex flex-col bg-gray-800 rounded-2xl p-4 text-white gap-2'>
			<h2 className='text-sm font-semibold border border-gray-600 text-gray-300 px-3 py-1 rounded-full w-fit tracking-widest uppercase'>
				Features
			</h2>
			<div className='grid grid-cols-3 lg:grid-cols-4 2xl:grid-cols-5 gap-4'>
				<FeatureCard
					title='Manual CRUD'
					description='Create, view, edit, and delete recipes with full ingredient and step management.'
					src={crud}
				/>
				<FeatureCard
					title='Serving Calculation'
					description='Scale ingredient quantities up or down by adjusting the serving count.'
					src={servings}
				/>
				<FeatureCard
					title='Sorting'
					description='Sort your recipe collection by attributes like last viewed time and calorie count.'
					src={sorting}
				/>
				<FeatureCard
					title='Filtering'
					description='Filter recipes by tags and difficulty to quickly find what fits your needs.'
					src={filtering}
				/>
				<FeatureCard
					title='Tags'
					description='Organize recipes with tags like vegetarian, vegan, under 30 minutes, and more prebuilt tags.'
					src={tags}
				/>
				<FeatureCard
					title='Built-in Timer'
					description='A per-step cooking timer built into the app so you never need to switch away mid-recipe.'
					src={timer}
				/>
				<FeatureCard
					title='Difficulty Estimation'
					description='Recipes are automatically scored for difficulty based on their complexity.'
					src={difficulty}
				/>
				<FeatureCard
					title='Recipe Duplication'
					description='Duplicate any recipe to create variations without starting from scratch.'
					src={duplication}
				/>
			</div>
		</div>
	)
}
