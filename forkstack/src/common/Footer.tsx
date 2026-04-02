import logo from "../assets/forkstack_logo.png"

export default function Footer() {
	return (
		<footer className='flex justify-center gap-4 bg-gray-800 text-white p-4'>
			<div className='flex gap-4 max-h-6'>
				<img src={logo} />
				<p>&copy; 2026 ForkStack. All rights reserved.</p>
			</div>
			<div className='flex flex-col text-right'>
				<p className='font-bold'>Created by Group 13 Section A01</p>
				<p>Hayyan Haider</p>
				<p>Will Agbonselobho</p>
				<p>Amir Mohammadi</p>
			</div>
		</footer>
	)
}
