import { useState, useEffect } from 'react';
import { useLocation } from 'react-router';
import Button from '../ReusableComponents/Buttons';
import InputField from '../ReusableComponents/Forms';
import './Pages.css';

function MemoryPage() {
    const location = useLocation();
    const initialChild = location.state?.childName || '';
    const [selectedChild, setSelectedChild] = useState(initialChild);
    const [title, setTitle] = useState('');
    const [date, setDate] = useState('');
    const [description, setDescription] = useState('');
    const [photo, setPhoto] = useState('');
    const [memories, setMemories] = useState([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState('');
    const [modalConfig, setModalConfig] = useState({ isOpen: false, message: ''});

     // 1. Fetch memories from Spring Boot
  useEffect(() => {
    if (!selectedChild) return;
    let isMounted = true;
    const fetchMemories = async () => {
      setLoading(true);
      setError('');
      try {
          const response = await fetch(`http://localhost:8081/api/memories/child/${encodeURIComponent(selectedChild)}`);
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


  // 2. Handle photo selection and preview

    const handlePhotoChange = (e) => {
        const file = e.target.files[0];
        if (!file) return;
        const reader = new FileReader();
        reader.onload = () => {
            setPhoto(reader.result);
        };
        reader.readAsDataURL(file);
    };


    // 3. Add memory to MySQL through Spring Boot

    const addMemory = async (e) => {
        e.preventDefault();
        if (!selectedChild) {
            setModalConfig({isOpen: true, message: 'Please select a child!'});
            return;
        }

        if (!title.trim() || !date || !description.trim()) {
            setModalConfig({isOpen: true, message: 'Please fill all required fields!'});
            return;
        }

        const newMemory = {
            childName: selectedChild,
            title: title.trim(),
            memoryDate: date,
            description: description.trim(),
            photoUrl: photo
        };

        try {
            const response = await fetch('http://localhost:8081/api/memories',
                {
                    method: 'POST',
                    headers: {'Content-Type': 'application/json'},
                    body: JSON.stringify(newMemory)
                });

            if (!response.ok) {
                throw new Error('Failed to save memory');
            }

            const savedMemory = await response.json();

            // Add the saved memory to the screen

            setMemories(prevMemories => [savedMemory, ...prevMemories]);

            setTitle('');
            setDate('');
            setDescription('');
            setPhoto('');
            e.target.reset();
            setModalConfig({isOpen: true, message: 'Memory saved successfully!'});

        } catch (error) {
            console.error(error);
            setModalConfig({isOpen: true, message: error.message});
        }
    };


    // 4. Delete memory from MySQL

    const deleteMemory = async (id) => {
        try {
            const response = await fetch(`http://localhost:8081/api/memories/${id}`,
                {
                    method: 'DELETE'
                });

            if (!response.ok) {
                throw new Error('Failed to delete memory');
            }

            setMemories(prevMemories => prevMemories.filter(memory => memory.id !== id));

        } catch (error) {
            console.error(error);
            setModalConfig({isOpen: true, message: error.message});
        }
    };

    return (

        <div className="memories-data">

            <h1>Memories:</h1>

            <label>Select:</label>

            <Button className={selectedChild === 'Duggu' ? 'active' : ''} onClick={() => setSelectedChild('Duggu')}>
                Duggu
            </Button>

            <Button className={selectedChild === 'Mikku' ? 'active' : ''} onClick={() => setSelectedChild('Mikku')}>
                Mikku
            </Button>

            <br /><br />

            <form onSubmit={addMemory}>

                <div className="memories-form">

                    <InputField label="Title:" value={title} onChange={(e) => setTitle(e.target.value)}/>

                    <br /><br />

                    <InputField label="Date:" type="date" value={date} onChange={(e) => setDate(e.target.value)}/>

                    <br /><br />

                    <InputField label="Description:" type="textarea" value={description} onChange={(e) => setDescription(e.target.value)} rows="10" columns="10" maxLength="500"/>

                    <br /><br />

                    <div>

                        <InputField label="Upload Photo:" type="file" onChange={handlePhotoChange}/>

                        {photo && (
                            <div>
                                <p>Preview:</p>
                                <img src={photo} alt="Preview" style={{maxWidth: '100px', maxHeight: '100px'}}/>
                            </div>
                        )}

                    </div>

                    <br /><br />

                    <button type="submit">Save Memory</button>

                </div>

            </form>

            <br /><br />

            {/* Validation and success messages */}

            {modalConfig.isOpen && (
                <div className="modal"><p>{modalConfig.message}</p>
                    <button onClick={() => setModalConfig({isOpen: false, message: ''})}>
                        OK
                    </button>
                </div>

            )}

            <h2>Memories of {selectedChild}</h2>
            {loading && <p>Loading memories...</p>}
            {error && <p>{error}</p>}
            {!loading && !error && memories.length === 0 && (

                <p>No memories of {selectedChild} to display.</p>

            )}

            <div className="memories-card">

                {memories.map(memory => (

                    <div key={memory.id}>
                        {memory.photoUrl && (

                            <img src={memory.photoUrl} alt={memory.title} style={{maxWidth: '200px', maxHeight: '200px', objectFit: 'cover'}}/>
                        )}

                        <br /><br />

                        <h3>{memory.title}</h3>
                        <h4>{memory.memoryDate}</h4>
                        <p>{memory.description}</p>

                        <button onClick={() => deleteMemory(memory.id)}>Delete Memory</button>
                    </div>
                ))}
            </div>
        </div>
    );
}

export default MemoryPage;


