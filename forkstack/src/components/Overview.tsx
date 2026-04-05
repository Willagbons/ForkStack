export default function Overview() {
	return (
		<div className='flex flex-col bg-gray-800 rounded-2xl p-4 text-white gap-2'>
			<h3 className='bg-gray-700 rounded-full px-4 py-1 w-fit'>Overview</h3>
			<p>
				<strong>Vision</strong> ForkStack is a personal recipe management app that replaces informal
				methods like handwritten notes, screenshots, and bookmarked pages with a centralized,
				intelligent solution. Users can create and manage their own private recipe collections, with
				tools for organization, meal planning, and active cooking support.
			</p>
			<p>
				<strong>Intended Users</strong> ForkStack is built for home cooks, students, and anyone who
				meal preps. If you've ever lost a recipe in a camera roll or spent ten minutes digging
				through browser bookmarks to find something you've made before, ForkStack is for you.
			</p>
		</div>
	)
}
