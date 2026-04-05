import { Link } from "react-router-dom"
import logo from "../assets/forkstack_logo.png"

export default function Header() {
	return (
		<header className='flex justify-between items-center border-b-gray-200 border-b-2 px-48 py-4'>
			<div className='flex gap-4'>
				<img src={logo} style={{ width: 24 }} />
				<h3>ForkStack</h3>
			</div>
			<nav>
				<Link to='/' className='hover:text-gray-500 mx-2'>
					Home
				</Link>
				<Link to='/development' className='hover:text-gray-500 mx-2'>
					Development
				</Link>
			</nav>
		</header>
	)
}
