import { Routes, Route } from "react-router-dom"
import Home from "./pages/Home"
import About from "./pages/About"
import MainLayout from "./common/MainLayout"

export default function App() {
	return (
		<Routes>
			<Route element={<MainLayout />}>
				<Route path='/' element={<Home />} />
				<Route path='/about' element={<About />} />
			</Route>
		</Routes>
	)
}
