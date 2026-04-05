import FeatureCard from "./FeatureCard"

export default function Features() {
	return (
		<div className='flex flex-col bg-gray-800 rounded-2xl p-4 text-white gap-2'>
			<h3>Features</h3>
			<div className='grid grid-cols-3 gap-4'>
				<FeatureCard
					title='Manual CRUD'
					description='Create, view, edit, and delete recipes with full ingredient and step management.'
					src='/images/manual-crud.jpg'
				/>
				<FeatureCard
					title='Serving Calculation'
					description='Scale ingredient quantities up or down by adjusting the serving count.'
					src='/images/serving-calculation.jpg'
				/>
				<FeatureCard
					title='Sorting'
					description='Sort your recipe collection by attributes like cooking time and calorie count.'
					src='/images/sorting.jpg'
				/>
				<FeatureCard
					title='Filtering'
					description='Filter recipes by dietary categories to quickly find what fits your needs.'
					src='/images/filtering.jpg'
				/>
				<FeatureCard
					title='Tags'
					description='Organize recipes with tags like vegetarian, vegan, keto, gluten-free, dessert, and more.'
					src='/images/tags.jpg'
				/>
				<FeatureCard
					title='Built-in Timer'
					description='A cooking timer built into the app so you never need to switch away mid-recipe.'
					src='/images/timer.jpg'
				/>
				<FeatureCard
					title='Difficulty Estimation'
					description='Recipes are automatically scored for difficulty based on their complexity.'
					src='/images/difficulty.jpg'
				/>
				<FeatureCard
					title='Recipe Duplication'
					description='Duplicate any recipe to create variations without starting from scratch.'
					src='/images/duplication.jpg'
				/>
				<FeatureCard
					title='AI Assistance'
					description='Generate recipes from a prompt or get nutritional breakdowns using an on-device AI model.'
					src='/images/ai.jpg'
				/>
			</div>
		</div>
	)
}
