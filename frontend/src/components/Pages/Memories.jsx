import { useState, useEffect, useRef } from 'react';
import { useLocation } from 'react-router';
import Button from '../ReusableComponents/Buttons';
import InputField from '../ReusableComponents/Forms';
import AlertModal from '../ReusableComponents/AlertModal';
import './Pages.css';

function MemoryPage() {
    const location = useLocation();
    const initialChild = location.state?.childName || '';
    const fileInputRef = useRef(null);

    const [selectedChild, setSelectedChild] = useState(initialChild);
    const [title, setTitle] = useState('');
    const [date, setDate] = useState('');
    const [description, setDescription] = useState('');
    const [photo, setPhoto] = useState('');
    const [memories, setMemories] = useState([]);
    const [editingId, setEditingId] = useState(null);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState('');
    const [modalConfig, setModalConfig] = useState({ isOpen: false, message: '' });

    // 1. Fetch memories from Spring Boot
    useEffect(() => {
        if (!selectedChild) return;

        let isMounted = true;

        const fetchMemories = async () => {
            setLoading(true);
            setError('');
            try {
                const response = await fetch(
                    `http://localhost:8081/api/memories/child/${encodeURIComponent(selectedChild)}`
                );

                if (!response.ok) {
                    throw new Error('Unable to fetch memories');
                }

                const data = await response.json();
                if (isMounted) {
                    setMemories(data);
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

        fetchMemories();

        return () => {
            isMounted = false;
        };
    }, [selectedChild]);

    // 2. Handle photo selection
    const handlePhotoChange = (e) => {
        const file = e.target.files[0];
        if (!file) return;

        const reader = new FileReader();
        reader.onload = () => {
            setPhoto(reader.result);
        };
        reader.readAsDataURL(file);
    };

    // Populate form when clicking Edit
    const handleEditClick = (memory) => {
        setEditingId(memory.id);
        setTitle(memory.title);
        setDate(memory.memoryDate);
        setDescription(memory.description);
        setPhoto(memory.photoUrl || '');
        if (fileInputRef.current) fileInputRef.current.value = '';
        window.scrollTo({ top: 0, behavior: 'smooth' });
    };

    // 3. Add or Update memory in MySQL through Spring Boot
    const handleSubmit = async (e) => {
        e.preventDefault();

        if (!selectedChild) {
            setModalConfig({ isOpen: true, message: 'Please select a child!' });
            return;
        }

        if (!title.trim() || !date || !description.trim()) {
            setModalConfig({ isOpen: true, message: 'Please fill all required fields!' });
            return;
        }

        if (!photo) {
            setModalConfig({
                isOpen: true,
                message: 'Please upload a photo!',
            });
            return;
        }

        const memoryPayload = {
            childName: selectedChild,
            title: title.trim(),
            memoryDate: date,
            description: description.trim(),
            photoUrl: photo,
        };

        try {
            if (editingId) {
                // UPDATE existing memory
                const response = await fetch(
                    `http://localhost:8081/api/memories/${editingId}`,
                    {
                        method: 'PUT',
                        headers: {
                            'Content-Type': 'application/json',
                        },
                        body: JSON.stringify(memoryPayload),
                    }
                );

                if (!response.ok) {
                    throw new Error('Failed to update memory');
                }

                const updatedMemory = await response.json();
                setMemories((prevMemories) =>
                    prevMemories.map((memory) =>
                        memory.id === editingId ? updatedMemory : memory
                    )
                );

                setEditingId(null);
                setTitle('');
                setDate('');
                setDescription('');
                setPhoto('');
                if (fileInputRef.current) fileInputRef.current.value = '';
                setModalConfig({ isOpen: true, message: 'Memory updated successfully!' });
            } else {
                // ADD new memory
                const response = await fetch('http://localhost:8081/api/memories', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/json',
                    },
                    body: JSON.stringify(memoryPayload),
                });

                if (!response.ok) {
                    throw new Error('Failed to save memory');
                }

                const savedMemory = await response.json();
                setMemories((prevMemories) => [savedMemory, ...prevMemories]);

                setTitle('');
                setDate('');
                setDescription('');
                setPhoto('');
                if (fileInputRef.current) fileInputRef.current.value = '';
                setModalConfig({ isOpen: true, message: 'Memory saved successfully!' });
            }
        } catch (error) {
            console.error(error);
            setModalConfig({ isOpen: true, message: error.message });
        }
    };

    // 4. Delete memory from MySQL
    const deleteMemory = async (id) => {
        try {
            const response = await fetch(`http://localhost:8081/api/memories/${id}`, {
                method: 'DELETE',
            });

            if (!response.ok) {
                throw new Error('Failed to delete memory');
            }

            setMemories((prevMemories) =>
                prevMemories.filter((memory) => memory.id !== id)
            );

            if (editingId === id) {
                setEditingId(null);
                setTitle('');
                setDate('');
                setDescription('');
                setPhoto('');
                if (fileInputRef.current) fileInputRef.current.value = '';
            }
        } catch (error) {
            console.error(error);
            setModalConfig({ isOpen: true, message: error.message });
        }
    };

    return (
        <div className="memories-data">
            <h1>Memories:</h1>
            <label>Select:</label>
            <Button
                className={selectedChild === 'Duggu' ? 'active' : ''}
                onClick={() => setSelectedChild('Duggu')}
            >
                Duggu
            </Button>
            <Button
                className={selectedChild === 'Mikku' ? 'active' : ''}
                onClick={() => setSelectedChild('Mikku')}
            >
                Mikku
            </Button>
            <br />
            <br />

            <form onSubmit={handleSubmit}>
                <div className="memories-form">
                    <InputField
                        label="Title:"
                        value={title}
                        onChange={(e) => setTitle(e.target.value)}
                    />
                    <br />
                    <br />

                    <InputField
                        label="Date:"
                        type="date"
                        value={date}
                        onChange={(e) => setDate(e.target.value)}
                    />
                    <br />
                    <br />

                    <InputField
                        label="Description:"
                        type="textarea"
                        value={description}
                        onChange={(e) => setDescription(e.target.value)}
                        rows="10"
                        columns="10"
                        maxLength="500"
                    />
                    <br />
                    <br />

                    <div>
                        <InputField
                            ref={fileInputRef}
                            label="Upload Photo:"
                            type="file"
                            accept="image/*"
                            onChange={handlePhotoChange}
                        />
                        {photo && (
                            <div>
                                <p>Photo Preview:</p>
                                <img
                                    src={photo}
                                    alt="Preview"
                                    style={{ maxWidth: '100px', maxHeight: '100px' }}
                                />
                            </div>
                        )}
                    </div>
                    <br />
                    <br />

                    <button type="submit">
                        {editingId ? 'Update Memory' : 'Save Memory'}
                    </button>
                </div>
            </form>

            <br />
            <br />

            {/* Reusable AlertModal for validation and success messages */}
            <AlertModal
                isOpen={modalConfig.isOpen}
                message={modalConfig.message}
                onClose={() => setModalConfig({ isOpen: false, message: '' })}
            />

            <h2>Memories of {selectedChild}</h2>
            {loading && <p>Loading memories...</p>}
            {error && <p>{error}</p>}
            {!loading && !error && memories.length === 0 && (
                <p>No memories of {selectedChild} to display.</p>
            )}

            <div className="memories-card">
                {memories.map((memory) => (
                    <div key={memory.id}>
                        {memory.photoUrl && (
                            <img
                                src={memory.photoUrl}
                                alt={memory.title}
                                style={{
                                    maxWidth: '200px',
                                    maxHeight: '200px',
                                    objectFit: 'cover',
                                }}
                            />
                        )}
                        <br />
                        <br />
                        <h3>{memory.title}</h3>
                        <h4>{memory.memoryDate}</h4>
                        <p>{memory.description}</p>
                        <div className="card-actions">
                            <button
                                type="button"
                                className="edit-btn"
                                onClick={() => handleEditClick(memory)}
                            >
                                Edit Memory
                            </button>
                            <button
                                type="button"
                                className="delete-btn"
                                onClick={() => deleteMemory(memory.id)}
                            >
                                Delete Memory
                            </button>
                        </div>
                    </div>
                ))}
            </div>
        </div>
    );
}

export default MemoryPage;
