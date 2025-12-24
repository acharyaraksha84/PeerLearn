USE peerlearn;

DELIMITER $$

CREATE TRIGGER trg_after_match_update
AFTER UPDATE ON MatchRequests
FOR EACH ROW
BEGIN
    -- 🔵 Case 1: Accepted (Notify both requester & receiver)
    IF NEW.status = 'Accepted' AND OLD.status <> 'Accepted' THEN
        INSERT INTO Notifications(student_id, message)
        VALUES 
            (NEW.requester_id, CONCAT('Your match request to student ', NEW.receiver_id, ' was accepted.')),
            (NEW.receiver_id, CONCAT('You accepted a match request from student ', NEW.requester_id, '.'));
    END IF;

    -- 🔴 Case 2: Declined (Notify only requester)
    IF NEW.status = 'Declined' AND OLD.status <> 'Declined' THEN
        INSERT INTO Notifications(student_id, message)
        VALUES 
            (NEW.requester_id, CONCAT('Your match request to student ', NEW.receiver_id, ' was declined.'));
    END IF;
END$$

DELIMITER ;
