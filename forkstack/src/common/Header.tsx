import { Link } from "react-router-dom"

export default function Header() {
	return (
		<header className='flex justify-between items-center bg-primary px-48 py-4 text-white'>
			<h2>ForkStack</h2>
			<nav>
				<Link to='/' className='text-white hover:text-gray-300 mx-2'>
					Home
				</Link>
				<Link to='/development' className='text-white hover:text-gray-300 mx-2'>
					Development
				</Link>
			</nav>
		</header>
	)
}
