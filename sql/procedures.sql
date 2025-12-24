USE peerlearn;

DELIMITER $$

CREATE PROCEDURE FindTopMatches(
  IN in_student_id INT,
  IN in_subject_id INT
)
BEGIN
  DECLARE r_sA INT DEFAULT NULL;
  DECLARE r_iA INT DEFAULT NULL;

  -- Fetch requester’s skill + interest
  SELECT skill_level, interest_level
  INTO r_sA, r_iA
  FROM SkillRatings
  WHERE student_id = in_student_id 
    AND subject_id = in_subject_id
  LIMIT 1;

  -- If requester has no skill record → return message
  IF r_sA IS NULL THEN
    SELECT 'Requester has no skill record for this subject.' AS message;
    LEAVE BEGIN;
  END IF;

  -- Get Top 3 matches
  SELECT 
      s.student_id AS candidate_id,
      s.name AS candidate_name,
      sr.skill_level AS candidate_skill,
      sr.interest_level AS candidate_interest,
      (
        0.7 * (GREATEST(0, sr.skill_level - r_sA) / 9.0) +
        0.3 * (1 - (ABS(r_iA - sr.interest_level) / 9.0))
      ) * 100 AS match_score
  FROM Students s
  JOIN SkillRatings sr ON sr.student_id = s.student_id
  WHERE s.student_id <> in_student_id
    AND sr.subject_id = in_subject_id
  ORDER BY match_score DESC
  LIMIT 3;

  -- If no rows found → return message
  IF ROW_COUNT() = 0 THEN
      SELECT 'No matches found for this subject.' AS message;
  END IF;

END$$

DELIMITER ;
