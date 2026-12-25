import { useCallback, useState } from 'react'
import Login from './pages/Login'
import Dashboard from './pages/Dashboard'

export default function App() {
  const [loggedIn, setLoggedIn] = useState(() => !!sessionStorage.getItem('token'))

  const logout = useCallback(() => {
    sessionStorage.removeItem('token')
    setLoggedIn(false)
  }, [])

  return loggedIn
    ? <Dashboard onLogout={logout} />
    : <Login onLogin={() => setLoggedIn(true)} />
}