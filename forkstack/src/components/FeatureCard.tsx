type FeatureProps = {
	title: string
	description: string
	src: string
}

export default function FeatureCard({ title, description, src }: FeatureProps) {
	return (
		<div className='flex flex-col bg-gray-700 rounded-xl p-4 text-white gap-2'>
			<img src={src} alt={title} className='w-full h-auto rounded-lg' />
			<h4>{title}</h4>
			<p>{description}</p>
		</div>
	)
}
