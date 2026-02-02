CREATE TABLE IF NOT EXISTS meetings (
    id uuid PRIMARY KEY,
    slot_id uuid not null,
    user_id uuid not null,
    title varchar(255) not null,
    description text null,
    version integer not null,
    created_at timestamp not null,
    updated_at timestamp not null,
    CONSTRAINT fk_user_id FOREIGN KEY (user_id)
    REFERENCES users(id),
    CONSTRAINT fk_slot_id FOREIGN KEY (slot_id)
    REFERENCES slots(id)
);

CREATE INDEX IF NOT EXISTS user_slot_id_idx
    ON meetings(user_id, slot_id);
