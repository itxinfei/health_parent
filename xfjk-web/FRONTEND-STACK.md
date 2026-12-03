# 前端技术栈定版与升级台账（xfjk-web）

> 全局定版真源：`D:\MyCode\部署手册-中间件与数据.md` §2.2（2026-12-02 冻结，npm registry 逐项实测）
> 本文件记录：本项目当前版本 -> 基线差距 -> 升级进度。做一半失忆时先读这份。

## 一、定版基线（全系列 Vue 3 前端唯一口径）

| 组件 | 定版 | 组件 | 定版 |
| --- | --- | --- | --- |
| vue | **3.5.46** | vue-router | **5.6.0** |
| vite | **8.4.1** | @vitejs/plugin-vue | **6.1.1** |
| pinia | **4.1.0** | typescript | **6.0.3** |
| vue-tsc | **3.3.14** | @types/node | **26.6.11** |
| element-plus | **2.14.9**（基线） | eslint | **10.16.0** |
| @vue/compiler-sfc | **3.5.46**（须与顶层 vue 同版） | | |

## 二、本项目当前版本 -> 基线差距（2026-12-03 实测升级后）

- [x] vue 3.5.30 -> **3.5.46**（RuoYi 血统，npm build 验证）
- [x] vue-router 5.0.3 -> **5.6.0**（peer vue ^3.5.0 实测满足 3.5.46）
- [x] pinia 3.0.4 -> **4.1.0**（3->4 跨大版本，peer vue 3.5.11+ 实测满足）
- [x] element-plus 2.13.5 -> **2.14.9**
- [x] @vitejs/plugin-vue 6.0.4 -> **6.1.1**
- [x] @vue/compiler-sfc 3.5.30 -> **3.5.46**（与顶层 vue 同版，xfjy 教训）
- [x] typescript ~5.9.3 -> **6.0.3**（tsconfig 同步 ignoreDeprecations: 6.0）
- [x] vite 7.3.2 -> **8.4.1**
- [ ] eslint 9.39.1 -> 10.16.0（跨大版本，留专项）
- [ ] sass ^1.83.0 -> 1.108.2（留专项）
- [ ] vue-i18n 11.3.0 与 @intlify 配套核对（留专项）

## 三、升级铁律

1. 一次一队，改完 npm build 验证再进下一队
2. 全部精确版本号（本项目存量价值在 RuoYi 兼容，^ 写法保留但版本值追上基线）
3. RuoYi 血统注意 vue-i18n/@intlify 双版本风险（xfjy AGENTS.md §7.3 教训）
