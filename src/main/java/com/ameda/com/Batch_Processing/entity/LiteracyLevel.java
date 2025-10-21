package com.ameda.com.Batch_Processing.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table( name = "tbl_literacy_level")
@Data
public class LiteracyLevel {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "trade_survey_id", updatable = false, nullable = false)
    private String id;

    private String title;

    private String subtitle;

    @Column(name = "updated_at")
    private String updatedAt;

    @OneToMany(mappedBy = "dataset", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LiteracyRecord> data;
}
