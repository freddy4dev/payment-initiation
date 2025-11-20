CREATE TABLE IF NOT EXISTS sequence_generator (
    seq_name VARCHAR(50) PRIMARY KEY,
    seq_value BIGINT NOT NULL
);

INSERT INTO sequence_generator (seq_name, seq_value)
VALUES ('payment_order_seq', 0)
ON CONFLICT (seq_name) DO NOTHING;
