import { Routes, Route } from 'react-router';
import { useState, useEffect } from 'react';
import Header from './components/Layout/Header';
import HomePage from './components/Pages/Home';
import AboutPage from './components/Pages/About';
import ProfilePage from './components/Pages/ChildrenProfile';
import MemoryPage from './components/Pages/Memories';
import MilestonePage from './components/Pages/Milestones';
import GalleryPage from './components/Pages/Gallery';
import PhotoComparison from './components/Pages/PhotoComparison.jsx';
import LettersPage from './components/Pages/Letters';
import Footer from './components/Layout/Footer';
import './App.css';

function App() {
    const [childName, setChildName] = useState('Duggu');
    const [memories, setMemories] = useState([]);

    useEffect(() => {
        fetch(`http://localhost:8081/api/memories/child/${encodeURIComponent(childName)}`)
            .then((res) => {
                if (!res.ok) throw new Error('Failed to fetch memories');
                return res.json();
            })
            .then((data) => setMemories(data))
            .catch((err) => console.error(err));
    }, [childName]);

    return (
        <>
            <Header />
            <main>
                <Routes>
                    <Route path="/" element={<HomePage />} />
                    <Route path="/about" element={<AboutPage />} />
                    <Route path="/childrenprofile" element={<ProfilePage />} />
                    <Route path="/memories" element={<MemoryPage />} />
                    <Route path="/milestones" element={<MilestonePage />} />
                    <Route path="/gallery" element={<GalleryPage />} />
                    <Route path="/photocomparison" element={
                                                          <div>
                                                             <div className="child-selector">
                                                                 <button className={childName === 'Duggu' ? 'active' : ''}
                                                                         onClick={() => setChildName('Duggu')}>
                                                                     Duggu
                                                                 </button>
                                                                 <button
                                                                     className={childName === 'Mikku' ? 'active' : ''}
                                                                     onClick={() => setChildName('Mikku')}>
                                                                     Mikku
                                                                 </button>
                                                             </div>

                                                             <PhotoComparison memories={memories} />

                                                         </div>
                                                     }/>

                    <Route path="/letters" element={<LettersPage />} />
                </Routes>
            </main>
            <Footer />
        </>
    );
}

export default App;




