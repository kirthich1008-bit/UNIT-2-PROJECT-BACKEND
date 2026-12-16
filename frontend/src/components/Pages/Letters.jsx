import { useState, useEffect } from 'react';
import { useLocation } from 'react-router';
import Button from '../ReusableComponents/Buttons';
import InputField from '../ReusableComponents/Forms';
import AlertModal from '../ReusableComponents/AlertModal';
import './Pages.css';

function LetterPage() {
  const location = useLocation();
  const initialChild = location.state?.childName || '';

  const [selectedChild, setSelectedChild] = useState(initialChild);
  const [title, setTitle] = useState('');
  const [date, setDate] = useState('');
  const [details, setDetails] = useState('');
  const [editLetter, setEditLetter] = useState(null);
  const [letters, setLetters] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  // Modal state for validation and success alerts
  const [modalConfig, setModalConfig] = useState({ isOpen: false, message: '' });

  // 1. Fetch letters for the selected child from Spring Boot
  useEffect(() => {
    if (!selectedChild) return;

    let isMounted = true;

    const fetchLetters = async () => {
      setLoading(true);
      setError('');

      try {
        const response = await fetch(
            `http://localhost:8081/api/letters/child/${encodeURIComponent(selectedChild)}`
        );

        if (!response.ok) {
          throw new Error('Unable to fetch letters');
        }

        const data = await response.json();

        if (isMounted) {
          setLetters(data);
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

    fetchLetters();

    return () => {
      isMounted = false;
    };
  }, [selectedChild]);

  const resetForm = () => {
    setTitle('');
    setDate('');
    setDetails('');
    setEditLetter(null);
  };

  const handleChildChange = (childName) => {
    setSelectedChild(childName);
    setLetters([]);
    resetForm();
  };

  // 2. Add or update letter in MySQL through Spring Boot
  const addLetter = async (e) => {
    e.preventDefault();

    if (!selectedChild) {
      setModalConfig({ isOpen: true, message: 'Please select a child!' });
      return;
    }

    if (!title.trim() || !date || !details.trim()) {
      setModalConfig({ isOpen: true, message: 'Please fill all required fields!' });
      return;
    }

    const letterPayload = {
      childName: selectedChild,
      title: title.trim(),
      letterDate: date,
      details: details.trim(),
    };

    try {
      if (editLetter) {
        const response = await fetch(
            `http://localhost:8081/api/letters/${editLetter}`,
            {
              method: 'PUT',
              headers: { 'Content-Type': 'application/json' },
              body: JSON.stringify(letterPayload),
            }
        );

        if (!response.ok) {
          throw new Error('Failed to update letter');
        }

        const updatedLetter = await response.json();
        setLetters((prevLetters) =>
            prevLetters.map((item) =>
                item.id === editLetter ? updatedLetter : item
            )
        );
        resetForm();
        setModalConfig({ isOpen: true, message: 'Letter updated successfully!' });
      } else {
        const response = await fetch('http://localhost:8081/api/letters', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(letterPayload),
        });

        if (!response.ok) {
          throw new Error('Failed to save letter');
        }

        const savedLetter = await response.json();
        setLetters((prevLetters) => [savedLetter, ...prevLetters]);
        resetForm();
        setModalConfig({ isOpen: true, message: 'Letter saved successfully!' });
      }
    } catch (err) {
      console.error(err);
      setModalConfig({ isOpen: true, message: err.message });
    }
  };

  // 3. Delete letter from MySQL
  const deleteLetter = async (id) => {
    try {
      const response = await fetch(`http://localhost:8081/api/letters/${id}`, {
        method: 'DELETE',
      });

      if (!response.ok) {
        throw new Error('Failed to delete letter');
      }

      setLetters((prevLetters) => prevLetters.filter((item) => item.id !== id));

      if (editLetter === id) {
        resetForm();
      }
    } catch (err) {
      console.error(err);
      setModalConfig({ isOpen: true, message: err.message });
    }
  };

  // 4. Populate form fields for editing
  const edit = (id) => {
    const letterToEdit = letters.find((item) => item.id === id);
    if (!letterToEdit) return;

    setEditLetter(id);
    setTitle(letterToEdit.title);
    setDate(letterToEdit.letterDate);
    setDetails(letterToEdit.details);
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  return (
      <div className="letters-data">
        <h1>Letters:</h1>

        <label>Select: </label>
        <Button
            type="button"
            className={selectedChild === 'Duggu' ? 'active' : ''}
            onClick={() => handleChildChange('Duggu')}
        >
          Duggu
        </Button>
        <Button
            type="button"
            className={selectedChild === 'Mikku' ? 'active' : ''}
            onClick={() => handleChildChange('Mikku')}
        >
          Mikku
        </Button>

        <br /><br />

        <form onSubmit={addLetter}>
          <div className="letters-form">
            <h2>{editLetter ? 'Edit Letter' : 'New Letter'}</h2>

            <InputField
                label="Title:"
                value={title}
                onChange={(e) => setTitle(e.target.value)}
            />
            <br /><br />

            <InputField
                label="Date:"
                type="date"
                value={date}
                onChange={(e) => setDate(e.target.value)}
            />
            <br /><br />

            <InputField
                label="Letter:"
                type="textarea"
                value={details}
                onChange={(e) => setDetails(e.target.value)}
                rows="10"
                columns="10"
                maxLength="800"
            />
            <br /><br />

            <Button type="submit">
              {editLetter ? 'Update Letter' : 'Save Letter'}
            </Button>
            {editLetter && (
                <Button type="button" onClick={resetForm}>
                  Cancel
                </Button>
            )}
          </div>
        </form>

        {/* Reusable AlertModal for validation and status alerts */}
        <AlertModal
            isOpen={modalConfig.isOpen}
            message={modalConfig.message}
            onClose={() => setModalConfig({ isOpen: false, message: '' })}
        />

        <br /><br />

        <h2>{selectedChild ? `Letters for ${selectedChild}` : 'Letters'}</h2>

        {loading && <p>Loading letters...</p>}
        {error && <p>{error}</p>}

        {!loading && !error && (!selectedChild || letters.length === 0) ? (
            <p>
              {selectedChild
                  ? `No letters for ${selectedChild} to Display.`
                  : 'Please select a child to view letters.'}
            </p>
        ) : (
            <div className="letters-grid">
              {letters.map((item) => (
                  <div key={item.id} className="letter-card">
                    <h3>{item.title}</h3>
                    <h4>{item.letterDate}</h4>
                    <p>{item.details}</p>
                    <Button type="button" onClick={() => deleteLetter(item.id)}>
                      Delete Letter
                    </Button>
                    <Button type="button" onClick={() => edit(item.id)}>
                      Edit Letter
                    </Button>
                  </div>
              ))}
            </div>
        )}
      </div>
  );
}

export default LetterPage;