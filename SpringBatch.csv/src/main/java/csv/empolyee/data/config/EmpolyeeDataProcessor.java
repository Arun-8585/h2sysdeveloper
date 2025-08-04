package csv.empolyee.data.config;

import org.springframework.batch.item.ItemProcessor;

import csv.empolyee.data.entity.EmpolyeeData;

public  class EmpolyeeDataProcessor implements ItemProcessor<EmpolyeeData,EmpolyeeData> {

	@Override
	public EmpolyeeData process(EmpolyeeData item) throws Exception {
		
		//logic
	
		return item;
	}
	 
}
