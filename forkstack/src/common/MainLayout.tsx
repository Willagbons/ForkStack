import Header from "./Header"
import Footer from "./Footer"
import { Outlet } from "react-router-dom"

export default function MainLayout() {
	return (
		<div className='flex flex-col min-h-screen'>
			<Header />
			<main className='grow py-8 px-48'>
				<Outlet />
			</main>
			<Footer />
		</div>
	)
}
