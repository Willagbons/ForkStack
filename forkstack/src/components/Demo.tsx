export default function Demo() {
	return (
		<div className='flex flex-col bg-gray-800 rounded-2xl p-4 text-white gap-2'>
			<h2 className='text-sm font-semibold border border-gray-600 text-gray-300 px-3 py-1 rounded-full w-fit tracking-widest uppercase'>
				Demo
			</h2>
			<iframe
				src='https://www.youtube.com/embed/PLACEHOLDER'
				className='w-full rounded-2xl'
				height={500}
				allowFullScreen
			/>
		</div>
	)
}
