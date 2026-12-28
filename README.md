# Doki

[中文](#中文) · [English](#english)

<img width="1254" height="1254" alt="Doki" src="https://github.com/user-attachments/assets/099c0077-29a6-4fe1-b04f-53ea3b7ac0e6" />

随节日变换的主题彩蛋 · Festival decorations that follow the date

<img width="1260" height="2800" alt="Today" src="https://github.com/user-attachments/assets/924abd91-24a9-47a3-8026-51189fec1e66" />
<img width="1260" height="2800" alt="Diary" src="https://github.com/user-attachments/assets/e2e91c9c-038d-47d3-89ef-23a5023ad59c" />
<img width="1260" height="2800" alt="Me" src="https://github.com/user-attachments/assets/ebab326e-0212-4627-ba01-1133f59b1d2c" />

编辑页面 · Editing a page

<img width="2800" height="1260" alt="Editor" src="https://github.com/user-attachments/assets/5f1f6591-0d8b-4ac0-bf10-89811dcf02fc" />

## 中文

Doki 是一款原生 Android 手帐与日记应用。天气氛围、液态玻璃和 Vulkan 立体书本放在同一套界面里，记录留在这台手机上。

底栏有三个页面，标签与应用内文字一致：

| 标签 | 内容 |
| --- | --- |
| **Today** | 当天日期、英文星期、节日装饰，以及基于当前位置的 Open-Meteo 天气。可下拉刷新。展示城市、天气描述、气温、体感、湿度、风和降水。 |
| **日记** | 书架上的「手帐」和「日记」。立体书本用 Vulkan 绘制。支持翻页、手写与键盘输入、封面、纸页壁纸、素纸 / 横线 / 点阵 / 方格 / 五线谱、钢笔铅笔马克笔等笔触、橡皮、胶带、贴纸、拼贴、图片、回收站，以及书册备份、导入、PNG 与 PDF 导出。 |
| **Me** | 仅自己可见的动态、头像和用户名。可在日间与夜间外观之间切换。设置里可以选择背景照片，或调节液态玻璃。 |

节日和节气会装饰 Today、日记和 Me，它们不是单独的底栏页面。日记、动态和照片保存在这台手机上。查询天气时，当前位置的经纬度会发送给 Open-Meteo。本应用没有自己的账号或上传服务。

Paper（FiftyThree / WeTransfer）的书架与翻页，以及 iOS 的工具和系统材质，只作为视觉研究。本仓库不包含这些产品的源码、字体、参考视频或原图。

### 运行要求

- Android 13 及以上（`minSdk 33`），`compileSdk` / `targetSdk` 为 36。
- 设备需要 Vulkan 1.0（`android.hardware.vulkan.version` 0x00400000，清单中为必需）。没有 Vulkan 的设备无法安装。
- 原生库只提供 `arm64-v8a` 与 `x86_64`。32 位 ARM 和 32 位 x86 不在构建范围内。
- JDK 17 或更高版本。工程字节码目标是 17；持续集成使用 Temurin 21。
- Android SDK Platform 36、Build-Tools 36.0.0。
- Android NDK **27.2.12479018** 与 CMake **3.22.1**。日记的立体书本由 `feature/diary/src/main/cpp` 编译。

在仓库根目录的 `local.properties` 中设置 SDK 路径（此文件已被 git 忽略）：

```properties
sdk.dir=/path/to/Android/Sdk
```

### 构建与测试

```bash
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
./gradlew :app:testDebugUnitTest :domain:test :core:theme:test :feature:diary:testDebugUnitTest
```

`assembleDebug` 使用 Android 调试证书。`assembleRelease` 会压缩并收缩资源。没有配置下方的发布证书时，release 包是**未签名**的，不会再用调试证书冒充发布签名。持续集成里的 release 产物同样如此，除非在环境中提供证书。

版本号在 `app/build.gradle.kts` 的 `versionName` 与 `versionCode`。

### 发布签名

任选一种方式，三项来源按这个顺序读取，互不混用：环境变量，然后是 `keystore.properties`，然后是 `local.properties` 里的 `doki.*`。某一处只要写了任意一项，其余项也必须完整，并且证书文件必须存在。不要把证书或口令提交到 git。`*.jks`、`*.keystore`、`keystore.properties` 和 `local.properties` 已在 `.gitignore` 中。示例字段见 [`keystore.properties.example`](keystore.properties.example)。

环境变量：

```bash
export DOKI_STORE_FILE=/absolute/or/repo-relative/release.jks
export DOKI_STORE_PASSWORD=...
export DOKI_KEY_ALIAS=doki
export DOKI_KEY_PASSWORD=...
```

`keystore.properties`（相对路径从仓库根目录算起）：

```properties
storeFile=release.jks
storePassword=...
keyAlias=doki
keyPassword=...
```

或写在 `local.properties`：

```properties
doki.storeFile=release.jks
doki.storePassword=...
doki.keyAlias=doki
doki.keyPassword=...
```

可以这样生成一把仅供本地发布使用的证书：

```bash
keytool -genkeypair -v -keystore release.jks -alias doki -keyalg RSA -keysize 2048 -validity 10000
```

### 许可、素材与数据

- 自有代码使用 [Apache-2.0](LICENSE)。第三方代码保留原许可，见 [引用与许可说明](THIRD_PARTY_NOTICES.md)。
- 公开仓库中的位图是占位图，说明见 [素材说明](ASSETS.md)。
- 天气数据来自 [Open-Meteo](https://open-meteo.com/)。应用内天气卡片带有 Open-Meteo 署名。
- 安装包可从 [Releases](https://github.com/yqing4083-eng/Doki/releases) 下载。

## English

Doki is a native Android journal. Weather, liquid glass and a Vulkan book share one interface, and what you write stays on the device.

The bottom bar has three tabs. The labels below are the strings shown in the app:

| Label | What it contains |
| --- | --- |
| **Today** | The date, an English weekday, festival decoration, and Open-Meteo weather for the current location. Pull to refresh. The card shows the city, description, temperature, feels-like temperature, humidity, wind and precipitation. |
| **日记** | A shelf of scrapbooks (手帐) and diaries (日记). The book is drawn with Vulkan. It includes page turns, handwriting and keyboard entry, covers, paper wallpapers, plain / lined / dotted / grid / music paper, fountain, pencil, marker and other brushes, an eraser, tape, stickers, collages, photos, a recycle bin, journal backup and import, and PNG and PDF export. |
| **Me** | Private posts, an avatar and a display name. Switch between day and night appearance. Settings can pick a background photo or tune the liquid-glass material. |

Festivals and solar terms decorate Today, 日记 and Me. They are not a separate tab. Journals, posts and photos stay on the phone. A weather refresh sends the current latitude and longitude to Open-Meteo. The app has no account system and no upload service of its own.

The shelf and page turns of Paper (FiftyThree / WeTransfer), and the tools and system materials of iOS, are visual research. This repository does not include those products' source, fonts, reference videos or original artwork.

### Requirements

- Android 13 or newer (`minSdk 33`). `compileSdk` and `targetSdk` are 36.
- Vulkan 1.0 is required (`android.hardware.vulkan.version` 0x00400000). A device without Vulkan cannot install the app.
- Native libraries are built for `arm64-v8a` and `x86_64` only. 32-bit ARM and 32-bit x86 are not included.
- JDK 17 or newer. Bytecode targets 17. Continuous integration uses Temurin 21.
- Android SDK Platform 36 and Build-Tools 36.0.0.
- Android NDK **27.2.12479018** and CMake **3.22.1**. The book is compiled from `feature/diary/src/main/cpp`.

Point `local.properties` at the SDK. That file is gitignored:

```properties
sdk.dir=/path/to/Android/Sdk
```

### Build and test

```bash
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
./gradlew :app:testDebugUnitTest :domain:test :core:theme:test :feature:diary:testDebugUnitTest
```

`assembleDebug` is signed with the Android debug certificate. `assembleRelease` minifies and shrinks resources. Without the release keystore below, the release package is **unsigned**. It does not fall back to the debug certificate. The release artifact produced in continuous integration is unsigned unless those secrets are provided to the job.

`versionName` and `versionCode` live in `app/build.gradle.kts`.

### Release signing

Use one source. They are read in this order and are not mixed: environment variables, then `keystore.properties`, then the `doki.*` keys in `local.properties`. If any field in a source is set, every field must be set and the keystore file must exist. Do not commit the keystore or the passwords. `*.jks`, `*.keystore`, `keystore.properties` and `local.properties` are listed in `.gitignore`. Placeholder field names are in [`keystore.properties.example`](keystore.properties.example).

Environment variables:

```bash
export DOKI_STORE_FILE=/absolute/or/repo-relative/release.jks
export DOKI_STORE_PASSWORD=...
export DOKI_KEY_ALIAS=doki
export DOKI_KEY_PASSWORD=...
```

`keystore.properties` (paths are relative to the repository root):

```properties
storeFile=release.jks
storePassword=...
keyAlias=doki
keyPassword=...
```

Or `local.properties`:

```properties
doki.storeFile=release.jks
doki.storePassword=...
doki.keyAlias=doki
doki.keyPassword=...
```

A local release key can be created with:

```bash
keytool -genkeypair -v -keystore release.jks -alias doki -keyalg RSA -keysize 2048 -validity 10000
```

### License, assets and data

- Project code is [Apache-2.0](LICENSE). Third-party code keeps its own licenses. See [notices](THIRD_PARTY_NOTICES.md).
- Bitmaps in the public tree are placeholders. See [asset notes](ASSETS.md).
- Weather data comes from [Open-Meteo](https://open-meteo.com/). The weather card credits Open-Meteo.
- Packages are published on [Releases](https://github.com/yqing4083-eng/Doki/releases).
