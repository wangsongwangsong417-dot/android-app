# Hello World 安卓应用 — 技术文档

> **文档版本**：1.0  
> **最后更新**：2025-03-20  
> **应用定位**：启动后于屏幕主界面显示「Hello World」的极简演示应用。

---

## 源码工程与构建（与本仓库一致）

| 项 | 说明 |
|----|------|
| **包名 / applicationId** | `com.helloworld.android` |
| **入口** | `app/src/main/java/com/helloworld/android/MainActivity.kt`，Jetpack Compose 居中显示 `Hello World` |
| **最低系统** | minSdk **24**，targetSdk **35** |
| **JDK** | 构建请使用 **JDK 17 或 21**；默认 JDK **25** 可能导致 Gradle 配置阶段报错，见 `gradle.properties` 说明 |
| **Android SDK** | 复制 `local.properties.example` 为 `local.properties` 并设置 `sdk.dir` |

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17 2>/dev/null || /usr/libexec/java_home -v 21)
./gradlew assembleDebug
# 输出 APK：app/build/outputs/apk/debug/app-debug.apk
```

---

## 一、项目概述

### 1.1 背景与目标

本项目为入门/演示级 **Android 原生应用**，核心目标如下：

| 项 | 说明 |
|----|------|
| **功能范围** | 仅包含单一主界面，全屏或常规 Activity 中展示文本「Hello World」 |
| **非目标** | 不实现网络、数据库、复杂导航、多模块业务 |
| **交付物** | 可调试安装的 APK / 用于上架的 AAB、签名密钥管理说明、发布记录 |

### 1.2 用户故事（验收口径）

1. 用户安装应用在设备上点击图标启动。  
2. 应用正常进入主界面，无崩溃。  
3. 界面可见明确文案：**Hello World**（大小写与文案可随设计微调，默认 `Hello World`）。

### 1.3 推荐技术栈摘要

- **语言**：Kotlin（官方推荐，与 Android 生态一致）  
- **最低 SDK**：建议 API 24（Android 7.0）及以上，可按团队规范调整  
- **UI**：Jetpack Compose *或* 传统 `TextView` + XML 布局（文档两套均说明取舍）  
- **构建**：Gradle（Android Gradle Plugin）  

---

## 二、技术架构设计

### 2.1 逻辑架构

本应用为 **单 Activity、单界面** 结构，无后端、无持久化，逻辑极简：

```
┌─────────────────────────────────────┐
│           Android 系统 / Launcher     │
└─────────────────┬───────────────────┘
                  │ 启动 Intent
┌─────────────────▼───────────────────┐
│  MainActivity（唯一入口 Activity）    │
│  └── UI 层：Text / 可组合项显示文案   │
└─────────────────────────────────────┘
```

### 2.2 模块与目录约定（建议）

```
android-app/
├── app/
│   ├── src/main/
│   │   ├── AndroidManifest.xml    # 声明 LAUNCHER Activity
│   │   ├── java/.../MainActivity.kt
│   │   └── res/                    # 若使用 XML 布局则含 layout/
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

### 2.3 关键技术选型对比

| 方案 | 优点 | 适用场景 |
|------|------|----------|
| **Jetpack Compose** | 声明式 UI、与 Kotlin 一致、Google 主推 | 新项目、学习现代 Android |
| **XML + TextView** | 资料多、直观 | 极简界面、团队仍偏传统 |

**Manifest 要点**：`MainActivity` 必须配置 `MAIN` + `LAUNCHER` 的 `intent-filter`，否则桌面无图标。

### 2.4 安全与权限

- 本演示 **无需** 危险权限（相机、定位、存储等）。  
- 发布前在 `AndroidManifest.xml` 中确认未声明多余权限，减少商店审核与隐私问卷负担。

### 2.5 构建与依赖

