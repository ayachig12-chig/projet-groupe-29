
import { useState } from 'react'
import './App.css'

function App() {
  const [texte, setTexte] = useState('')
  const [resultat, setResultat] = useState('')
  const [ton, setTon] = useState('formel')
  const [langue, setLangue] = useState('en')
  const [loading, setLoading] = useState(false)
  const [copie, setCopie] = useState(false)

  const appelerBackend = async (endpoint, body) => {
    setLoading(true)
    setResultat('')
    setCopie(false)
    try {
      const res = await fetch(`http://localhost:8080/api/text/${endpoint}`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(body)
      })
      const data = await res.json()
      setResultat(data.result.trim())
    } catch (e) {
      setResultat("Erreur : Backend ne répond pas. Vérifie que Spring Boot est lancé sur 8080.")
    }
    setLoading(false)
  }

  const corriger = () => {
    if (!texte.trim()) return
    appelerBackend('correct', { text: texte })
  }

  const reformuler = () => {
    if (!texte.trim()) return
    appelerBackend('rewrite', { text: texte, tone: ton })
  }

  const traduire = () => {
    if (!texte.trim()) return
    appelerBackend('translate', { text: texte, targetLang: langue })
  }

  const copierTexte = () => {
    navigator.clipboard.writeText(resultat)
    setCopie(true)
    setTimeout(() => setCopie(false), 2000)
  }

  const effacer = () => {
    setTexte('')
    setResultat('')
  }

  return (
    <div className="page">
      <div className="glow glow-1"></div>
      <div className="glow glow-2"></div>
      <div className="container">
        <header className="header">
          <div className="badge">✨ IA LOCALE • SPRING BOOT + OLLAMA • GRATUIT</div>
          <h1>Correcteur <span>Intelligent</span></h1>
          <p>Corrige, reformule et traduis tes textes en 1 clic avec l'IA.</p>
        </header>
        <div className="card">
          <div className="card-top">
            <label>Ton texte</label>
            <span className="count">{texte.length} caractères</span>
          </div>
          <textarea
            value={texte}
            onChange={(e) => setTexte(e.target.value)}
            placeholder="Écris ton texte ici... Ex : salu cv comment tuvas"
            rows={6}
          />
          <div className="options">
            <div className="field">
              <label>Ton de reformulation</label>
              <select value={ton} onChange={(e) => setTon(e.target.value)}>
                <option value="formel">🎩 Formel</option>
                <option value="simple">💬 Simple</option>
                <option value="professionnel">💼 Professionnel</option>
                <option value="marketing">🚀 Marketing</option>
                <option value="amical">😊 Amical</option>
              </select>
            </div>
            <div className="field">
              <label>Traduire vers</label>
              <select value={langue} onChange={(e) => setLangue(e.target.value)}>
                <option value="fr">🇫🇷 Français</option>
                <option value="en">🇬🇧 Anglais</option>
                <option value="ar">🇲🇦 Arabe</option>
              </select>
            </div>
          </div>
          <div className="buttons">
            <button onClick={corriger} className="btn btn-blue">✓ Corriger</button>
            <button onClick={reformuler} className="btn btn-purple">✦ Reformuler</button>
            <button onClick={traduire} className="btn btn-green">🌍 Traduire</button>
            <button onClick={effacer} className="btn btn-ghost">🗑 Effacer</button>
          </div>
          {loading && (
            <div className="loading">
              <div className="spinner"></div>
              <p>L'IA réfléchit... Patiente quelques secondes</p>
            </div>
          )}
          {resultat && !loading && (
            <div className="result">
              <div className="result-header">
                <h3>✨ Résultat</h3>
                <button onClick={copierTexte} className="btn-copy">
                  {copie ? '✅ Copié !' : '📋 Copier'}
                </button>
              </div>
              <p>{resultat}</p>
            </div>
          )}
        </div>
        <p className="footer">Groupe 29 ❤️</p>
      </div>
    </div>
  )
}
export default App