package com.ameda.com.Batch_Processing.reader;

import com.ameda.com.Batch_Processing.config.CustomJsonObjectReader;
import org.springframework.batch.extensions.excel.mapping.BeanWrapperRowMapper;
import org.springframework.batch.extensions.excel.poi.PoiItemReader;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.batch.item.json.JsonItemReader;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class ReaderFactory {

    public static <T>ItemReader<T> create(String type, Resource resource, Class<T> clazz, String ...headers) throws IOException {
        switch (type.toUpperCase()){
            case "CSV":
                return csvReader(resource,clazz,headers);
            case "EXCEL":
                return excelReader(resource,clazz);
            case "JSON":
                return jsonReader(resource,clazz);
            default:
                throw new IllegalArgumentException("Unsupported file type: "+ type);
        }
    }

    private static <T> FlatFileItemReader<T> csvReader(Resource resource, Class<T> clazz, String... headers) {
        FlatFileItemReader<T> reader = new FlatFileItemReader<>();
        reader.setResource(resource);
        reader.setLinesToSkip(1);

        DefaultLineMapper<T> lineMapper = new DefaultLineMapper<>();
        DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer();
        tokenizer.setDelimiter(",");
        tokenizer.setNames(headers);

        BeanWrapperFieldSetMapper<T> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(clazz);

        lineMapper.setLineTokenizer(tokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);

        reader.setLineMapper(lineMapper);
        return reader;
    }

    private static <T> PoiItemReader<T> excelReader(Resource resource, Class<T> clazz) {
        PoiItemReader<T> reader = new PoiItemReader<>();
        reader.setResource(resource);
        reader.setLinesToSkip(1);

        BeanWrapperRowMapper<T> rowMapper = new BeanWrapperRowMapper<>();
        rowMapper.setTargetType(clazz);
        reader.setRowMapper(rowMapper);

        return reader;
    }

    private static <T> JsonItemReader<T> jsonReader(Resource resource, Class<T> clazz)  throws IOException {
        CustomJsonObjectReader<T> customReader = new CustomJsonObjectReader<>(resource,clazz);
        JsonItemReader<T> jsonItemReader = new JsonItemReader<>();
        jsonItemReader.setResource(resource);
        jsonItemReader.setJsonObjectReader(customReader);
        return jsonItemReader;
    }


}
