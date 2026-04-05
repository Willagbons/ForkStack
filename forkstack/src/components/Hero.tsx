import eggs from "../assets/recipe_eggs.jpg"

export default function Hero() {
	return (
		<div
			className='relative flex justify-center items-center text-center min-h-72 overflow-hidden'
			style={{ borderRadius: "1rem" }}
		>
			<div
				style={{
					backgroundImage: `url(${eggs})`,
					backgroundSize: "cover",
					backgroundPosition: "center",
					filter: "blur(3px) brightness(0.7)",
					transform: "scale(1.05)",
				}}
				className='absolute inset-0'
			/>

			<div className='relative text-white'>
				<h1>ForkStack</h1>
				<h3 style={{ letterSpacing: "3px" }}>RECIPE COLLECTION APP</h3>
			</div>
		</div>
	)
}
