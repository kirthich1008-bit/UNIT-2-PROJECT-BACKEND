import { useState, useEffect } from 'react';
import { useLocation } from 'react-router';
import './Pages.css';

function GalleryPage() {
  // For automatic selection of name when Gallery button is clicked in childrenProfiles Page under each child
  const location = useLocation();
  const initialChild = location.state?.childName || 'All';

  const [selectedChild, setSelectedChild] = useState(initialChild);
  const [filterType, setFilterType] = useState('All');
  const [galleryData, setGalleryData] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    let isMounted = true;

    const fetchGalleryData = async () => {
      setLoading(true);
      setError('');

      try {
        const [memoriesRes, milestonesRes] = await Promise.all([
          fetch('http://localhost:8081/api/memories'),
          fetch('http://localhost:8081/api/milestones'),
        ]);

        if (!memoriesRes.ok && memoriesRes.status !== 404) {
          throw new Error('Unable to fetch memories');
        }
        if (!milestonesRes.ok && milestonesRes.status !== 404) {
          throw new Error('Unable to fetch milestones');
        }

        const memoriesJson = memoriesRes.ok ? await memoriesRes.json() : [];
        const milestonesJson = milestonesRes.ok ? await milestonesRes.json() : [];


        const formattedMemories = (Array.isArray(memoriesJson) ? memoriesJson : []).map(
          (item) => ({
            id: item.id,
            childName: item.childName,
            type: 'Memories',
            title: item.title,
            date: item.memoryDate || item.date || '',
            description: item.description,
            photo: item.photoUrl || '',
          })
        );

        const formattedMilestones = (Array.isArray(milestonesJson) ? milestonesJson : []).map(
          (item) => ({
            id: item.id,
            childName: item.childName,
            type: 'Milestone',
            title: item.title,
            date: item.milestoneDate || item.date || '',
            description: item.description,
            photo: item.photoUrl || '',
          })
        );

        // Combine and sort newest first by date
        const combined = [...formattedMemories, ...formattedMilestones].sort(
          (a, b) => new Date(b.date) - new Date(a.date)
        );

        if (isMounted) {
          setGalleryData(combined);
        }
      } catch (err) {
        console.error(err);
        if (isMounted) {
          setError(err.message);
        }
      } finally {
        if (isMounted) {
          setLoading(false);
        }
      }
    };

    fetchGalleryData();

    return () => {
      isMounted = false;
    };
  }, []);

  // Filtering data according to child and type
  const filteredData = galleryData.filter((item) => {
    const child = selectedChild === 'All' || item.childName === selectedChild;
    const type = filterType === 'All' || item.type === filterType;
    return child && type;
  });

  // For mapping on buttons
  const Children = ['All', 'Duggu', 'Mikku'];
  const DataType = ['All', 'Milestone', 'Memories'];

  return (
    <div className="gallery-container">
      <h1>Children Gallery:</h1>

      {/* Child selection */}
      <div className="child-selection">
        <span>Child: </span>
        {Children.map((child) => (

          <button key={child} type="button" onClick={() => setSelectedChild(child)} className={`child-btn ${selectedChild === child ? 'active' : ''}`}>
            {child}
          </button>

        ))}
      </div>

      {/* Type Selection */}
      <div className="type-selection">
        <span>Type: </span>
        {DataType.map((type) => (

            <button key={`type-btn-${type}`} type="button" onClick={() => setFilterType(type)} className={`child-btn ${filterType === type ? 'active' : ''}`}>
            {type === 'All' ? 'All Types' : type}
            </button>

        ))}
      </div>

      {/* Loading & Error states */}
      {loading && <p>Loading gallery...</p>}
      {error && <p>{error}</p>}

      {/* All Data */}
      {!loading && !error && filteredData.length === 0 ? (
        <p>No memories or milestones to display.</p>
      ) : (
        <div className="gallery-grid">
          {filteredData.map((item) => (
            <div key={`${item.type}-${item.id}`} className="gallery-card">
              <strong>{item.childName}</strong> | <span>{item.type}</span>

              {item.photo && <img src={item.photo} alt={item.title} />}
              <h3>{item.title}</h3>
              <h4>{item.date}</h4>
              <p>{item.description}</p>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

export default GalleryPage;