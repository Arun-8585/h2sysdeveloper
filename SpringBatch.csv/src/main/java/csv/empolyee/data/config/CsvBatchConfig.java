package csv.empolyee.data.config;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import csv.empolyee.data.entity.EmpolyeeData;
import csv.empolyee.data.repo.EmpolyeedataRespository;

@Configuration
@EnableBatchProcessing
public class CsvBatchConfig {

	@Autowired
	private EmpolyeedataRespository empolyeedataRepo;


	// create Reader
	@Bean
	public FlatFileItemReader<EmpolyeeData> EmpolyeeDataReader() {
		FlatFileItemReader<EmpolyeeData> itemReader = new FlatFileItemReader<>();

		itemReader.setResource(new FileSystemResource("src/main/resources/Data Empolyee.csv"));
		itemReader.setName("csv-reader");
		itemReader.setLinesToSkip(1);
		itemReader.setLineMapper(lineMapper());

		return itemReader;
	}

	private LineMapper<EmpolyeeData> lineMapper() {

		DefaultLineMapper<EmpolyeeData> lineMapper = new DefaultLineMapper<>();
		DelimitedLineTokenizer lineTokenizer = new DelimitedLineTokenizer();
		lineTokenizer.setDelimiter(",");
		lineTokenizer.setStrict(false);
		lineTokenizer.setNames("id", "Name", "Email", "Dept", "Salary", "Contactno");

		BeanWrapperFieldSetMapper<EmpolyeeData> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
		fieldSetMapper.setTargetType(EmpolyeeData.class);

		lineMapper.setLineTokenizer(lineTokenizer);
		lineMapper.setFieldSetMapper(fieldSetMapper);

		return lineMapper;
	}

	// Create processor
	@Bean
	public EmpolyeeDataProcessor empolyeedataProcessor() {
		return new EmpolyeeDataProcessor();
	}

	// create Writer
	@Bean
	public RepositoryItemWriter<EmpolyeeData> empolyeeWriter() {
		RepositoryItemWriter<EmpolyeeData> repositoryWriter = new RepositoryItemWriter<>();
		repositoryWriter.setRepository(empolyeedataRepo);
		repositoryWriter.setMethodName("save");
		return repositoryWriter;

	}

	// create step
	@Bean
	public Step csvStep(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
		return new StepBuilder("csvStep", jobRepository).<EmpolyeeData, EmpolyeeData>chunk(5, transactionManager)
				.reader(EmpolyeeDataReader()).processor(empolyeedataProcessor()).writer(empolyeeWriter()).build();
	}

	@Bean
	public Job csvJob(JobRepository jobRepository, Step csvStep) {
		return new JobBuilder("csvJob", jobRepository).start(csvStep).build();
	}

}
