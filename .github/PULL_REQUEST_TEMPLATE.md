## 这个 PR 做了什么

<!-- 一句话说明改动目标，关联的 Issue 编号（如有） -->

## 改动类型

- [ ] feat：新功能
- [ ] fix：缺陷修复
- [ ] refactor：重构（不改变外部行为）
- [ ] docs：文档
- [ ] test：测试
- [ ] chore：构建 / 依赖 / 杂项

## 自检清单

- [ ] 编译通过：`mvn clean package -DskipTests`
- [ ] 门禁通过：`powershell -ExecutionPolicy Bypass -File scripts\check-deny.ps1`（ERROR = 0）
- [ ] 新测试打了 `@Tag("dev")`，受影响模块用例已跑
- [ ] 数据库脚本如有变更，导入时带 `--default-character-set=utf8mb4`
- [ ] 未改动版本基线（JDK 25 / Spring Boot 4.0.10 / MySQL 8.4.13）
