\getenv client_user CLIENT_USER
\getenv client_password CLIENT_PASSWORD

BEGIN;
SELECT format('CREATE ROLE %I LOGIN PASSWORD %L', :'client_user', :'client_password')
WHERE NOT EXISTS (SELECT 1 FROM pg_roles WHERE rolname = :'client_user')
\gexec

GRANT CONNECT ON DATABASE clients TO :"client_user";
GRANT USAGE, CREATE ON SCHEMA public TO :"client_user";
GRANT EXECUTE ON FUNCTION pg_catalog.pg_ls_waldir() TO :"client_user";
COMMIT;
