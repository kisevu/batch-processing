package com.ameda.com.Batch_Processing.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "tbl_literacy_record")
@Data
public class LiteracyRecord {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "trade_survey_id", updatable = false, nullable = false)
    private String id;

    @JsonIgnore
    private String country;

    @JsonProperty("total_population_literacy_rate")
    @Column(name = "total_population_literacy_rate")
    private String totalPopulationLiteracyRate;

    @JsonProperty("literacy_rate_male")
    @Column(name = "literacy_rate_male")
    private String literacyRateMale;

    @JsonProperty("literacy_rate_female")
    @Column(name = "literacy_rate_female")
    private String literacyRateFemale;

    @JsonProperty("data_year")
    @Column(name = "data_year")
    private String dataYear;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dataset_id")
    private LiteracyLevel dataset;
}

