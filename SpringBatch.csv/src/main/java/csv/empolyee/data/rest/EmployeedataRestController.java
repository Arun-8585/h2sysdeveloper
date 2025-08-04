package csv.empolyee.data.rest;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeedataRestController {

	@Autowired
	private JobLauncher jobLancher;

	@Autowired
	private Job job;

	@GetMapping("/empolyeedata")
	public String loadCsvToDb() throws Exception {

		try {
			JobParameters jobParams = new JobParametersBuilder().addLong("Start-At", System.currentTimeMillis())
					.toJobParameters();

			JobExecution execution = jobLancher.run(job, jobParams);
			return "Job Execution Status: " + execution.getStatus();
		} catch (Exception e) {
			return "Job failed: " + e.getMessage();

		}

	}
}
