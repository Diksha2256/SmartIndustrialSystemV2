import { useEffect, useState } from 'react'
import { api } from '../api/client'

export default function Dashboard({ onLogout }) {
  const [summary, setSummary] = useState(null)
  const [error, setError] = useState('')

  useEffect(() => {
    api('/dashboard')
      .then(setSummary)
      .catch((err) => (err.status === 401 ? onLogout() : setError(err.message)))
  }, [onLogout])

  return (
    <main className="min-h-screen bg-slate-100 p-6">
      <header className="mb-6 flex items-center justify-between">
        <h1 className="text-2xl font-bold text-slate-800">Dashboard</h1>
        <button onClick={onLogout} className="rounded bg-slate-800 px-4 py-2 text-white">Log out</button>
      </header>
      {error && <p className="text-red-600">{error}</p>}
      <div className="grid grid-cols-2 gap-4 md:grid-cols-5">
        {summary && Object.entries(summary).map(([name, value]) => (
          <div key={name} className="rounded-xl bg-white p-4 shadow">
            <p className="text-sm capitalize text-slate-500">{name.replace(/([A-Z])/g, ' $1')}</p>
            <p className="text-3xl font-bold text-slate-800">{value}</p>
          </div>
        ))}
      </div>
    </main>
  )
}