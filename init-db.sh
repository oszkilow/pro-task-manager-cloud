#!/bin/bash
set -e

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
    CREATE DATABASE pro_tasks_db;
    GRANT ALL PRIVILEGES ON DATABASE pro_tasks_db TO osf_admin;
EOSQL
