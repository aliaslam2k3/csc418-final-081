# ShopCalc (csc418-final-081)

CSC418 Final Lab. Student: FA23-BSE-081, so N = 81.

| Parameter | Rule | Value |
|---|---|---|
| Application port | 8000 + 81 | 8081 |
| Score formula | K = (81 mod 9) + 2 = 2, C = 81 mod 13 = 3 | score(x) = x * 2 + 3 |
| HighCPU threshold | 60 + 5 * (81 mod 4) | 65% |
| Scrape interval | 81 mod 3 = 0 | 10s |
| Image and container | shopcalc-N | shopcalc-81 |

- `src/` Java application and JUnit tests
- `Dockerfile` Java 17 runtime image
- `.github/workflows/ci.yml` tests, then an amd64 + arm64 image build
- `Jenkinsfile` build, test, package, image, approval, deploy, smoke test
- `ansible/` node_exporter, Prometheus and alert rules: `cd ansible && ansible-playbook playbook.yml`