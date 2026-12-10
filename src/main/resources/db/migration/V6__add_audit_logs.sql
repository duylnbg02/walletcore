CREATE TABLE audit_logs (
                            id UUID PRIMARY KEY,
                            user_id UUID,
                            action VARCHAR(100) NOT NULL,
                            status VARCHAR(20) NOT NULL,
                            description VARCHAR(255),
                            ip_address VARCHAR(45),
                            execution_time BIGINT,
                            created_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE INDEX idx_audit_logs_user_id
    ON audit_logs(user_id);

CREATE INDEX idx_audit_logs_created_at
    ON audit_logs(created_at);