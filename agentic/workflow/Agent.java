package agentic.workflow;

import java.util.List;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
import agentic.workflow.llm.SchemaType;
import agentic.workflow.llm.StructuredOutput;

public class Agent {
    private String name;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    private final List <WorkflowStep> steps;


    public List <WorkflowStep> getSteps() {
        return new ArrayList<>(steps);
    }

    public Agent(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        steps = new ArrayList<>();
    }

    public void addStep(WorkflowStep step) {
        if (step == null) {
            throw new IllegalArgumentException();
        }
        for (WorkflowStep s : steps) {
            if (s.getName().equals(step.getName())) {
                throw new IllegalArgumentException();
            }
        }
        steps.add(step);
    }

    public int getStepCount() {
        return steps.size();
    }

    public WorkflowStep findStepByName(String stepName) {
        if (stepName == null || stepName.trim().isEmpty()) {
            throw new IllegalArgumentException();
        }
        stepName = stepName.trim();

        for (WorkflowStep step : steps) {
            if (step.getName().equals(stepName)) {
                return step;
            }
        }        
        return null;
    }
    
    public void run() {
        for (WorkflowStep step : steps) {
            System.out.println("[" + step.getName() + "] -> " + step.simulateResponse());
        }
    }

    public static Agent loadAgent(String filename) throws IOException, WorkflowFormatException {

        if (filename == null || filename.trim().isEmpty()) {
            throw new IllegalArgumentException();
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))){
        String line;

        do {
            line = reader.readLine();
            if (line == null) {
                throw new WorkflowFormatException("Missing AGENT header");
            }
            line = line.trim();
        } while (line.isEmpty());

        if (!line.startsWith("AGENT:")) {
            throw new WorkflowFormatException("Missing AGENT header");
        }

        String agentName = line.substring("AGENT:".length()).trim();
        Agent agent = new Agent(agentName);

        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.equals("STEP")) {
                WorkflowStep step = parseStep(reader);
                try {
                    agent.addStep(step);
                }
                catch (IllegalArgumentException e) {               
                    throw new WorkflowFormatException("Duplicate step name", e);
                }
            }
        }
        return agent;
        }
        
    }

    private static WorkflowStep parseStep(BufferedReader reader) throws IOException, WorkflowFormatException {

        String name = null;
        String prompt = null;
        String systemPrompt = null;
        SchemaType output = null;

        String line;

        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.equals("ENDSTEP")) {
                break;
            }
            if (!line.contains("=")) {
                throw new WorkflowFormatException("Invalid line");
            }

            String[] parts = line.split("=", 2);

            String key = parts[0].trim();
            String value = parts[1].trim();

            switch (key) {
                case "name":
                    name = value;
                    break;
                case "prompt":
                    prompt = value;
                    break;
                case "systemPrompt":
                    systemPrompt = value;
                    break;
                case "output":
                    output = SchemaType.valueOf(value);
                    break;
                default:
                    throw new WorkflowFormatException("Unknown property");
            }
        }

        if (name == null || prompt == null || systemPrompt == null || output == null) {
            throw new WorkflowFormatException("Missing property");
        }
        StructuredOutput so = new StructuredOutput( new SchemaType[]{output});
        return new WorkflowStep(name, prompt, systemPrompt, so);
    }
}