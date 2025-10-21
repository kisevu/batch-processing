package com.ameda.com.Batch_Processing.work;

import com.ameda.com.Batch_Processing.config.GenericBatchConfig;
import com.ameda.com.Batch_Processing.entity.Economy;
import com.ameda.com.Batch_Processing.entity.LiteracyLevel;
import com.ameda.com.Batch_Processing.entity.WholeSaleTradeSurveyMatch2025;
import com.ameda.com.Batch_Processing.processor.GenericProcessor;
import com.ameda.com.Batch_Processing.reader.ReaderFactory;
import com.ameda.com.Batch_Processing.repository.EconomyRepository;
import com.ameda.com.Batch_Processing.repository.LiteracyRecordRepo;
import com.ameda.com.Batch_Processing.repository.LiteracyRepository;
import com.ameda.com.Batch_Processing.repository.WholeSurveyTradeSurveyDao;
import com.ameda.com.Batch_Processing.writer.WriterFactory;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;

@Configuration
public class Operations {
    private final GenericBatchConfig genericBatchConfig;
    private final WholeSurveyTradeSurveyDao wholeSurveyTradeSurveyDao;
    private final EconomyRepository economyRepository;
    private final LiteracyRepository literacyRepository;
    private final LiteracyRecordRepo literacyRecordRepo;

    public Operations(GenericBatchConfig genericBatchConfig,
                      WholeSurveyTradeSurveyDao wholeSurveyTradeSurveyDao,
                      EconomyRepository economyRepository, LiteracyRepository literacyRepository,
                      LiteracyRecordRepo literacyRecordRepo) {
        this.genericBatchConfig = genericBatchConfig;
        this.wholeSurveyTradeSurveyDao = wholeSurveyTradeSurveyDao;
        this.economyRepository = economyRepository;
        this.literacyRepository = literacyRepository;
        this.literacyRecordRepo = literacyRecordRepo;
    }

    /**
    *  csv job handling WholeSaleTradeSurvey2025
    * */

    @Primary
    @Bean
    public Job csvJob() throws IOException {
        Step step = genericBatchConfig.genericStep(
                "csv-step",
                ReaderFactory.create("CSV",
                        new ClassPathResource("wholesale-trade-survey-march-2025-quarter.csv"),
                        WholeSaleTradeSurveyMatch2025.class,
                        "seriesReference", "period", "dataValue", "suppressed", "status",
                        "units", "magnitude", "subject", "group",
                        "seriesTitle1", "seriesTitle2", "seriesTitle3", "seriesTitle4", "seriesTitle5"
                        ),
                new GenericProcessor<>( item -> {
                    item.setSubject("csv-processor");
                    return item;
                }),
                WriterFactory.repoWriter(wholeSurveyTradeSurveyDao)
        );
        return genericBatchConfig.genericJob("csv-job", step);
    }


    /**
    * excel job for Economy
    * */


    @Bean
    public Job excelJob() throws IOException {
        Step step = genericBatchConfig.genericStep(
                "excel-step",
                ReaderFactory.create("EXCEL",
                        new ClassPathResource("economy/economy.xlsx"),
                        Economy.class,
                        "country","year","rank_c","total","securityApparatus",
                        "factionalizedElites","groupGrievance","economy","economicInEquality","humanFlightAndBrainDrain",
                        "stateLegitimacy","publicServices","humanRights","demographicPressures",
                        "refugeesAndIdps", "externalIntervention"
                ),
                new GenericProcessor<>( item -> {
                    return item;
                }),
                WriterFactory.repoWriter(economyRepository)
        );
        return genericBatchConfig.genericJob("excel-job", step);
    }

//    @Bean
//    public Job jsonJob(){
//        Step step = genericBatchConfig.genericStep(
//                "json-step",
//                ReaderFactory.create("JSON",
//                        new ClassPathResource("literacy/literacy.json"),
//                        LiteracyLevel.class,
//                        "country","year","rank_c","total","securityApparatus",
//                        "factionalizedElites","groupGrievance","economy","economicInEquality","humanFlightAndBrainDrain",
//                        "stateLegitimacy","publicServices","humanRights","demographicPressures",
//                        "refugeesAndIdps", "externalIntervention"
//                ),
//                new GenericProcessor<>( item -> {
//                    return item;
//                }),
//                WriterFactory.repoWriter(literacyRepository)
//        );
//        return genericBatchConfig.genericJob("excel-job", step);
//    }

//    @Primary
    @Bean
    public Job jsonJob() throws IOException {
        Step step = genericBatchConfig.genericStep(
                "json-step",
                ReaderFactory.create(
                        "JSON",
                        new ClassPathResource("literacy/literacy.json"),
                        LiteracyLevel.class,
                        " \"literacyLevel\": [\"title\", \"subtitle\", \"updated_at\", \"data\"],\n" +
                                "    \"literacyRecord\": [\"country\", \"total_population_literacy_rate\", \"literacy_rate_male\", \"literacy_rate_female\", \"data_year\"]"
                ),
                new GenericProcessor<>(item -> {
                    return item;
                }),
                WriterFactory.repoWriter(literacyRepository)
        );

        return genericBatchConfig.genericJob("json-job", step);
    }


}
