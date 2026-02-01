CREATE TABLE  IF NOT EXISTS slots (
    id uuid PRIMARY KEY,
    calendar_id uuid not null,
    start_date timestamp not null,
    end_date timestamp not null,
    status varchar(50) not null,
    version integer not null,
    created_at timestamp not null,
    updated_at timestamp not null
);

CREATE INDEX IF NOT EXISTS slots_calendar_id_idx
    ON slots(calendar_id);

CREATE INDEX IF NOT EXISTS slots_calendar_time_idx
    ON slots(calendar_id,start_date,end_date);
