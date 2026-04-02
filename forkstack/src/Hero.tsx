export default function Hero() {
	return (
		<div
			className='flex justify-center items-center text-center min-h-96'
			style={{
				backgroundImage: `url('https://placehold.co/1920x1080')`,
				backgroundSize: "cover",
				backgroundPosition: "center",
				borderRadius: "1rem",
			}}
		>
			<div>
				<h2 className='text-6xl'>ForkStack</h2>
				<h3 className='text-3xl'>Recipe Collection App</h3>
			</div>
		</div>
	)
}
