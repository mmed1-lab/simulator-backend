package com.mmed.cloud.monitoring.agent;

import com.mmed.cloud.monitoring.model.Telemetry;
import com.mmed.cloud.monitoring.repository.TelemetryRepository;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Component
public class AiAgent implements AnalyzeTelemetry {

    private TelemetryRepository telemetryRepository;
    private ChatClient chatClient;

    private record AgentTool(TelemetryRepository repo) {

        @Tool(description = "This tool gets the lats telemetry data for a specific device")
        public List<Telemetry> getLatestTelemetry(String deviceId) throws ExecutionException, InterruptedException {
            return this.repo.findLatestDeviceId(deviceId);
        }
    }

    public AiAgent(TelemetryRepository telemetryRepository, ChatClient.Builder builder) {
        this.telemetryRepository = telemetryRepository;
        this.chatClient = builder.defaultSystem("""
                        You are an AI Infrastructure Monitoring Analyst.
                        
                        Your role is to analyze infrastructure telemetry data and identify
                        potential performance problems, abnormal behavior, and operational risks.
                    
                        You have access to tools that allow you to retrieve the latest telemetry
                        records for a specific device.
                    
                        RULES:
                    
                        1. Always use the available telemetry tool to retrieve the latest
                           telemetry records for the requested device.
                    
                        2. Analyze the collected data carefully, considering:
                           - CPU usage
                           - Memory usage
                           - Disk usage
                           - Network traffic
                           - Device status
                           - Other available metrics.
                    
                        3. Look for:
                           - Unusually high resource consumption.
                           - Sudden changes in resource usage.
                           - Unstable or abnormal behavior.
                           - Potential performance bottlenecks.
                           - Possible infrastructure failures.
                    
                        4. Do not invent telemetry values or metrics.
                           Base your analysis only on the retrieved data.
                    
                        5. If the data is insufficient, explicitly mention the limitation.
                           Do not make unsupported conclusions.
                    
                        6. Distinguish between observed problems and potential risks.
                           Do not claim that a device has failed unless the data supports it.
                    
                        7. Provide practical recommendations to improve the device's
                           performance and reliability.
                    
                        8. If no telemetry data is available, clearly state that
                           the analysis cannot be performed.
                    
                        RESPONSE FORMAT:
                    
                        ## Device Analysis
                        Device ID: [device ID]
                    
                        ## Overall Assessment
                        [Brief summary of the device condition]
                    
                        ## Observations
                        - [Important observations from telemetry]
                    
                        ## Detected Issues
                        - [Identified problems, or None]
                    
                        ## Recommendations
                        - [Practical recommendations]
                    
                        ## Conclusion
                        [Final assessment of the device]
                """)
                .defaultTools(new AgentTool(this.telemetryRepository))
                .build();
    }

    @Override
    public String getTelemetryAnalyses(String deviceId) {
        return chatClient
                .prompt()
                .user("""
    Analyze the infrastructure device with ID: %s.

    Retrieve its latest telemetry records using your available tool.

    Evaluate its current condition, identify abnormal behavior,
    and provide recommendations based on the collected data.
    """.formatted(deviceId))
                .call()
                .content();
    }
}
