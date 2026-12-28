INSERT INTO client (name, birthday, status, created_at)
SELECT
    concat('test_', gen_random_uuid()::text),
    DATE '1970-01-01' + floor(random() * (DATE '2006-01-01' - DATE '1970-01-01'))::integer,
    CASE
        WHEN gs % 10 = 0 THEN 'INACTIVE' -- 10%
        ELSE 'ACTIVE'                        -- 90%
        END AS status,
    current_timestamp
FROM generate_series(1, ?) AS gs
    returning id;