- 使用 **官方 Android Gradle Plugin**，依赖从 **Google Maven / Maven Central** 解析。  
- 固定 **AGP 与 Gradle** 版本组合，见 [Android Gradle Plugin 发行说明](https://developer.android.com/build/releases/gradle-plugin)。

---

## 三、环境配置

### 3.1 硬件与操作系统

- **macOS** / **Windows** / **Linux** 均可；需至少约 **8GB 内存**（Android Studio 与模拟器较占资源）。  
- 真机调试需 **USB 数据线** 与设备开启 **开发者选项**、**USB 调试**。

### 3.2 必装组件

| 组件 | 作用 | 说明 |
|------|------|------|
| **JDK 17** | 编译 Kotlin/Java | Android Studio 通常捆绑 JetBrains JBR；独立开发需安装 Temurin/OpenJDK 17 |
| **Android SDK** | 平台工具、编译目标 | 通过 Android Studio SDK Manager 或 `sdkmanager` 安装 |
| **Android SDK Platform** | 如 API 34 | 与 `compileSdk` 对齐 |
| **Android SDK Build-Tools** | 打包、dx/d8 等 | 与 AGP 要求版本一致 |
| **Platform-Tools** | `adb` 等 | 真机/模拟器调试必备 |

### 3.3 使用 Android Studio（推荐主 IDE）

1. 安装 [Android Studio](https://developer.android.com/studio) 最新稳定版。  
2. **SDK Manager**：安装对应 **Android SDK Platform**、**SDK Build-Tools**、**Android SDK Platform-Tools**。  
3. **Create New Project**：选 **Empty Activity**（Compose）或 **Empty Views Activity**。  
4. 使用 **`local.properties`** 指定 `sdk.dir`（通常由 IDE 自动生成）：

```properties
sdk.dir=/Users/你的用户名/Library/Android/sdk
```

路径随系统与安装位置变化；Windows 使用 `C\:\\Users\\...\\AppData\\Local\\Android\\Sdk` 形式转义。

### 3.4 仅命令行构建（可选）

1. 安装 JDK 17 并配置 `JAVA_HOME`。  
2. 设置 `ANDROID_HOME` 或 `ANDROID_SDK_ROOT` 指向 SDK 根目录。  
3. 将 `$ANDROID_HOME/platform-tools` 加入 `PATH`（便于使用 `adb`）。  
4. 在项目根目录执行：

```bash
./gradlew assembleDebug          # 调试 APK
./gradlew bundleRelease          # 上架用 AAB（需配置签名）
```

### 3.5 VS Code 与 Android 开发的关系说明

**VS Code 可编辑代码与阅读项目，但官方完整工具链仍以 Android Studio 为主**：模拟器管理、Layout 可视化、Profiler、NDK 调试等多在 AS 中完成。建议流程：**VS Code 写代码 + Android Studio 运行/调试/签名向导**，或 **全程 Android Studio**。

---

## 四、在VSCode中运行项目

虽然Android Studio是官方推荐的完整开发环境，但VSCode也可以作为轻量级编辑器来编写代码、编译和运行Android项目。以下是详细的VSCode运行流程。

### 4.1 安装必要的VSCode插件

首先需要安装以下插件来支持Android开发：

| 插件名 | 作用 | 安装说明 |
|--------|------|----------|
| **Extension Pack for Java** | Java/Kotlin语言支持、代码补全、调试 | 在插件市场搜索安装 |
| **Kotlin Language** | Kotlin语法高亮、代码格式化 | 在插件市场搜索安装 |
| **Gradle for Java** | Gradle任务管理、构建支持 | 在插件市场搜索安装 |
| **Android iOS Emulator** | 快速启动模拟器 | 在插件市场搜索安装 |

**安装方式**：
1. 打开VSCode
2. 按 `Ctrl/Cmd + Shift + X` 打开插件面板
3. 搜索上述插件名称，点击「Install」安装

### 4.2 配置Android SDK路径（local.properties）

VSCode需要知道Android SDK的位置才能编译项目：

1. 在项目根目录找到 `local.properties.example` 文件
2. 复制该文件并命名为 `local.properties`
3. 打开 `local.properties` 文件，根据你的操作系统配置SDK路径：

**macOS示例**：
```properties
sdk.dir=/Users/你的用户名/Library/Android/sdk
```

**Windows示例**：
```properties
sdk.dir=C:\\Users\\你的用户名\\AppData\\Local\\Android\\Sdk
```

**Linux示例**：
```properties
sdk.dir=/home/你的用户名/Android/Sdk
```

> **提示**：如果你不确定SDK路径，可以先打开Android Studio，在 `Settings → Appearance & Behavior → System Settings → Android SDK` 中查看。

### 4.3 配置JDK版本（gradle.properties）

本项目需要使用JDK 17或21，避免使用JDK 25：

1. 打开项目根目录的 `gradle.properties` 文件
2. 检查是否已有JDK配置，如没有则添加或修改：

```properties
# 设置JDK路径（根据你的实际安装路径调整）
org.gradle.java.home=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home
```

或者通过环境变量配置（在终端中执行）：

**macOS/Linux**：
```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17 2>/dev/null || /usr/libexec/java_home -v 21)
```

**Windows**（PowerShell）：
```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-17.x.x-hotspot"
```

### 4.4 打开终端

在VSCode中操作需要使用终端：

1. 在VSCode中打开项目文件夹：`File → Open Folder` → 选择项目根目录
2. 打开终端：`Terminal → New Terminal` 或按快捷键 `Ctrl/Cmd + ~`
3. 确认终端显示的工作目录是项目根目录（包含 `gradlew` 文件）

### 4.5 使用gradlew编译项目

Gradle Wrapper（gradlew）是项目自带的构建工具，无需额外安装：

1. **首次构建前（可选）**：给gradlew添加执行权限（macOS/Linux）：
   ```bash
   chmod +x gradlew
   ```

2. **编译调试版本**：
   ```bash
   ./gradlew assembleDebug
   ```

3. **编译发布版本**：
   ```bash
   ./gradlew assembleRelease
   ```

4. **清理构建缓存**（遇到问题时尝试）：
   ```bash
   ./gradlew clean
   ```

**编译成功后**，APK文件位置：
- 调试版：`app/build/outputs/apk/debug/app-debug.apk`
- 发布版：`app/build/outputs/apk/release/app-release.apk`

### 4.6 启动模拟器

在运行应用前，需要启动Android模拟器：

**方法一：使用VSCode插件**
1. 按 `Ctrl/Cmd + Shift + P` 打开命令面板
2. 输入 `Emulator`，选择 `Android iOS Emulator: Start Emulator`
3. 选择你要启动的模拟器设备

**方法二：使用命令行**
```bash
# 列出所有可用的模拟器
emulator -list-avds

# 启动指定模拟器（替换为你的模拟器名称）
emulator -avd Pixel_7_API_34
```

**方法三：使用Android Studio**
如果VSCode插件无法正常工作，可以先在Android Studio中启动模拟器，然后再回到VSCode。

### 4.7 关闭模拟器

使用完模拟器后，可以通过以下几种方式关闭它：

**方法一：使用VSCode插件**
1. 按 `Ctrl/Cmd + Shift + P` 打开命令面板
2. 输入 `Emulator`，选择 `Android iOS Emulator: Stop Emulator` 或类似命令
3. 选择你要关闭的模拟器设备（如果有多个模拟器在运行）

**方法二：使用命令行**

```bash
# 查看当前运行的模拟器
adb devices

# 强制关闭所有模拟器（推荐）
adb emu kill

# 或者通过模拟器窗口的关闭按钮（在模拟器界面点击X号）
```

**方法三：使用Android Studio**
1. 打开Android Studio的AVD Manager
2. 在"Actions"列找到正在运行的模拟器
3. 点击停止按钮（红色方形图标）

**方法四：在模拟器界面操作**
1. 在运行的模拟器窗口中，点击右上角的关闭按钮（X号）
2. 或者通过模拟器的电源菜单：长按电源按钮 → 选择"Power off"

| 方法 | 优点 | 适用场景 |
|------|------|----------|
| VSCode插件 | 操作简单，无需切换窗口 | 在VSCode中开发时 |
| 命令行adb emu kill | 快速、强制关闭，适合脚本化操作 | 需要快速关闭所有模拟器 |
| Android Studio | 图形界面直观，可管理多个模拟器 | 使用Android Studio时 |
| 模拟器界面操作 | 最直观的方式，类似真实设备 | 任何场景 |

**注意事项：**
- 使用 `adb emu kill` 会强制关闭所有正在运行的模拟器，数据可能不会完全保存
- 建议在关闭模拟器前先关闭应用，避免数据丢失
- 如果模拟器无响应，可以使用 `adb emu kill` 强制终止进程

### 4.8 安装和运行应用

模拟器启动后，就可以安装并运行应用了：

1. **检查设备连接**：
   ```bash
   adb devices
   ```
   你应该能看到已连接的模拟器或真机。

2. **安装应用**：
   ```bash
   adb install -r app/build/outputs/apk/debug/app-debug.apk
   ```
   `-r` 参数表示覆盖安装（如果已安装过）。

3. **启动应用**：
   ```bash
   adb shell am start -n com.helloworld.android/.MainActivity
   ```

**或者一键安装并启动**（使用Gradle任务）：
```bash
./gradlew installDebug
```

### 4.9 常见问题

#### Q1：提示 `gradlew: command not found`
**A**：在macOS/Linux上，需要先给gradlew添加执行权限：
```bash
chmod +x gradlew
```

#### Q2：提示 `JAVA_HOME is not set`
**A**：配置JDK环境变量，参考4.3节。或者在 `gradle.properties` 中设置 `org.gradle.java.home`。

#### Q3：提示 `SDK location not found`
**A**：确认已创建 `local.properties` 文件并正确配置了 `sdk.dir` 路径。

#### Q4：编译时提示JDK版本不兼容
**A**：确保使用JDK 17或21，检查 `JAVA_HOME` 环境变量是否指向正确的JDK版本。

#### Q5：`adb devices` 找不到设备
**A**：
- 确认模拟器已启动或真机已连接
- 真机需开启「开发者选项」和「USB调试」
- 尝试重启adb：`adb kill-server && adb start-server`

#### Q6：模拟器启动很慢
**A**：
- 在Android Studio的AVD Manager中，选择x86_64系统镜像（比ARM快）
- 分配足够的内存（建议4GB以上）
- 启用「Hardware Acceleration」（需要在BIOS中开启虚拟化）

---

## 五、VS Code 推荐插件

以下为在 VS Code 中开发/阅读 Android 与 Kotlin 项目时常用插件（名称以 Marketplace 为准，略有版本迭代）：

| 插件名（约） | 用途 |
|--------------|------|
| **Android iOS Emulator** | 快捷唤起模拟器（依赖本机已安装的 emulator） |
| **Gradle for Java** | Gradle 语言支持、任务感知 |
| **Extension Pack for Java** | Java/Kotlin 项目的基础语言服务（由 Microsoft 提供） |
| **Kotlin Language** | Kotlin 语法高亮与基础支持 |
| **Error Lens** | 行内展示诊断信息（通用，非 Android 专用） |
| **EditorConfig for VS Code** | 统一缩进与编码，团队协作 |

安装方式：`Ctrl/Cmd + Shift + X` → 搜索上述名称 → Install。

---

## 六、发布上线指导

### 6.1 上线渠道概览

| 渠道 | 包格式 | 备注 |
|------|--------|------|
| **Google Play** | **AAB**（Android App Bundle） | 必须；由 Play 生成优化分包 |
| **侧载 / 内测** | APK 或 AAB | 企业分发、Firebase App Distribution 等 |

### 6.2 发布前检查清单

- [ ] `versionCode` 递增；`versionName` 与对发布的语义一致（如 `1.0.0`）。  
- [ ] **Release 构建**：`minifyEnabled` / R8 按需在 `release` 中配置。  
- [ ] **应用签名**：使用 **上传密钥** 签名 AAB；Play App Signing 由 Google 管理应用签名密钥（推荐）。  
- [ ] **应用图标与名称**：`mipmap` 与 `strings.xml` 中 `app_name` 正确。  
- [ ] **隐私与数据安全**：Play 控制台「数据安全」表单如实填写（本项目无收集则可声明无收集）。  
- [ ] **目标 API**：满足 Play 对新应用/更新的 [target API 政策](https://developer.android.com/google/play/requirements/target-sdk)。

### 6.3 签名配置（概念级）

在 `app` 模块中通过 `signingConfigs` 引用 keystore（**勿将密钥仓库与密码提交至 Git**）：

- 使用 `gradle.properties` 或环境变量注入密码，或使用 CI 密钥库。  
- 首次上传 Play 后包名与签名策略需保持稳定（换签名需按流程处理）。

### 6.4 上传 Google Play 控制台（简要步骤）

1. 注册 [Google Play Console](https://play.google.com/console) 开发者账号（一次性费用以官网为准）。  
2. 创建应用，填写默认语言、标题、简短/完整说明。  
3. 上传 **AAB** 至「正式发布」或「内部测试」轨道。  
4. 完成 **内容分级**、**目标受众**、**新闻应用** 等问卷（按实际情况）。  
5. 提交审核，等待通过后分阶段发布。

### 6.5 侧载 APK（演示用）

```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

生产安装应使用 release 签名 APK；仅调试用 debug 包。

---

## 七、发布信息记录（模板）

每次对外发布后，请复制下表填写并存档（可附于本文件末尾或单独 `RELEASES.md`）。

| 字段 | 示例 / 说明 |
|------|-------------|
| **发布日期** | YYYY-MM-DD |
| **版本名 versionName** | 如 1.0.0 |
| **版本号 versionCode** | 如 1 |
| **Git 提交 SHA** | 可选 |
| **构建命令** | `./gradlew bundleRelease` |
| **包类型** | AAB / APK |
| **签名证书指纹（SHA256）** | 可选，便于核对 |
| **上架渠道** | Google Play / 内测链接 |
| **商店链接** | 上架后填写 |
| **备注** | 变更摘要、已知问题 |

---

## 八、附录：用到的技术一览

| 技术 | 说明 |
|------|------|
| Kotlin | 官方首选语言 |
| Android SDK / API | 系统 API 与构建目标 |
| Gradle + AGP | 构建与打包 |
| AndroidManifest | 组件与权限声明 |
| Jetpack Compose 或 View 体系 | UI |
| （可选）Material 3 | 主题与组件 |

---

## 九、参考链接

- [Android 开发者文档](https://developer.android.com/docs)  
- [Kotlin 官方文档](https://kotlinlang.org/docs/home.html)  
- [Google Play 应用发布概览](https://support.google.com/googleplay/android-developer/)  

---

*本文档随项目演进可迭代版本号与「发布信息记录」章节。*
