# FineUI.Java.Examples

FineUI.Java.Examples 是 FineUI 官方完整示例项目。本仓库是该项目的唯一真相源，欢迎通过 Issue 和 Pull Request 参与技术讨论与改进。

<!-- fineui-community:start -->
## 加入 FineUI 社区

欢迎[加入 FineUI 社区](https://fineui.com/fans/)，一站式获取社区版、完整示例、空项目、快速入门和 AppBox 等配套资源，及时了解版本更新，交流控件用法与项目实践。**FineUI.Core、FineUI.Pro 与 FineUI.Java 社区版均可永久免费商用**，欢迎一起分享经验、讨论问题。
<!-- fineui-community:end -->

## 依赖方式

项目文件已声明从公共软件包仓库获取的 Maven 包 `com.fineui:fineui-java`。正常联网构建时，包管理器会自动还原依赖。

## 原生 Excel 示例（企业版）

生成原生 Excel 工作簿需要 FineUI 企业版。项目使用社区版时，调用 Excel 导出 API 会返回 HTTP 403；可以继续运行 HTML 表格和其他社区版示例。

在“表格 → 导出 Excel → 表格导出 Excel”下载原生工作簿。基础页调用 `ExcelExporter.export` 并指定 `ExcelEngine.POI`。需要使用 fastexcel 时，可将引擎设为 `ExcelEngine.FASTEXCEL`。项目为演示两种引擎，同时引用 [poi-ooxml 6.0.0](https://central.sonatype.com/artifact/org.apache.poi/poi-ooxml/6.0.0) 和 [fastexcel 0.20.2](https://github.com/dhatim/fastexcel/releases/tag/0.20.2)。

业务应用可按本页所需显式添加对应依赖。下载使用独立 POST，当前页与全部结果共用已授权的查询和列规则。

## 构建

安装 JDK 17 与 Maven 后，在仓库根目录运行：

```bash
mvn package
```

## 运行

在仓库根目录启动：

```bash
mvn spring-boot:run
```

启动后浏览器打开 <http://localhost:8080/>（端口由 `src/main/resources/application.properties` 的 `server.port` 决定）。

也可以先打包再以独立进程运行：

```bash
mvn package
java -jar target/fineui-java-examples-*.jar
```

JDK 要求见 `pom.xml` 的 `<java.version>17</java.version>`；本项目已在 JDK 21 上验证运行。

**不需要授权文件**：本仓库引用的是公共 Maven 包 `com.fineui:fineui-java`（社区版），社区版不做授权校验，克隆下来就能直接跑。

## 许可边界

本仓库中由合肥三生石上软件有限公司拥有著作权的示例或应用项目源代码采用 [MIT 许可证](LICENSE)。FineUI 各端框架源码、二进制软件包、内嵌的 FineUI.js 运行时以及 FineUI 名称、标识和商标不属于 MIT 授权范围，仍适用各自的商业或社区版许可。具体边界见 [NOTICE.md](NOTICE.md)。

## 参与贡献

请先阅读 `CONTRIBUTING.md`。安全问题请按 `SECURITY.md` 私下报告。
