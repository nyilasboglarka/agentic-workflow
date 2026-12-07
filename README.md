# Agentic workflow

Java program MI-ügynökök (agentek) munkafolyamatainak modellezésére. Egy ügynök lépésekből áll, minden lépésnek van neve, promptja, rendszerpromptja és elvárt, szigorúan típusos kimenete.

## Jellemzők

- `Agent`: lépések kezelése (hozzáadás, keresés név alapján, duplikált lépésnév tiltása), ügynök betöltése szöveges `.agent` fájlból
- `WorkflowStep`: egy lépés adatai és validációja
- `StructuredOutput` és `SchemaType`: típusos kimenet (`INT`, `STRING`, `BOOLEAN`, `LIST_INT`, `LIST_STRING`, `MAP_STRING_STRING`)
- `WorkflowFormatException`: hibás fájlformátum jelzése (pl. hiányzó fejléc, ismétlődő lépésnév)
- A nyelvi modell válaszait a program szimulálja, valódi MI-hívás nincs benne

## Példa `.agent` fájl

    AGENT: Calculator Helper
    STEP
    name=collect_numbers
    prompt=Ask the user for a list of integers.
    systemPrompt=You are a precise calculator assistant.
    output=LIST_INT
    ENDSTEP

További példák: `study-coach.agent`, `calculator.agent`, `sample_agent.txt`.

## Technológiák

Java, JUnit
