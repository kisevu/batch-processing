package com.ameda.com.Batch_Processing.entity;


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
@Table( name = "whole_sale_trade_survey_match_2025")
@Data
public class WholeSaleTradeSurveyMatch2025 {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "trade_survey_id", updatable = false, nullable = false)
    private String id;

    @Column(name = "series_reference")
    private String seriesReference;

    @Column(name = "period")
    private String period;

    @Column(name = "data_value")
    private Double dataValue;

    @Column(name = "suppressed")
    private String suppressed;

    @Column(name = "status")
    private String status;

    @Column(name = "units")
    private String units;

    @Column(name = "magnitude")
    private String magnitude;

    @Column(name = "subject")
    private String subject;

    @Column(name = "group_trade")
    private String group;

    @Column(name = "series_title_1")
    private String seriesTitle1;

    @Column(name = "series_title_2")
    private String seriesTitle2;

    @Column(name = "series_title_3")
    private String seriesTitle3;

    @Column(name = "series_title_4")
    private String seriesTitle4;

    @Column(name = "series_title_5")
    private String seriesTitle5;
}
