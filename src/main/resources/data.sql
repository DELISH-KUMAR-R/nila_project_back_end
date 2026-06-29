INSERT INTO components (id, type, icon, title, description, duration) VALUES
('section', 'section', '📚', 'Section', 'A section container for content', 30),
('group', 'group', '👥', 'Group', 'Group sections for conditional routing', 0),
('assessment', 'assessment', '📝', 'Assessment', 'Quiz or test component', 20),
('unit', 'unit', '📖', 'Unit', 'Learning unit or module', 45),
('start', 'start', '▶️', 'Start', 'Entry point of the learning path', 0),
('end', 'end', '⏹️', 'End', 'Completion point of the learning path', 0)
ON DUPLICATE KEY UPDATE title = VALUES(title);
