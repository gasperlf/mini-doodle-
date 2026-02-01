CREATE TABLE IF NOT EXISTS calendars (
    id uuid PRIMARY KEY,
    user_id uuid not null,
    version integer not null,
    created_at timestamp not null,
    updated_at timestamp not null,
    CONSTRAINT fk_user_id FOREIGN KEY (user_id)
    REFERENCES users(id)
);

CREATE INDEX IF NOT EXISTS user_id_idx
    ON calendars(user_id);
