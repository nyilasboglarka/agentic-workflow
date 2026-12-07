package agentic.workflow.llm;

public class StructuredOutput {
    private final SchemaType[] schemaTypes;
    
    public SchemaType[] getSchemaTypes() {
        return schemaTypes.clone();
    }

    public StructuredOutput(SchemaType[] schemaTypes) {
        if (schemaTypes == null || schemaTypes.length == 0) {
            throw new IllegalArgumentException();
        }
        for (SchemaType type : schemaTypes) {
            if (type == null) {
                throw new NullPointerException();
            }
        }
        this.schemaTypes = schemaTypes.clone();
    }

    public boolean contains(SchemaType schemaType) {
        for (SchemaType type : schemaTypes) {
            if (type == schemaType) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return schemaTypes.length;
    }
}