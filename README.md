# sonarsource-maven

Minimal Maven project for demoing a SonarQube Cloud scan. `Calculator` has deliberate issues (unused variable, empty catch, string-built SQL) and an untested method, so the scan has findings and a coverage gap to show.

## Run locally
```bash
export SONAR_TOKEN=<your token>   # never commit this
mvn -B verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
  -Dsonar.organization=<org-key> -Dsonar.projectKey=<project-key>
```

## Run in GitHub Actions
Settings → Secrets and variables → Actions:
- Secret `SONAR_TOKEN`
- Variable `SONAR_ORGANIZATION` (org key)
- Variable `SONAR_PROJECT_KEY` (optional, defaults to `<owner>_<repo>`)

Workflow: `.github/workflows/sonar.yml`. Turn off Automatic Analysis for the project in SonarQube Cloud, or the CI scan will conflict with it.
