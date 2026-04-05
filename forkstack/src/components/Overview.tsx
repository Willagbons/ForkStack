export default function Overview() {
	return (
		<div className='flex flex-col bg-gray-800 rounded-2xl p-4 text-white gap-2'>
			<h2 className='text-sm font-semibold border border-gray-600 text-gray-300 px-3 py-1 rounded-full w-fit tracking-widest uppercase'>
				Overview
			</h2>
			<div className='flex flex-col px-2 pt-2 gap-2'>
				<p>
					<strong>Vision</strong> ForkStack is a personal recipe management app that replaces
					informal methods like handwritten notes, screenshots, and bookmarked pages with a
					centralized, intelligent solution. Users can create and manage their own private recipe
					collections, with tools for organization, meal planning, and active cooking support.
				</p>
				<p>
					<strong>Intended Users</strong> ForkStack is built for home cooks, students, and anyone
					who meal preps. If you've ever lost a recipe in a camera roll or spent ten minutes digging
					through browser bookmarks to find something you've made before, ForkStack is for you.
				</p>
			</div>
		</div>
	)
}
