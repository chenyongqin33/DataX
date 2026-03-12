package com.alibaba.datax.springboot;

import com.alibaba.datax.core.Engine;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import java.util.Map;

@RestController
public class DataXController {

    @PostMapping("/run")
    public ResponseEntity<String> runJob(@RequestBody Map<String, String> request) {
        String jobPath = request.get("jobPath");
        if (jobPath == null || jobPath.isEmpty()) {
            return ResponseEntity.badRequest().body("Job path is required");
        }

        try {
            String dataxHome = System.getProperty("datax.home");
            if (dataxHome == null || dataxHome.isEmpty()) {
                return ResponseEntity.status(500).body("System property datax.home is required to be set");
            }

            String[] args = {"-mode", "standalone", "-jobid", "-1", "-job", jobPath};

            // Run DataX job asynchronously
            new Thread(() -> {
                try {
                    Engine.entry(args);
                } catch (Throwable e) {
                    e.printStackTrace();
                }
            }).start();

            return ResponseEntity.ok("Job execution started asynchronously");
        } catch (Throwable e) {
            return ResponseEntity.status(500).body("Job execution failed to start: " + e.getMessage());
        }
    }
}
