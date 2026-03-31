import Header from "./Header"
import Footer from "./Footer"
import { Outlet } from "react-router-dom"

export default function MainLayout() {
	return (
		<div>
			<Header />
			<main className='flex-1 py-8 px-48'>
				<Outlet />
			</main>
			<Footer />
		</div>
	)
}
