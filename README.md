# WEEX Java Connectors

基于已完成交付的 WEEX Spot / Contract Java SDK 归并而成的 Java Connector 工作区。README 章节顺序参考 Binance Java Connectors，交付语言统一为中文。

## Prerequisites

在使用本仓之前，请确保本地具备：

- Java 11 或更高版本
- Maven 3.8 或更高版本

## Available Connectors

- [clients/common](./clients/common) - 共享运行时模块，提供 `com.weex.connector.client.common` 下的配置、签名、传输、错误与 WebSocket 基础能力。
- [clients/spot](./clients/spot) - WEEX Spot Connector，保留独立的 REST、Public WebSocket、Private WebSocket 能力与子 README。
- [clients/contract](./clients/contract) - WEEX Contract Connector，保留独立的 REST、Public WebSocket、Private WebSocket 能力与子 README。

## Documentation

详细使用方式请优先查看各子 Connector 的 README：

- [clients/common/README.md](./clients/common/README.md)
- [clients/spot/README.md](./clients/spot/README.md)
- [clients/contract/README.md](./clients/contract/README.md)

说明：

- 现货仍排除 `POST /api/v3/order/batch`。
- 合约仍排除 `POST /capi/v3/batchOrders`。
- 根目录 `pom.xml` 作为聚合构建入口，统一构建 `clients/common`、`clients/spot` 与 `clients/contract`。

## Installation

如果你希望在本地直接构建整个 Java Connector 工作区：

```bash
mvn -q -f pom.xml install
```

如果你只想单独构建某个子 Connector，也建议从根目录通过聚合 POM 带上 `common` 一起执行：

```bash
mvn -q -f pom.xml -pl clients/common,clients/spot -am test
mvn -q -f pom.xml -pl clients/common,clients/contract -am test
```

当前两个子 Connector 的 Maven 坐标分别为：

```xml
<dependency>
  <groupId>com.weex.connector.client</groupId>
  <artifactId>weex-spot-sdk</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</dependency>

<dependency>
  <groupId>com.weex.connector.client</groupId>
  <artifactId>weex-contract-sdk</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</dependency>
```

共享运行时模块 `weex-common` 会作为两个子 Connector 的传递依赖一起安装。

## Contributing

本仓是对两个已验证子 SDK 的归并交付。修改时建议：

1. 涉及共享配置、签名、传输、错误或 WebSocket 基类时，优先修改 [`clients/common`](./clients/common)。
2. 业务特定改动放在对应子 Connector 内完成。
3. 同步更新对应示例、README 和测试，并保持根 README 与子 README 的能力边界一致。

### Types of Signature Generator

当前 Java 版 WEEX Connector 仅实现 HMAC 签名链路，鉴权信息由 `apiKey + secretKey + passphrase` 组成。

推荐优先通过环境变量装配，不要把密钥直接写进源码：

```java
WeexSpotClient spotClient = WeexSpotClient.fromEnv();
WeexContractClient contractClient = WeexContractClient.fromEnv();
```

如果你只是做一次性本地调试，也请至少从环境变量读取，避免把密钥字面量提交到仓库：

```java
SignatureConfiguration signatureConfiguration = new SignatureConfiguration()
        .setApiKey(System.getenv("WEEX_API_KEY"))
        .setSecretKey(System.getenv("WEEX_SECRET_KEY"))
        .setPassphrase(System.getenv("WEEX_PASSPHRASE"));

ClientConfiguration clientConfiguration = new ClientConfiguration()
        .setBaseUrl("https://stg-spotpro-openapi.weex.tech");

SpotRestApi spotRestApi = new SpotRestApi(clientConfiguration, signatureConfiguration);
```

上面的显式配置方式仅建议用于临时本地调试，不要把任何真实凭证写入源码、README 示例或测试日志。

## Examples

- Spot 示例请查看 [clients/spot/README.md](./clients/spot/README.md)
- Contract 示例请查看 [clients/contract/README.md](./clients/contract/README.md)

## License

当前交付仓未附加独立开源许可证文件。如需对外发布，请先补充 LICENSE 并统一审查两个子 Connector 的许可声明。
