---
description: Generate TypeScript interfaces from Java DTOs
---

Generate TypeScript interfaces from Java classes annotated with @GenerarTypescript:

```bash
./mvnw process-classes -P generar-typescript
```

This will:
1. Process Java classes
2. Generate TypeScript interfaces
3. Output to `src/frontend/src/model/entity.ts`

After generation, show the generated interfaces and confirm success.
