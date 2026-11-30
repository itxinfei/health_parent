# 心飞健康 · 设计规范（DESIGN.md）

本文件是 xfjk 仓库内所有页面与站点的唯一视觉真源。页面只用下面的 token，禁止裸色值与裸尺寸。

## 色彩

| Token | 值 | 用途 |
|---|---|---|
| `--brand` | `#E1642B` | 品牌橙（取自 `docs/brand/banner.png`） |
| `--brand-dark` | `#C2511D` | 悬停 / 加深 |
| `--brand-text` | `#C2511D` | 文字链接 |
| `--accent` | `#F5B921` | 强调黄（仅用于关键数字、徽标点缀） |
| `--text-body` | `#2B2F36` | 正文 |
| `--text-muted` | `#5C636E` | 次要文字 |
| `--text-invert` | `#FFFFFF` | 反白 |
| `--surface-page` | `#FFFFFF` | 页面底色 |
| `--surface-subtle` | `#F7F8FA` | 次级面 |
| `--border-soft` | `#E5E7EB` | 描边 |
| `--surface-code` | `#14181F` | 代码块底 |
| `--text-code` | `#E6E8EC` | 代码字 |
| `--state-success` | `#2BA471` | 成功 |
| `--state-warning` | `#B45309` | 警告 |
| `--state-error` | `#B91C1C` | 错误 |

## 间距

4 / 8 / 12 / 16 / 24 / 32 / 48 / 64（`--space-1` ~ `--space-8`）。

## 圆角

卡片 12（`--radius-lg`）、输入与按钮 6（`--radius-md`）、标签 4（`--radius-sm`）。

## 字号

sm 13 / base 15 / lg 18 / xl 24 / 2xl 36。字体族：`"PingFang SC", "Microsoft YaHei UI", "Microsoft YaHei", system-ui, sans-serif`。

## 组件规范

- 按钮：主按钮实心 `--brand` 反白；次按钮描边。同一动作全站同名（"保存"就是"保存"）。
- 表格：列宽先做预算，不把列压到截断；操作列不默认 `fixed="right"`。
- 状态：成功 / 警告 / 错误用对应 token，不用闪烁圆点与假徽章。
- 五态齐全：空态、加载态、错误态、超长文本、超多数据。
- 禁止：渐变文字、紫蓝渐变、毛玻璃、emoji 图标、卡片套卡片超两层、左侧彩色竖条。

## 站点资源

- `docs/site/` 是官网发布源，自包含（图片本地引用）。
- 布局断点按 CSS 视口：`>=1280` 侧栏常显，`<1280` 才允许折叠。
