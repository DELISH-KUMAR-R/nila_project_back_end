package com.adaptivelearning.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "nodes")
@Data
public class Node {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "react_flow_id", nullable = false)
    private String reactFlowId;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private NodeType type;
    
    @Column(nullable = false)
    private String label;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    private Integer duration;
    
    private String difficulty;

    private Integer questions;

    @Column(name = "parent_group")
    private String parentGroup;

    @Column(name = "assignment_conditions", columnDefinition = "TEXT")
    private String assignmentConditionsJson;

    @Column(name = "position_x")
    private Double positionX;
    
    @Column(name = "position_y")
    private Double positionY;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "learning_path_id", nullable = false)
    private LearningPath learningPath;
    
    @OneToMany(mappedBy = "sourceNode", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Edge> outgoingEdges = new ArrayList<>();
    
    @OneToMany(mappedBy = "targetNode", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Edge> incomingEdges = new ArrayList<>();
    
    public enum NodeType {
        START, UNIT, ASSESSMENT, GROUP, SECTION, END
    }
}
