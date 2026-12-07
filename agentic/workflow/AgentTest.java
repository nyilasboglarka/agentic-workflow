package agentic.workflow;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import agentic.workflow.Agent;
import agentic.workflow.WorkflowStep;
import agentic.workflow.WorkflowFormatException;
import agentic.workflow.llm.StructuredOutput;
import agentic.workflow.llm.SchemaType;

public class AgentTest {

    @Test
    public void testStepCount() {
        Agent agent = new Agent("Test Agent");
        StructuredOutput so = new StructuredOutput(new SchemaType[]{SchemaType.STRING});
        WorkflowStep step = new WorkflowStep("step1", "prompt", "system", so);
        agent.addStep(step);
        assertEquals(1, agent.getStepCount());
    }

    @Test
    public void testAddDuplicateStepRejected() {
        Agent agent = new Agent("Test Agent");
        StructuredOutput so = new StructuredOutput(new SchemaType[]{SchemaType.STRING});
        WorkflowStep step1 = new WorkflowStep("duplicate", "prompt1", "system1", so);
        WorkflowStep step2 = new WorkflowStep("duplicate", "prompt2", "system2", so);
        agent.addStep(step1);
        assertThrows(IllegalArgumentException.class, () -> agent.addStep(step2));
    }

    @Test
    public void findStepByName() {
        Agent agent = new Agent("Test");
        StructuredOutput so = new StructuredOutput(new SchemaType[]{SchemaType.STRING});
        WorkflowStep step = new WorkflowStep("search", "prompt", "system", so);
        agent.addStep(step);
        WorkflowStep result = agent.findStepByName("search");
        assertEquals(step, result);
    }

    @Test
    public void findStepByNameMissing() {
        Agent agent = new Agent("Test");
        WorkflowStep result = agent.findStepByName("missing");
        assertNull(result);
    }

    @Test
    public void testLoadAgentSuccess() throws Exception {
        Agent agent = Agent.loadAgent("sample_agent.txt");
        assertNotNull(agent);
    }

    @Test
    public void testLoadAgentRejectsMissingHeader() {
        assertThrows(WorkflowFormatException.class, () -> Agent.loadAgent("missing_header.txt"));
    }

    @Test
    public void testLoadAgentRejectsDuplicateStepNames() {
        assertThrows(WorkflowFormatException.class, () -> Agent.loadAgent("duplicate_steps.txt"));
    }
}