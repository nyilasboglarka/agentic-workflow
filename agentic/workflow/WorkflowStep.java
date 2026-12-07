package agentic.workflow;

import agentic.workflow.llm.StructuredOutput;
import agentic.workflow.llm.SchemaType;

public class WorkflowStep {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private String prompt;

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
    if (prompt == null || prompt.trim().isEmpty()) {
        throw new IllegalArgumentException("HIBA");
    }
    this.prompt = prompt;
    }

    private String systemPrompt;

    public String getSystemPrompt() {
        return systemPrompt;
    }

    public void setSystemPrompt(String systemPrompt) {
        this.systemPrompt = systemPrompt;
    }

    private StructuredOutput structuredOutput;

    public StructuredOutput getStructuredOutput() {
        return structuredOutput;
    }

    public void setStructuredOutput(StructuredOutput structuredOutput) {
        this.structuredOutput = structuredOutput;
    }

    public WorkflowStep(String name, String prompt, String systemPrompt, StructuredOutput structuredOutput) {
        if (name == null || name.trim().isEmpty() || prompt == null || prompt.trim().isEmpty() || systemPrompt == null || systemPrompt.trim().isEmpty() || structuredOutput == null) {
            throw new IllegalArgumentException();
        }
        this.name = name;
        this.prompt = prompt;
        this.systemPrompt = systemPrompt;
        this.structuredOutput = structuredOutput;
    }

    public boolean expectsStructuredOutput() {
        return structuredOutput.getSchemaTypes().length > 0;
    }

    public String simulateResponse() {
        SchemaType type = structuredOutput.getSchemaTypes()[0];
        switch(type) {
           case INT:
               return "0";

           case STRING:
               return "sample";

           case BOOLEAN:
               return "true";

           case LIST_INT:
               return "[1,2,3]";

           case LIST_STRING:
               return "[\"a\",\"b\"]";

           case MAP_STRING_STRING:
               return "{\"kulcs\":\"érték\"}";

           default:
               return "";
        }       
    }
}