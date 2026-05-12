import { useNavigate } from 'react-router-dom'

export default function Home() {
  const navigate = useNavigate()
  const username = localStorage.getItem('username')

  const handleLogout = () => {
    localStorage.removeItem('token')
    localStorage.removeItem('username')
    navigate('/login')
  }

  return (
    <div className="home-container">
      <div className="home-card">
        <h1>Hoş geldin, {username}!</h1>
        <p>Başarıyla giriş yaptınız.</p>
        <button className="logout-btn" onClick={handleLogout}>
          Çıkış Yap
        </button>
      </div>
    </div>
  )
}
