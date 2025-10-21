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
@Table( name = "tbl_economy")
@Data
public class Economy {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "trade_survey_id", updatable = false, nullable = false)
    private String id;

    @Column(name = "country")
    private String country;

    @Column(name = "year")
    private String year;

    @Column(name = "rank_c")
    private String rank_c;

    @Column(name = "total")
    private double total;

    @Column(name = "security_apparatus")
    private double securityApparatus;

    @Column(name = "factionalized_elites")
    private double factionalizedElites;

    @Column(name = "group_grievance")
    private double groupGrievance;

    @Column(name = "economy")
    private double economy;

    @Column(name = "economic_inequality")
    private double economicInEquality;

    @Column(name = "human_flight_and_brain_drain")
    private double humanFlightAndBrainDrain;

    @Column(name = "state_legitimacy")
    private double stateLegitimacy;

    @Column(name = "public_services")
    private double publicServices;

    @Column(name = "human_rights")
    private double humanRights;

    @Column(name = "demographic_pressures")
    private double demographicPressures;

    @Column(name = "refugees_and_idps")
    private double refugeesAndIdps;

    @Column(name = "external_intervention")
    private double externalIntervention;
}
