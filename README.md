# 尤湖沿影视仓

本仓库是尤湖沿影视仓唯一开发仓库，固定在 `main` 分支，统一维护 TV 电视版、Android 手机版和平板版。三个版本属于同一个 APP 产品，共用核心代码与品牌资源，分别适配设备界面并独立构建 APK。

## 当前应用基线与上游整合策略

当前可运行的应用工程仍以 **LuckyWDGS/YingShiCang 3.9.2** 为主应用基线；后续功能开发优先从 TVBoxOSC 代码谱系复用成熟实现，不整仓覆盖当前工程，避免破坏尤湖沿已有品牌、三端适配、签名和发布链路。

TVBoxOSC 相关上游按以下角色跟踪：

- **q215613905/TVBoxOS**：https://github.com/q215613905/TVBoxOS
  - TVBoxOSC 开发版的重要核心源码来源；当前核对的上游提交为 `89ec1b7504426b3ff5e9d0996c3bbf50c9d2eff0`。
  - 优先评估弹幕、Python/Java 爬虫运行时、JarLoader、配置解析、代理、播放流程和兼容性修复。
  - 仓库许可证为 AGPL-3.0；实际采用代码时必须保留版权、许可证和对应源代码。
- **takagen99/Box**：https://github.com/takagen99/Box
  - TVBoxOSC 构建记录明确列出的另一项上游来源；当前核对提交为 `258a5fef61578869ae905ca230bdde9e99fc19a8`。
  - 按具体文件和功能评估复用，不整仓覆盖。
  - 仓库包含 AGPL-3.0 许可证；集成前逐项核对文件来源及版权声明。
- **j4Uq/TVBoxOSC**：https://github.com/j4Uq/TVBoxOSC
  - 用于追踪 TVBoxOSC 的构建记录、发布版本和上游引用关系，不把它误认为所有代码的唯一原始仓库。
  - 其 README 明确列出 q215613905/TVBoxOS 与 takagen99/Box 两个来源。
- **CatVodTVOfficial/TVBoxOSC**：https://github.com/CatVodTVOfficial/TVBoxOSC
  - 原始 TVBoxOSC 项目，仓库目前已归档；保留来源记录，按需参考。

同步策略：先锁定上游提交，再比较现有工程，逐项移植可兼容的功能和修复；每次合并必须检查三端构建、播放器/Media3/MPV/FFmpeg、Python 与 JarLoader 运行时、配置兼容性及许可证。不得把上游 APK 当作尤湖沿正式发布包，也不得将更新导向上游下载页。

### 已移植的 TVBoxOSC 兼容点
- 在 `app/src/main/java/com/fongmi/android/tv/api/loader/JarLoader.java` 中增加可选 `startGoProxy(Context)` 插件入口：在常规 `Init.init(Context)` 成功后调用；没有该方法的普通插件不受影响，插件自行启动失败也不会阻断正常 Jar 加载。
- 当前 JarLoader/PyLoader/DanmakuApi 已有独立的失败隔离、缓存、取消处理、请求超时与响应大小限制；不以 TVBoxOSC 较旧实现覆盖这些更完善的现有实现。
- Fontconfig 原下载端点在 CI 返回 Anubis HTML，已将 MPV Android 补丁改为从 Skia 的 Fontconfig 上游镜像检出 2.18.3 对应不可变提交 `0f236723a3c26bd9745e32ba2b3ee21e5f809295`，并更新补丁 SHA-256 锁。该修复仍需通过正式构建流水线验证。

## 其他上游与许可证

- **LuckyWDGS/YingShiCang**：https://github.com/LuckyWDGS/YingShiCang
  - 当前主应用工程基线：3.9.2。
  - 原始许可证：GPL-3.0（见 `LICENSE.md`）。
- **XiaochangXu/AVBox**：https://github.com/XiaochangXu/AVBox
  - 评估其 Compose / Material 3 界面、共享模块、源管理及可复用功能。
  - 上游声明许可证：AGPL-3.0（见 `LICENSE-AVBOX.md`）。

各上游代码、依赖和衍生部分须逐项核对许可证及版权声明。TVBoxOS 与 AVBox 的 AGPL-3.0 许可义务必须纳入最终组合工程的发布审查；不得只保留许可证文件而遗漏对应源代码、修改声明或来源归属。

## 三个设备版本

1. **TV 电视版**：原生电视横屏布局，适配电视盒子和 Android TV；遥控器 D-pad 焦点导航优先，不使用手机界面简单旋转代替。
2. **手机版**：面向触屏操作，适配手机竖屏与横屏。
3. **平板版**：独立的大屏多栏布局，适配平板横屏与竖屏。

三个版本在本仓库同一项目内维护，不拆仓库、不另建开发分支。TV 设置页以用户提供的电视横屏截图为界面参考。

## 产品要求

- 纯净版，不预置影视源、直播源或第三方资源地址。
- 保留并融合适用的 TVBox 配置、直播、点播、播放器和解码能力。
- 规划手机与电视局域网配对、设备管理、接着看、播放进度合并、配置同步及投屏。
- 评估 Android 6.0 兼容性；上游依赖及 API 尚未完成兼容改造和实机验证前，不承诺支持。
- 使用尤湖沿影视仓自有名称、图标和品牌资源；保留上游必要版权和许可证声明。

## 赞赏支持

APP 设置中提供独立的「赞赏支持」入口，展示主网站原有的「华明辉赞赏码」。图片使用 `app/src/main/assets/reward.png` 原图，不拆分、不重制、不替换为上游捐赠码，也不拆成微信或支付宝收款码。

原图来源：https://github.com/huqingci1234/hmh-share/blob/main/reward.png

## 当前发布版本

- 下一正式发布版本：**6.9.6**（versionCode 140，Release 标签 `v6.9.6`）。
- `3.9.2` 仅保留为 LuckyWDGS/YingShiCang 上游主应用基线版本，不再作为尤湖沿应用的对外版本号。

## 构建状态

已将 YingShiCang 3.9.2 主应用工程纳入本仓库，包含 TV 播放与配置界面、Media3 / MPV / FFmpeg 原生构建、手机版触屏界面、三端独立构建变体及赞赏码原图。AVBox 和 TVBoxOS 参考源码按目录保留；后续将优先把 TVBoxOSC 上游中经审查的成熟功能移植到当前工程。三端 APK 仍须通过正式签名构建、设备版本更新清单校验和 GitHub Release 验证后，才视为正式可用版本。
