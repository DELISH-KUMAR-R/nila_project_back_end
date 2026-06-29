# Submission — Adaptive Learning Path Builder

## Checklist

- [x] Public source repository with `frontend/` and `backend/`
- [x] API contract implemented per JSON schemas in `backend/src/main/resources/schemas/`
- [x] Builder UI: load content, drag nodes, connections, edit rules, save/reload
- [x] Setup instructions in `frontend/README.md` and `backend/README.md`
- [x] Backend integration tests (`mvn test`)

## Time spent

Approximately **1 working day** (assessment target).

## Assumptions and tradeoffs

1. **Section / Group palette items** — The UI mockup includes Section and Group nodes not returned by `GET /api/components` (which only allows `unit` and `assessment`). These are added client-side as draggable palette items so the SAT adaptive example can be built as shown in the design.

2. **Node types beyond schema** — Saved paths include `start`, `end`, `section`, and `group` node types for the assessment mockup flow. The learning-path schema was extended to cover these builder primitives while keeping API field names (`reactFlowId`, `positionX`, `positionY`, `metric`, `operator`).

3. **Assignment conditions** — Stored as JSON on nodes (`assignmentConditionsJson`) for group-child routing UI. Edge `rules` use the formal `metric` + `operator` model from section 7 of the brief.

4. **Persistence** — MySQL for local development (assessment allows SQLite/H2/lightweight stores). H2 is used only for automated tests to avoid requiring MySQL in CI.

5. **Evaluate endpoint** — Implemented as optional extension: given `currentNodeId` and `learnerData`, returns the first matching outgoing edge target using `eq`, `gte`, `between`, etc.

6. **Frontend tests** — Not included; effort focused on integration tests and a working end-to-end builder per assessment weighting (UI 55%, backend 20%, testing/docs 10%).

## How to verify

```bash
# Terminal 1 — backend
cd backend
mvn test
mvn spring-boot:run

# Terminal 2 — frontend
cd frontend
npm install
npm run build
npm run dev
```

1. Open http://localhost:5173 — saved paths list
2. Click **New Path** or go to `/builder` — SAT starter graph loads
3. Drag items from left panel, connect nodes, edit rules on an edge
4. **Save Draft** — path persists via `POST /api/learning-paths`
5. Return home — path appears in list; open by id to reload graph

## Test execution evidence

Run `mvn test` in `backend/`. Expected: `ComponentControllerTest` and `LearningPathControllerTest` pass (components schema, CRUD, evaluate with `score gte 70`).
