package com.adaptivelearning.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "edges")
@Data
public class Edge {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "react_flow_id", nullable = false)
    private String reactFlowId;
    
    @Column(name = "source_id", nullable = false)
    private String sourceId;
    
    @Column(name = "target_id", nullable = false)
    private String targetId;
    
    @Column(columnDefinition = "TEXT")
    private String label;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "learning_path_id", nullable = false)
    private LearningPath learningPath;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "source_node_id")
    private Node sourceNode;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "target_node_id")
    private Node targetNode;
    
    @OneToMany(mappedBy = "edge", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Rule> rules = new ArrayList<>();
}
