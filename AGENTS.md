# AGENTS.md — xfjk 协作约定（AI / 人 通用）

本仓库是「心飞健康」（xfjk），底座 RuoYi-Vue-Plus 5.6.2。任何 agent 接手前先读这两份，再动手：

1. **`docs/技术选型与版本基线.md`** —— 版本基线，**锁死**。改 `pom.xml` / `package.json` / `docker-compose*.yml` 的版本前必读。
2. **`docs/requirements/README.md`** —— 需求与开发规范总纲索引；实现进度只看 `docs/requirements/STATUS.md`。

## 版本铁律（违反即打回）

- JDK **25**、Spring Boot **4.0.10**、Jackson **3**（`tools.jackson`）、MySQL **8.4.13**（tag 写死补丁号，不用 9.x）。
- **禁止**把 Spring Boot 改回 `4.0.9` 及更低，**禁止**擅自跨线改到 `4.1.x` / `4.2.x`（4.2 刚 GA，Spring Cloud 2026.0 仍 RC）。变更须走基线文档 §5 流程：批准 → 落地 → 回写基线表 + `17` 决策记录 + `CHANGELOG`。
- 禁止在无关业务改动里顺带升降依赖版本或改 `package-lock.json`。
- 禁止回退 Jackson 3 到 `com.fasterxml.jackson`。

## 代码与门禁

- 包路径：`com.itxinfei.xfjk.health.<module>`；跨模块只经 `service` 接口。
- 日期用 `java.time`，禁止 `java.util.Date`（Entity 映射除外）。
- 提交前跑门禁：`powershell -ExecutionPolicy Bypass -File scripts\check-deny.ps1`，要求 **ERROR 0**。
- 新测试类须加 `@Tag("dev")`，跑测试用 `-DskipTests=false`（根 pom 默认 `skipTests=true`）。

## 工装

- JDK：`D:\Program Files\Java\jdk-25.0.5.1`；Maven：`D:\devops\apache-maven-3.9.16\bin\mvn.cmd`。
- 后端 dev：`xfjk-admin` 8083（8081 常被占）；前端 dev：`xfjk-web` 8080（`/dev-api` → 8083）。
- 跑含中文的 SQL 必须显式 `--default-character-set=utf8mb4`，否则菜单名会双重编码乱码。

## 提交

- 中文提交信息，格式 `type: 简述`（`feat` / `fix` / `docs` / `chore` / `build` / `refactor` / `test`）。
- 不提交构建产物、IDE 目录、备份副本、密钥文件（`.gitignore` 已覆盖，新增例外需说明）。

## 中间件地址约定（2026-11-24，禁改回）

dev/local 与共享默认配置统一指向共用中间件栈 **192.168.20.88** + 默认端口：MySQL 3306、Redis 6379、Nacos 8848/9848、MinIO 9000/9001、RabbitMQ 5672/15672、Elasticsearch 9200。

以下历史值已废弃，**禁止改回**：`192.168.20.130`、`192.168.20.131`、`192.168.20.133`、`172.168.20.222`、`192.168.200.128`、`localhost`、`127.0.0.1`；以及端口 `3307`、`3308`、`6380`、`6381`、`8858`、`9858`、`19200`、`9005`、`19005`、`19006`、`9100`、`9101`、`18080`。

原因与地址/端口映射表见 `D:\MyCode\部署手册-中间件与数据.md` §14。prod 配置由环境变量覆盖，不在此约定内。

## UI 硬约束（全局注入）

> 本节由 agent-kit/init-project.ps1 从 ~/.aiglobal/.rulesync/rules/CLAUDE.md 第 7 节注入。
> 改规则请改真源后重新分发，不要手改本节。工具链：~/.aiglobal/ui-kit/（体检 audit.py、安装 init.ps1）。

### UI 硬约束（细则）

#### 7.1 三条铁律（不可协商）
1. **只用 token，不写字面量**：颜色用 `var(--brand)`、间距用 `var(--space-4)`、圆角用 `var(--radius-md)`。禁止裸 `#F74346`、`padding: 18px`、`border-radius: 10px`，禁止模板里写 `style="..."`。
2. **不跟组件库打架**：改主题只改组件库自己的变量（TDesign `--td-*`、Element Plus `--el-*`）；禁止新增 `:deep()` 穿透，禁止 `!important`。组件不满足需求就在项目内包一层，不在页面里硬压。
3. **先规范后页面**：项目根没有 `DESIGN.md` 就先建，且以它为准；没有规范不许开始写页面。

#### 7.2 动手前 30 秒
- 读项目根 `DESIGN.md`（色彩/间距/圆角/字号/组件规范）；不存在就 `pwsh ~/.aiglobal/ui-kit/init.ps1 -Project <项目路径>` 生成骨架。
- 体检存量：`python ~/.aiglobal/ui-kit/audit.py <项目路径>`（扫全部 `--scan D:\MyCode`）。得分 <60 说明存量脏，只改当前这一屏，禁止顺手全局重构。

