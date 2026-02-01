CREATE TABLE  IF NOT EXISTS users (
    id uuid PRIMARY KEY,
    email varchar(100) not null,
    name varchar(100) not null,
    lastname varchar(100) not null,
    version integer not null,
    created_at timestamp not null,
    updated_at timestamp not null,
    UNIQUE(email)
);

