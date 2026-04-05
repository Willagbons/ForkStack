export default function Demo() {
	return (
		<div className='flex flex-col bg-gray-800 rounded-2xl p-4 text-white gap-2'>
			<h3 className='bg-gray-700 rounded-full px-4 py-1 w-fit'>Demo</h3>
			<iframe
				src='https://www.youtube.com/embed/PLACEHOLDER'
				className='w-full rounded-2xl'
				height={500}
				allowFullScreen
			/>
		</div>
	)
}
