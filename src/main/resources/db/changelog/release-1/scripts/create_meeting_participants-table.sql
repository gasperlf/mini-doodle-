CREATE TABLE IF NOT EXISTS meeting_participants (
    id uuid PRIMARY KEY,
    meeting_id uuid not null,
    user_id uuid not null,
    version integer not null,
    created_at timestamp not null,
    updated_at timestamp not null,
    CONSTRAINT fk_user_id FOREIGN KEY (user_id)
    REFERENCES users(id),
    CONSTRAINT fk_meeting_id FOREIGN KEY (meeting_id)
    REFERENCES meetings(id)
);

CREATE INDEX IF NOT EXISTS user_meeting_id_idx
    ON meeting_participants(user_id, meeting_id);
