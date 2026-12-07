# P2 test results

Step 3 of the short-code lab. George Hulubina and Orhan Kaya designed the cases in the [P2 test design](https://github.com/ISO-2026-2027/ISO2-2025-GrupoA04-Testing-P2/blob/test_design/ISO2-2025-GrupoA04-Testing-P2_Test_Design.pdf). The JUnit implementation is on `hotfix`, based on `develop`.

- 84 JUnit executions, 0 failures, 0 errors, 0 skipped.
- 44 expected scholarship results, 24 constructor rejections, 15 direct MC/DC cases and one null evaluation.
- The 16 valid pairwise rows cover all 76 pairs in the source model. Repeated input and expected-result combinations share one execution whose name retains all applicable case IDs.

| JaCoCo scope | Lines | Branches |
| --- | ---: | ---: |
| `ScholarshipEvaluator` | 23/23 | 32/32 |
| `Student` | 22/22 | 20/20 |
| All measured classes | 57/59 | 52/52 |

The POM excludes the console entry point from JaCoCo. The two uncovered lines are enum display/benefit getters used by the console. The decision predicates and student validation reach 100% branch coverage.

Run the suite and generate both reports with Java 17:

```sh
mvn -B verify org.apache.maven.plugins:maven-surefire-report-plugin:3.5.2:report-only
```

[Download the generated reports](P2-informes-Surefire-JaCoCo.zip) and open `reports/surefire.html` or `jacoco/index.html`.
