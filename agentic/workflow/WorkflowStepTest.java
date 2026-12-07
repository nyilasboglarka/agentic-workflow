package agentic.workflow;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import agentic.workflow.WorkflowStep;
import agentic.workflow.llm.StructuredOutput;
import agentic.workflow.llm.SchemaType;

public class WorkflowStepTest {

    @Test
    public void testExpectsStructuredOutput() {
        StructuredOutput so = new StructuredOutput(new SchemaType[]{SchemaType.STRING});
        WorkflowStep step = new WorkflowStep("step", "prompt", "system", so);
        assertTrue(step.expectsStructuredOutput());
    }

    @Test
    public void testSimulateResponseByPrimaryType() {
        StructuredOutput so = new StructuredOutput(new SchemaType[]{SchemaType.INT});
        WorkflowStep step =new WorkflowStep("step", "prompt", "system", so);
        assertEquals("0", step.simulateResponse());
    }
}