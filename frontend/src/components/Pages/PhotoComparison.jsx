import { useEffect, useMemo, useState } from 'react';
import './Pages.css';

function PhotoComparison({memories: propMemories, apiBaseUrl = 'http://localhost:8081'}) {
    const [fetchedMemories, setFetchedMemories] = useState([]);
    const [firstMonth, setFirstMonth] = useState('');
    const [secondMonth, setSecondMonth] = useState('');

    const memories = Array.isArray(propMemories) ? propMemories : fetchedMemories;

    useEffect(() => {
        if (Array.isArray(propMemories)) return;

        fetch(`${apiBaseUrl}/api/memories`)
            .then(res => {
                if (!res.ok) throw new Error(`HTTP ${res.status}`);
                return res.json();
            })
            .then(data => setFetchedMemories(Array.isArray(data) ? data : []))
            .catch(err => console.error('Error fetching memories:', err));
    }, [propMemories, apiBaseUrl]);

    const months = useMemo(() => {
        const availableMonths = memories
            .filter(memory => memory?.photoUrl && memory?.memoryDate)
            .map(memory => String(memory.memoryDate).substring(0, 7));

        return [...new Set(availableMonths)].sort().reverse();
    }, [memories]);

    const selectedFirstMonth = firstMonth || months[0] || '';
    const selectedSecondMonth = secondMonth || months[1] || months[0] || '';

    const getPhotos = (month) => {
        if (!month) return [];
        return memories.filter(memory =>
            memory?.photoUrl &&
            memory?.memoryDate &&
            String(memory.memoryDate).startsWith(month)
        );
    };

    const firstPhotos = getPhotos(selectedFirstMonth);
    const secondPhotos = getPhotos(selectedSecondMonth);

    const formatMonth = (month) => {
        if (!month) return 'Select month';
        const date = new Date(month + '-01T00:00:00');
        return Number.isNaN(date.getTime())
            ? month
            : date.toLocaleDateString('en-US', { month: 'long', year: 'numeric' });
    };

    const getPhotoUrl = (photoUrl) => {
        if (!photoUrl) return '';
        if (/^(https?:\/\/|data:)/i.test(photoUrl)) {
            return photoUrl;
        }
        try {
            return new URL(
                photoUrl.replace(/^\/+/, ''),
                apiBaseUrl.endsWith('/') ? apiBaseUrl : apiBaseUrl + '/'
            ).href;
        } catch {
            return photoUrl;
        }
    };

    const renderPhotos = (photos) => {
        if (photos.length === 0) {
            return <p>No photos available for this month.</p>;
        }

        return photos.map((memory, index) => (
            <div className="comparison-card" key={memory.id ?? index}>
                <img
                    src={getPhotoUrl(memory.photoUrl)}
                    alt={memory.title || 'Baby memory'}
                />
                <h4>{memory.title}</h4>
                <p>{String(memory.memoryDate).substring(0, 10)}</p>
            </div>
        ));
    };

    return (
        <div className="Photo-comparison">
            <h2>Monthly Photo Comparison</h2>
            <p>See how your little ones grow month by month!</p>

            <div className="photo-selectors">
                <div>
                    <label>First Month</label>

                    <select value={selectedFirstMonth} onChange={e => setFirstMonth(e.target.value)}>
                        {months.length === 0 && <option value="">No months available</option>}
                        {months.map(month => (
                            <option key={month} value={month}>
                                {formatMonth(month)}
                            </option>
                        ))}
                    </select>
                </div>

                <div>
                    <label>Second Month</label>
                    <select value={selectedSecondMonth} onChange={e => setSecondMonth(e.target.value)} >
                        {months.length === 0 && <option value="">No months available</option>}
                        {months.map(month => (
                            <option key={month} value={month}>
                                {formatMonth(month)}
                            </option>
                        ))}
                    </select>
                </div>
            </div>

            <div className="comparison-container">
                <div className="comparison-column">
                    <h3>{formatMonth(selectedFirstMonth)}</h3>
                    <div className="comparison-grid">
                        {renderPhotos(firstPhotos)}
                    </div>
                </div>

                <div className="comparison-column">
                    <h3>{formatMonth(selectedSecondMonth)}</h3>
                    <div className="comparison-grid">
                        {renderPhotos(secondPhotos)}
                    </div>
                </div>
            </div>
        </div>
    );
}

export default PhotoComparison;