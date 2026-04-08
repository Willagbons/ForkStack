import demo from "../assets/forkstackdemo.mp4"

export default function Demo() {
	return (
		<div className='flex flex-col bg-gray-800 rounded-2xl p-4 text-white gap-2 h-full'>
			<h2 className='text-sm font-semibold border border-gray-600 text-gray-300 px-3 py-1 rounded-full w-fit tracking-widest uppercase'>
				Demo
			</h2>
			<div className='flex-1 bg-black rounded-2xl flex items-center justify-center py-4'>
				<video controls className='rounded-2xl h-96'>
					<source src={demo} type='video/mp4' />
					Your browser does not support the video tag.
				</video>
			</div>
		</div>
	)
}
