import { useState, useEffect, useRef } from 'react';
import { useLocation } from 'react-router';
import Button from '../ReusableComponents/Buttons';
import InputField from '../ReusableComponents/Forms';
import AlertModal from '../ReusableComponents/AlertModal';
import './Pages.css';

function MilestonePage() {
  const location = useLocation();
  const initialChild = location.state?.childName || '';
  const formRef = useRef(null);

  const [selectedChild, setSelectedChild] = useState(initialChild);
  const [title, setTitle] = useState('');
  const [date, setDate] = useState('');
  const [description, setDescription] = useState('');
  const [photo, setPhoto] = useState('');
  const [editMilestoneId, setEditMilestoneId] = useState(null);
  const [milestones, setMilestones] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [modalConfig, setModalConfig] = useState({ isOpen: false, message: '' });

  // 1. Fetch milestones from Spring Boot
  useEffect(() => {
    if (!selectedChild) return;

    let isMounted = true;

    const fetchMilestones = async () => {
      setLoading(true);
      setError('');

      try {
        const response = await fetch(
            `http://localhost:8081/api/milestones/child/${encodeURIComponent(selectedChild)}`
        );

        if (!response.ok) {
          throw new Error('Unable to fetch milestones');
        }

        const data = await response.json();
        if (isMounted) {
          setMilestones(data);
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

    fetchMilestones();

    return () => {
      isMounted = false;
    };
  }, [selectedChild]);

  const resetForm = () => {
    setTitle('');
    setDate('');
    setDescription('');
    setPhoto('');
    setEditMilestoneId(null);
    if (formRef.current) {
      formRef.current.reset();
    }
  };

  const handleChildSelect = (childName) => {
    setSelectedChild(childName);
    resetForm();
  };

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

  // 3. Create (POST) or Update (PUT) milestone in MySQL through Spring Boot
  const saveMilestone = async (e) => {
    e.preventDefault();

    if (!selectedChild) {
      setModalConfig({ isOpen: true, message: 'Please select a child!' });
      return;
    }

    if (!title.trim() || !date || !description.trim()) {
      setModalConfig({ isOpen: true, message: 'Please fill all required fields!' });
      return;
    }

    const milestonePayload = {
      childName: selectedChild,
      title: title.trim(),
      milestoneDate: date,
      description: description.trim(),
      photoUrl: photo,
    };

    try {
      if (editMilestoneId) {
        const response = await fetch(
            `http://localhost:8081/api/milestones/${editMilestoneId}`,
            {
              method: 'PUT',
              headers: { 'Content-Type': 'application/json' },
              body: JSON.stringify(milestonePayload),
            }
        );

        if (!response.ok) {
          throw new Error('Failed to update milestone');
        }

        const updatedMilestone = await response.json();

        setMilestones((prevMilestones) =>
            prevMilestones.map((item) =>
                item.id === editMilestoneId ? updatedMilestone : item
            )
        );

        resetForm();
        setModalConfig({ isOpen: true, message: 'Milestone updated successfully!' });
      } else {
        const response = await fetch('http://localhost:8081/api/milestones', {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(milestonePayload),
        });

        if (!response.ok) {
          throw new Error('Failed to save milestone');
        }

        const savedMilestone = await response.json();

        setMilestones((prevMilestones) => [savedMilestone, ...prevMilestones]);

        resetForm();
        setModalConfig({ isOpen: true, message: 'Milestone saved successfully!' });
      }
    } catch (err) {
      console.error(err);
      setModalConfig({ isOpen: true, message: err.message });
    }
  };

  // 4. Delete milestone from MySQL
  const deleteMilestone = async (id) => {
    try {
      const response = await fetch(`http://localhost:8081/api/milestones/${id}`, {
        method: 'DELETE',
      });

      if (!response.ok) {
        throw new Error('Failed to delete milestone');
      }

      setMilestones((prevMilestones) =>
          prevMilestones.filter((milestone) => milestone.id !== id)
      );

      if (editMilestoneId === id) {
        resetForm();
      }
    } catch (err) {
      console.error(err);
      setModalConfig({ isOpen: true, message: err.message });
    }
  };

  // 5. Populate form fields for editing
  const startEditMilestone = (milestone) => {
    setEditMilestoneId(milestone.id);
    setTitle(milestone.title || '');
    setDate(milestone.milestoneDate || '');
    setDescription(milestone.description || '');
    setPhoto(milestone.photoUrl || '');
    if (formRef.current) {
      formRef.current.reset();
    }
    window.scrollTo({ top: 0, behavior: 'smooth' });
  };

  return (
      <div className="milestone-data">
        <h1>Milestones:</h1>

        <label>Select:</label>
        <Button
            className={selectedChild === 'Duggu' ? 'active' : ''}
            onClick={() => handleChildSelect('Duggu')}
        >
          Duggu
        </Button>
        <Button
            className={selectedChild === 'Mikku' ? 'active' : ''}
            onClick={() => handleChildSelect('Mikku')}
        >
          Mikku
        </Button>

        <br /><br />

        <form ref={formRef} onSubmit={saveMilestone}>
          <div className="milestone-form">
            <h2>{editMilestoneId ? 'Edit Milestone' : 'New Milestone'}</h2>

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
                label="Description:"
                type="textarea"
                value={description}
                onChange={(e) => setDescription(e.target.value)}
                rows="10"
                columns="10"
                maxLength="500"
            />
            <br /><br />

            <div>
              <InputField
                  label="Upload Photo:"
                  type="file"
                  accept="image/*"
                  onChange={handlePhotoChange}
              />
              {photo && (
                  <div>
                    <p>Preview:</p>
                    <img
                        src={photo}
                        alt="Preview"
                        style={{ maxWidth: '100px', maxHeight: '100px' }}
                    />
                  </div>
              )}
            </div>

            <br /><br />
            <button type="submit">
              {editMilestoneId ? 'Update Milestone' : 'Save Milestone'}
            </button>
            {editMilestoneId && (
                <button type="button" onClick={resetForm}>
                  Cancel
                </button>
            )}
          </div>
        </form>

        <br /><br />

        {/* Reusable AlertModal for validation and success messages */}
        <AlertModal
            isOpen={modalConfig.isOpen}
            message={modalConfig.message}
            onClose={() => setModalConfig({ isOpen: false, message: '' })}
        />

        <h2>Milestones of {selectedChild}</h2>

        {loading && <p>Loading milestones...</p>}
        {error && <p>{error}</p>}

        {!loading && !error && milestones.length === 0 && (
            <p>No milestones of {selectedChild} to display.</p>
        )}

        <div className="milestone-card">
          {milestones.map((milestone) => (
              <div key={milestone.id}>
                {milestone.photoUrl && (
                    <img
                        src={milestone.photoUrl}
                        alt={milestone.title}
                        style={{
                          maxWidth: '200px',
                          maxHeight: '200px',
                          objectFit: 'cover',
                        }}
                    />
                )}
                <br /><br />
                <h3>{milestone.title}</h3>
                <h4>{milestone.milestoneDate}</h4>
                <p>{milestone.description}</p>
                <button type="button" onClick={() => startEditMilestone(milestone)}>
                  Edit Milestone
                </button>
                <button type="button" onClick={() => deleteMilestone(milestone.id)}>
                  Delete Milestone
                </button>
              </div>
          ))}
        </div>
      </div>
  );
}

export default MilestonePage;

