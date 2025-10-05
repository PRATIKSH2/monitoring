package com.empiresofttech.monitoring.grafana_prometheus;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EndpointExposure {
	
	final static Logger logger1 =  LoggerFactory.getLogger(EndpointExposure.class);
	
	@GetMapping("test")
	public ResponseEntity<String> getData(){
		logger1.warn("Run");
		return ResponseEntity.ok("Hello");
	}
}
