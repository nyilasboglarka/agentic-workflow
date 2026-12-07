package agentic.workflow.llm;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import agentic.workflow.llm.StructuredOutput;
import agentic.workflow.llm.SchemaType;

public class StructuredOutputTest {

    @Test
    public void testContainsExistingType() {
        StructuredOutput so = new StructuredOutput(new SchemaType[]{ SchemaType.STRING, SchemaType.BOOLEAN});
        assertTrue(so.contains(SchemaType.STRING));
    }

    @Test
    public void testContainsMissingType() {
        StructuredOutput so = new StructuredOutput(new SchemaType[]{ SchemaType.STRING});
        assertFalse(so.contains(SchemaType.INT));
    }

    @Test
    public void testSize() {
        StructuredOutput so = new StructuredOutput(new SchemaType[]{ SchemaType.STRING, SchemaType.INT, SchemaType.BOOLEAN});
        assertEquals(3, so.size());
    }
}