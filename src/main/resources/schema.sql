-- Adaptive Learning Path Builder - MySQL Schema

CREATE DATABASE IF NOT EXISTS learning_path_db;
USE learning_path_db;

CREATE TABLE IF NOT EXISTS learning_path (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    is_published BOOLEAN DEFAULT FALSE,
    created_at DATETIME,
    updated_at DATETIME
);

CREATE TABLE IF NOT EXISTS components (
    id VARCHAR(50) PRIMARY KEY,
    type VARCHAR(50) NOT NULL,
    icon VARCHAR(20) NOT NULL,
    title VARCHAR(100) NOT NULL,
    description TEXT,
    duration INT
);

CREATE TABLE IF NOT EXISTS nodes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    react_flow_id VARCHAR(100) NOT NULL,
    type VARCHAR(50) NOT NULL,
    label VARCHAR(255) NOT NULL,
    description TEXT,
    duration INT,
    difficulty VARCHAR(50),
    position_x DOUBLE,
    position_y DOUBLE,
    learning_path_id BIGINT NOT NULL,
    CONSTRAINT fk_nodes_learning_path FOREIGN KEY (learning_path_id) REFERENCES learning_path(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS edges (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    react_flow_id VARCHAR(100) NOT NULL,
    source_id VARCHAR(100) NOT NULL,
    target_id VARCHAR(100) NOT NULL,
    label TEXT,
    learning_path_id BIGINT NOT NULL,
    source_node_id BIGINT,
    target_node_id BIGINT,
    CONSTRAINT fk_edges_learning_path FOREIGN KEY (learning_path_id) REFERENCES learning_path(id) ON DELETE CASCADE,
    CONSTRAINT fk_edges_source_node FOREIGN KEY (source_node_id) REFERENCES nodes(id) ON DELETE SET NULL,
    CONSTRAINT fk_edges_target_node FOREIGN KEY (target_node_id) REFERENCES nodes(id) ON DELETE SET NULL
);

CREATE TABLE IF NOT EXISTS rules (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    rule_type VARCHAR(50) NOT NULL,
    field_name VARCHAR(100),
    operator VARCHAR(50) NOT NULL,
    value_1 VARCHAR(255),
    value_2 VARCHAR(255),
    logical_operator VARCHAR(10),
    edge_id BIGINT NOT NULL,
    CONSTRAINT fk_rules_edge FOREIGN KEY (edge_id) REFERENCES edges(id) ON DELETE CASCADE
);

CREATE INDEX idx_nodes_learning_path ON nodes(learning_path_id);
CREATE INDEX idx_edges_learning_path ON edges(learning_path_id);
CREATE INDEX idx_rules_edge ON rules(edge_id);
