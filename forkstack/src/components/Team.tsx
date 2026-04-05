export default function Team() {
	return (
		<div className='flex flex-col gap-2 bg-gray-800 rounded-2xl p-4 text-white'>
			<h2 className='text-sm font-semibold border border-gray-600 text-gray-300 px-3 py-1 rounded-full w-fit tracking-widest uppercase'>
				Team
			</h2>
			<table className='table-auto bg-gray-700 w-full rounded-2xl overflow-hidden'>
				<thead>
					<tr>
						<th className='border border-gray-800 px-4 py-2 text-white'>Name</th>
						<th className='border border-gray-800 px-4 py-2 text-white'>Role</th>
						<th className='border border-gray-800 px-4 py-2 text-white'>Skills Gained</th>
					</tr>
				</thead>
				<tbody>
					<tr>
						<td className='border border-gray-800 px-4 py-2 text-white'>Will</td>
						<td className='border border-gray-800 px-4 py-2 text-white'>Technical Lead</td>
						<td className='border border-gray-800 px-4 py-2 text-white'>
							Testing and QA, Android development, agile project management, version control
						</td>
					</tr>
					<tr>
						<td className='border border-gray-800 px-4 py-2 text-white'>Amir</td>
						<td className='border border-gray-800 px-4 py-2 text-white'>Project Coordinator</td>
						<td className='border border-gray-800 px-4 py-2 text-white'>
							E2E testing, SQL query building, version control, Android development, refactoring
							toward modular design
						</td>
					</tr>
					<tr>
						<td className='border border-gray-800 px-4 py-2 text-white'>Hayyan</td>
						<td className='border border-gray-800 px-4 py-2 text-white'>Quality Checker</td>
						<td className='border border-gray-800 px-4 py-2 text-white'>
							Unit testing, git in a team setting, time management, feature planning, understanding
							how user stories translate to implementation
						</td>
					</tr>
				</tbody>
			</table>
		</div>
	)
}
