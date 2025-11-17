package com.crm.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="cylinder_type")
public class CylinderType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cylinder_id")
    private Integer id;

    @Column(name = "cylinder_type")
    private int type;

    public CylinderType() {}

    public CylinderType(int type) {
        this.type = type;
    }

    // Getter & Setter for id
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    // Getter & Setter for type
    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }
}
