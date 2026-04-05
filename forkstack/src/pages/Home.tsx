import Demo from "../components/Demo"
import Features from "../components/Features"
import Hero from "../components/Hero"
import Overview from "../components/Overview"
import Team from "../components/Team"

export default function Home() {
	return (
		<div className='flex flex-col gap-4'>
			<Hero />
			<Overview />
			<Features />
			<Demo />
			<Team />
		</div>
	)
}
