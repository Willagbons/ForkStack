import logo from "../assets/forkstack_logo.png"

export default function Footer() {
	return (
		<footer className='flex flex-col items-center justify-center gap-8 bg-gray-800 text-white p-4 px-48'>
			<div className='flex justify-between w-full gap-8'>
				<div>
					<div className='flex gap-2'>
						<img src={logo} style={{ width: "24px" }} />
						<h3>ForkStack</h3>
					</div>
					<p className='text-sm text-gray-400'>University of Manitoba, 2026</p>
				</div>
				<div className='flex flex-col text-right'>
					<p className='font-semibold'>Group 13 - Section A01</p>
					<p className='text-sm text-gray-400'>
						Hayyan Haider - Will Agbonselobho - Amir Mohammadi
					</p>
				</div>
			</div>
			<p>&copy; 2026 ForkStack. All rights reserved.</p>
		</footer>
	)
}
