# AGENTS.md

## 项目身份
- 产品名称：影视仓。
- 唯一开发仓库：`huqingci1234/youhuyan-blog`，固定使用 `main` 分支。
- 三个独立构建变体：Android TV（leanback）、手机（mobile）、平板（tablet）。
- 保留用户确认的原版影视仓 LOGO、名称和界面布局；不得擅自重绘或改名。
- 保持纯净空壳，不预置影视源、直播源或第三方资源地址。

## 上游代码策略
- 当前主应用工程基线仍为 LuckyWDGS/YingShiCang 3.9.2；不得直接整仓覆盖或重置现有项目。
- 后续功能移植优先研究 TVBoxOSC 代码谱系：
  - q215613905/TVBoxOS，基准提交 `89ec1b7504426b3ff5e9d0996c3bbf50c9d2eff0`；
  - takagen99/Box，基准提交 `258a5fef61578869ae905ca230bdde9e99fc19a8`；
  - j4Uq/TVBoxOSC 用于追踪构建记录与发布版本；
  - CatVodTVOfficial/TVBoxOSC 为已归档的原始来源。
- 优先复用弹幕、Python/Java 运行时、JarLoader、配置解析、代理、播放流程及稳定性修复；每项功能先做代码差异、依赖、兼容性和许可证审查，再移植到现有应用。
- 已移植 TVBoxOSC 的可选 `startGoProxy(Context)` 插件入口：在常规 Jar Init 成功后尝试调用；无此方法时保持兼容，启动异常不得阻断普通 Jar 加载。
- 不得用较旧上游 JarLoader/PyLoader/DanmakuApi 覆盖当前已有更完整的失败隔离、取消、缓存及响应限制实现。
- TVBoxOS 和 AVBox 含 AGPL-3.0 许可义务；必须保留版权/许可证、修改声明，并按许可证要求提供对应完整源码。不得把未经核实的代码混合后直接发布。
- AVBox 与其他上游只按实际集成范围保留来源和许可证声明。
- 不得把上游 APK 当作尤湖沿正式发布包，也不得让应用更新跳转上游 APK。

## 技术与发布
- 所有上游同步必须保留尤湖沿定制、品牌资源、设备适配和更新渠道。
- Release 必须使用既有正式签名证书；不得提交或输出 keystore、密码、GitHub Secrets 或 .env 内容。
- 发布到本仓库自己的 GitHub Releases；不得发布到上游仓库。
- 不预置任何影视源。
- 任何上游合并不得擅自删除 Media3、MPV、FFmpeg、Python、MD5、三端构建或现有赞赏码功能。
- 正式发布前必须通过三端测试、正式签名校验和发布附件验证。

## 当前版本
- Current version is 3.9.2 / versionCode 139 (tag v3.9.2).
