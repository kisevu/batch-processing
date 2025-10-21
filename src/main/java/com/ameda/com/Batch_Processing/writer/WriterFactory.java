package com.ameda.com.Batch_Processing.writer;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.batch.item.Chunk;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.transform.DelimitedLineAggregator;
import org.springframework.batch.item.json.JacksonJsonObjectMarshaller;
import org.springframework.batch.item.json.JsonFileItemWriter;
import org.springframework.core.io.WritableResource;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

import java.io.OutputStream;


@Component
public class WriterFactory {

    /**
    * Repository Writer
    * */

    public static <T>ItemWriter<T> repoWriter( CrudRepository<T,?> crudRepository ){
        RepositoryItemWriter<T> writer =  new RepositoryItemWriter<>();
        writer.setRepository(crudRepository);
        writer.setMethodName("save");
        return writer;
    }

    // CSV writer
    public static <T> ItemWriter<T> csvWriter(WritableResource resource) {
        FlatFileItemWriter<T> writer = new FlatFileItemWriter<>();
        writer.setResource(resource);

        DelimitedLineAggregator<T> aggregator = new DelimitedLineAggregator<>();
        aggregator.setDelimiter(",");

        // You may use BeanWrapperFieldExtractor for object fields
        writer.setLineAggregator(aggregator);
        return writer;
    }

    // JSON writer
    public static <T> ItemWriter<T> jsonWriter(WritableResource resource) {
        return new JsonFileItemWriter<>(resource, new JacksonJsonObjectMarshaller<>());
    }


    // Excel writer (XLSX)
    public static <T> ItemWriter<T> excelWriter(WritableResource resource, String... fieldNames) {
        return new ItemWriter<T>() {
            @Override
            public void write(Chunk<? extends T> chunk) throws Exception {
                try (OutputStream os = resource.getOutputStream();
                     Workbook workbook = new XSSFWorkbook()) {

                    Sheet sheet = workbook.createSheet("data");

                    // Write header row
                    Row header = sheet.createRow(0);
                    for (int i = 0; i < fieldNames.length; i++) {
                        header.createCell(i).setCellValue(fieldNames[i]);
                    }

                    // Write data rows
                    int rowNum = 1;
                    for (T item : chunk) { //
                        Row row = sheet.createRow(rowNum++);
                        for (int i = 0; i < fieldNames.length; i++) {
                            Object value = item.getClass()
                                    .getDeclaredMethod("get" + capitalize(fieldNames[i]))
                                    .invoke(item);
                            row.createCell(i).setCellValue(value != null ? value.toString() : "");
                        }
                    }

                    workbook.write(os);
                }
            }

            private String capitalize(String str) {
                if (str == null || str.isEmpty()) return str;
                return str.substring(0, 1).toUpperCase() + str.substring(1);
            }
        };
    }


}
