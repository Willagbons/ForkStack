import { Routes, Route } from "react-router-dom"
import Home from "./pages/Home"
import Development from "./pages/Development"
import MainLayout from "./common/MainLayout"

export default function App() {
	return (
		<Routes>
			<Route element={<MainLayout />}>
				<Route path='/' element={<Home />} />
				<Route path='/development' element={<Development />} />
			</Route>
		</Routes>
	)
}
