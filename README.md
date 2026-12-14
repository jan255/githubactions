# POC: GitHub Actions

Minimalny projekt pokazujący, jak działa CI w GitHub Actions.

- `src/` – mała klasa `Calculator` i jej testy (JUnit)
- `.github/workflows/ci.yml` – pipeline: **build → test → deploy**

Pipeline uruchamia się po każdym `git push` lub ręcznie z zakładki **Actions**.

Lokalnie: `mvn test`