#### 7.3 写完必查
- `npx stylelint "src/**/*.{vue,less}"`：本次新增的裸值与 `!important` 必须为 0。
- 五态齐全：空态、加载态、错误态、超长文本、超多数据。
- 同一动作全站只有一个名字（"保存"就是"保存"，不混"确定/提交/确认"）。
- 截图自查：playwright 截桌面 + 手机宽度各一张，看过再交付。

#### 7.4 禁止清单（AI 味来源）
渐变文字、紫蓝渐变按钮、毛玻璃、emoji 当图标、假状态徽章与闪烁小圆点、卡片套卡片超过两层、左侧彩色竖条当强调、所有元素同一个圆角、编造数据冒充真实、"现代化/简洁/优雅"这类空话、"以上就是…"式结尾。

#### 7.5 设计 skill 的定位
- `design-taste-frontend` 定视觉方向、`/baoyu-design` 出 HTML 原型、`/ui-ux-pro-max` 查配色字体、`playwright` 截图验收 —— 都是"怎么更好看"的辅助。
- 它们**不能替代** 7.1 的铁律与 lint 守卫；多套设计理念在场时一律以 `DESIGN.md` 为准。
- `impeccable`、`hallmark`、`ui-ux-pro-max` 保持显式 `/` 调用，同一任务只用一个。

#### 7.6 自适应布局（防右侧裁切）
- 断点只认 CSS 视口 `window.innerWidth`，不认显示器物理分辨率或截图像素宽。Windows 150% 缩放下 1920 物理屏只有 1280 CSS 宽；把 1366 当"笔记本宽度"会让这类机器全部误判成窄屏。
- 侧栏/菜单默认常显：`>=1280` 必须保留完整菜单，只有 `<1280` 才允许自动折叠成图标栏，且汉堡可手动展开。禁止用"1280–1365 自动折叠"给表格腾位置，那只是把表格溢出换成导航消失。
- 布局链每层都要能收缩：flex 主列写 `flex: 1 1 0; width: 0; min-width: 0; max-width: 100%`；内容区与页面根写 `width: 100%; max-width: 100%; min-width: 0`。
- grid 一律用 `repeat(n, minmax(0, 1fr))`；grid/flex 子项补 `min-width: 0`，禁止子项按内容最小宽度把整页顶宽。
- 表格先做列宽预算：`Σ(min-width) + 左右单元格 padding + 边框 <= 最小支持视口下的内容区宽度`。超预算按顺序处理：合并从属字段为双行主副信息 → 下沉到详情抽屉 → 减列；禁止把列压到文字截断，禁止靠横向滚动把操作列甩到屏幕外。
- `el-table` 的 `width: 100%` 只表示跟随容器；每列 `min-width` 是硬下限，总和超了照样溢出。操作列不要默认 `fixed="right"`，它会盖住下方列；先消掉溢出，确实需要横向滚动时才固定。
- 验收按 CSS 视口量 1280、1366、1440、1920，并各看 125%/150% 缩放：`document.body.scrollWidth <= window.innerWidth`；侧栏宽度是否符合断点；`table.scrollWidth === table.clientWidth`；最后一列右边界不超出容器；表头不换行、无隐藏列。截图右边缘裁切或被按钮遮挡一律不算通过。
- 自动门禁：`node "$HOME/.aiglobal/ui-kit/layout-gate/audit.mjs" --config ui-layout.json`，有 FAIL 不许交付；`--inject-overflow` 只用于自检门禁是否真的能抓到溢出。配置、自检、自动登录见 `$HOME/.aiglobal/ui-kit/layout-gate/README.md`。
- 弹窗正文禁止底部横向滚动条：`.ant-modal-body { overflow-x: clip }` 收掉 Ant 栅格负 gutter 的 8px 透明溢出；弹窗宽度按内容分级（480–560 确认/简单 2×2，560–720 常规双列，820–960 复杂表单），不要为消滚动条一味加宽。
- 禁止只靠 `overflow: hidden` 遮住溢出；先修宽度链，遮罩只能兜底。

#### 7.7 样式与组件守卫（存量基线）
- 已有项目先接"存量基线"：stylelint 只抓裸色、裸 px、裸字号、圆角、间距、`!important`，违规按"文件 + 规则 + 该行声明文本"生成指纹，基线内放行，新增即失败。
- 同时统计模板内联 `style=` 与直写 `<el-table>` 的文件数/处数，只降不升；能复用列表组件就走组件，不在页面里各拼一套工具栏和表格。
- 基线是债务清单，不是许可证：清一页下调一次；禁止用 `--update-baseline` / `ui:baseline` 把新违规洗成存量。
- 交付前同时跑布局门禁与样式守卫：任一 FAIL 都不算完成。没有现成脚本时，用 `~/.aiglobal/ui-kit/init.ps1` 生成配置，再补基线比较。
