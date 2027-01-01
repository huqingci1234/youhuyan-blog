# AGENTS.md

## 项目身份
- 产品名称：影视仓。
- 唯一开发仓库：`huqingci1234/youhuyan-blog`，固定使用 `main` 分支。
- 三个独立构建变体：Android TV（leanback）、手机（mobile）、平板（tablet）。
- 保留用户确认的原版影视仓 LOGO、名称和界面布局；不得擅自重绘或改名。
- 保持纯净空壳，不预置影视源、直播源或第三方资源地址。

## 技术与发布
- 当前上游基线：LuckyWDGS/YingShiCang 3.9.2；AVBox、TVBoxOSC 等仅按实际集成范围保留来源和许可证声明。
- 所有上游同步必须保留尤湖沿定制、品牌资源、设备适配和更新渠道，不得把更新导向上游 APK。
- Release 必须使用既有正式签名证书；不得提交或输出 keystore、密码、GitHub Secrets 或 .env 内容。
- 发布到本仓库自己的 GitHub Releases；不得发布到上游仓库。
- 不预置任何影视源。

## 当前版本
- Current version is 3.9.2 / versionCode 139 (tag v3.9.2).
