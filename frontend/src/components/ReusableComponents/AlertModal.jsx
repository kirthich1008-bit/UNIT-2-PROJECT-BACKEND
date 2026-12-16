import Button from './Buttons';

function AlertModal({ isOpen, message, onClose }) {
    if (!isOpen) return null;

    return (
        <div className="modal">
            <p>{message}</p>
            <Button type="button" onClick={onClose}>OK</Button>
        </div>
    );
}
export default AlertModal;