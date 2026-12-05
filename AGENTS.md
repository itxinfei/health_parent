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
设计 skill（design-taste-frontend / baoyu-design 等）只定视觉方向，替代不了下面三条铁律；多套设计理念在场时以项目根 `DESIGN.md` 为准。impeccable / hallmark / ui-ux-pro-max 显式 `/` 调用，同一任务只用一个。

#### 7.1 三条铁律（不可协商）
1. 只用 token，不写字面量：颜色 `var(--brand)`、间距 `var(--space-4)`、圆角 `var(--radius-md)`。禁止裸 `#F74346`、`padding: 18px`、`border-radius: 10px`，禁止模板里写 `style="..."`。
2. 不跟组件库打架：TDesign 覆盖 `--td-*`、Element Plus 覆盖 `--el-*`；禁止新增 `:deep()` 穿透和 `!important`。组件不满足需求就在项目内包一层，不在页面里硬压。
3. 先规范后页面：项目根没有 `DESIGN.md` 就先建，没有规范不许写页面。

#### 7.2 动手前 30 秒
- 读项目根 `DESIGN.md`；不存在就 `pwsh ~/.aiglobal/ui-kit/init.ps1 -Project <项目路径>` 生成骨架。
- 体检：`python ~/.aiglobal/ui-kit/audit.py <项目路径>`；得分 <60 说明存量脏，只改当前这一屏，禁止顺手全局重构。

#### 7.3 写完必查
- `npx stylelint "src/**/*.{vue,less}"`：本次新增的裸值与 `!important` 必须为 0。
- 五态齐全：空态、加载态、错误态、超长文本、超多数据。
- 同一动作全站一个名字（「保存」就是「保存」，不混「确定/提交/确认」）。
- playwright 截桌面 + 手机宽度各一张，看过再交付。

#### 7.4 AI 味禁止清单
渐变文字、紫蓝渐变按钮、毛玻璃、emoji 当图标、假状态徽章与闪烁小圆点、卡片套卡片超过两层、左侧彩色竖条当强调、所有元素同一个圆角、编造数据冒充真实、「现代化/简洁/优雅」空话、「以上就是…」式结尾。

#### 7.6 自适应布局（防右侧裁切）
- 断点看 CSS 视口 `window.innerWidth`，不认显示器物理分辨率。Win11 150% 缩放下 1920 物理屏只有 1280 CSS 宽，别按物理分辨率判断。
- `>=1280` 侧栏菜单必须完整常显，只有 `<1280` 才允许折叠成图标栏且汉堡可手动展开。禁止为表格挤掉导航。
- 布局链每层都能收缩：flex 主列 `flex: 1 1 0; width: 0; min-width: 0; max-width: 100%`；内容区与页面根 `width: 100%; max-width: 100%; min-width: 0`。
- grid 一律 `repeat(n, minmax(0, 1fr))`；grid/flex 子项补 `min-width: 0`。
- 表格先做列宽预算：各列 min-width 之和 + 单元格 padding + 边框 ≤ 最小支持视口下的内容区宽。超预算按顺序处理：合并从属字段为双行主副信息 → 下沉详情抽屉 → 减列。禁止把列压到文字截断，禁止靠横向滚动把操作列甩出屏幕。
- `el-table` 每列 min-width 是硬下限，总和超了照样溢出；操作列不默认 `fixed="right"`（会盖住下方列）。
- 验收按 1280 / 1366 / 1440 / 1920 四档，各看 125% / 150% 缩放：`document.body.scrollWidth <= window.innerWidth`；`table.scrollWidth === table.clientWidth`；最后一列右边界不超出容器；表头不换行、无隐藏列。截图右边缘裁切或被按钮遮挡一律不算通过。
- 门禁：`node "$HOME/.aiglobal/ui-kit/layout-gate/audit.mjs" --config ui-layout.json`，FAIL 不许交付。
- 弹窗正文禁止底部横向滚动条：`.ant-modal-body { overflow-x: clip }`。弹窗宽度按内容分级，不要为消滚动条一味加宽。
- 禁止只用 `overflow: hidden` 罩溢出，先修宽度链，罩只能兜底。

#### 7.7 样式与组件守卫（存量基线）
- stylelint 只抓裸色、裸 px、裸字号、圆角、间距、`!important`，违规按「文件 + 规则 + 该行声明」生成指纹，基线内放行，新增即失败。
- 范式内联 `style=` 与直写 `<el-table>` 的数量只降不升，能复用列表组件就走组件。
- 基线是债务清单不是许可证：清一页下调一次；禁止用 `--update-baseline` 把新违规洗成存量。

#### 7.8 整屏页垂直居中（登录 / 404 / 空态）
- 全屏分栏（左品牌右表单）时两栏各自独立居中：栏内内容用 flex/grid 居中（`justify-content: center` 或 `place-self: center`）。
- 禁止 `position: absolute` 硬顶坐标（`top: 44%; margin-top: -100px` 这类）——字号或内容一变就偏。
- 内容块写 `min-height` + 自适应，禁止写死 `height: 440px`——多租户、验证码、语言切换任何开关打开就会溢出被裁。
- 居中容器外面再包一层 `margin-block: auto` 的内层：空间为正自动均分居中，为负回落顶部，不会被裁。
- 矮屏 `@media (max-height: 760px)` 收紧间距与装饰，不缩字号。
- 验收：Playwright 量 `getBoundingClientRect()`，内容块中心 = 所属栏中心，误差 ≤ 2px；1920×1080 / 1440×900 / 1366×768 / 390×844 四档都量，「看着还行」不算过。
- 模板复制到新项目必须重新量（事故留档：心飞呼叫左栏内容下空 470px；xfqx 表单偏低 40px 且内容一多就溢出）。

# 8. 冻结快照（支付技术栈锁定 + 技术栈版本基线）
改 pom 版本、改支付接入、改中间件镜像 tag 前：先读同目录 `版本基线.md` 并按其中「取证方式」实测，不凭记忆、不按其他组件版本号类推。改它之后跑 `sync-rules.ps1` 分发。
