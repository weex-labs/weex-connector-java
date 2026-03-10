# WEEX Java Contract SDK

WEEX Java Contract SDK 提供合约 REST、WebSocket API 和 WebSocket Streams 接入能力：

- [REST API](./src/main/java/com/weex/connector/client/contract/rest/api)
- [WebSocket API](./src/main/java/com/weex/connector/client/contract/websocket/api)
- [WebSocket Streams](./src/main/java/com/weex/connector/client/contract/websocket/stream)

## 目录

- [支持特性](#支持特性)
- [安装](#安装)
- [文档](#文档)
- [REST API](#rest-api)
- [WebSocket API](#websocket-api)
- [WebSocket Streams](#websocket-streams)
- [测试](#测试)
- [当前边界](#当前边界)
- [许可证](#许可证)

## 支持特性

- 提供合约 REST 服务分组：`AccountApi`、`MarketApi`、`TradeApi`。
- 提供私有 WebSocket API 与公共 WebSocket Streams。
- 提供统一入口类 [`WeexContractClient`](./src/main/java/com/weex/connector/client/contract/WeexContractClient.java)。
- 仓库提供 [live 集成测试](../../../../tests/live/java/contract/live_integration.py) 与打包后的 CLI 入口 `target/weex-contract-sdk-0.1.0-SNAPSHOT-all.jar`。

## 安装

建议使用 Java 11 或更高版本。

本模块依赖共享运行时 [`../common`](../common)，建议从 `output/weex-connector-java` 根目录执行：

```powershell
mvn -q -f pom.xml install
```

如果你只想构建 Contract 相关模块，也建议从根目录带上 `common` 一起执行：

```powershell
mvn -q -f pom.xml -pl clients/common,clients/contract -am test
mvn -q -f pom.xml -pl clients/common,clients/contract -am package
```

如果你需要在其它 Maven 项目中引用，可使用以下 Maven 坐标：

```xml
<dependency>
  <groupId>com.weex.connector.client</groupId>
  <artifactId>weex-contract-sdk</artifactId>
  <version>0.1.0-SNAPSHOT</version>
</dependency>
```

常用环境变量：

- `WEEX_API_KEY`
- `WEEX_API_SECRET`
- `WEEX_API_PASSPHRASE`
- `WEEX_BASE_URL`
- `WEEX_WS_PRIVATE_URL`
- `WEEX_WS_PUBLIC_URL`

## 文档

详细接口说明请参考以下文档：

- [中文源文档](../../../../resources/source_docs/zh-CN/)
- [英文源文档](../../../../resources/source_docs/en/)
- [OpenAPI 规格](../../../../specs/openapi.yaml)
- [spec 与实测差异](../../../../analysis/shared/spec_vs_actual.md)

## REST API

所有 REST 能力通过 [`ContractRestApi`](./src/main/java/com/weex/connector/client/contract/rest/api/ContractRestApi.java) 聚合暴露。

```java
import com.weex.connector.client.common.ApiResponse;
import com.weex.connector.client.contract.WeexContractClient;
import java.util.Map;

public class Demo {
    public static void main(String[] args) {
        WeexContractClient client = WeexContractClient.fromEnv();
        ApiResponse response = client.getRestApi().getMarketApi().getCapiV3MarketDepth(
                Map.of("query", Map.of("symbol", "BTCUSDT", "limit", 15))
        );
        System.out.println(response.getStatusCode());
        System.out.println(response.getRawBody());
    }
}
```

### 配置项

Java 版本将配置拆分为两部分：

- `ClientConfiguration`
  - `baseUrl`
  - `timeoutMillis`
  - `maxRetries`
  - `userAgent`
  - `baseHeaders`
- `SignatureConfiguration`
  - `apiKey`
  - `secretKey`
  - `passphrase`

默认环境变量装配方式：

```java
WeexContractClient client = WeexContractClient.fromEnv();
```

### 错误处理

Java 版本常用异常类型包括：

- `ApiException`
- `ApiBusinessException`
- `ClientException`
- `NetworkException`
- `RequiredException`

### Staging

切换到 staging REST 环境时，可设置：

```powershell
$env:WEEX_BASE_URL='https://stg-api-contract.weex.tech'
```

如需覆盖 WebSocket 地址，可同时设置 `WEEX_WS_PRIVATE_URL` 与 `WEEX_WS_PUBLIC_URL`。

## WebSocket API

私有 WebSocket API 通过 [`ContractWebsocketApi`](./src/main/java/com/weex/connector/client/contract/websocket/api/ContractWebsocketApi.java) 暴露。

```java
import com.weex.connector.client.contract.WeexContractClient;

public class WsPrivateDemo {
    public static void main(String[] args) {
        WeexContractClient client = WeexContractClient.fromEnv();
        client.getWebsocketApi().connect();
        client.getWebsocketApi().subscribeOrders();
        System.out.println(client.getWebsocketApi().receive());
        client.getWebsocketApi().close();
    }
}
```

## WebSocket Streams

公共流式订阅通过 [`ContractWebsocketStream`](./src/main/java/com/weex/connector/client/contract/websocket/stream/ContractWebsocketStream.java) 暴露。

```java
import com.weex.connector.client.contract.WeexContractClient;

public class WsPublicDemo {
    public static void main(String[] args) {
        WeexContractClient client = WeexContractClient.fromEnv();
        client.getWebsocketStreams().connect();
        client.getWebsocketStreams().subscribeTicker("BTCUSDT");
        System.out.println(client.getWebsocketStreams().receive());
        client.getWebsocketStreams().close();
    }
}
```

## 测试

基础构建校验建议从 `output/weex-connector-java` 根目录执行：

```powershell
mvn -q -f pom.xml -pl clients/common,clients/contract -am test
mvn -q -f pom.xml -pl clients/common,clients/contract -am package
```

如果你已经准备好 full-live 所需环境变量和依赖，请在 `weex-connector-sdk` 仓库根目录执行：

```powershell
python .\tests\live\java\contract\live_integration.py
```

说明：

- 合约 live 会执行真实下单、撤单、TP/SL、平仓相关链路，请优先使用专用测试账户。
- 若你要在 staging 重跑 destructive 流程，请确保账户无预存仓位，且 key 具备 `closePositions` 权限。

## 当前边界

- `POST /capi/v3/batchOrders` (`post_capi_v3_batchOrders`) 已按用户要求排除，不生成对应 SDK 方法。
- `DELETE /capi/v3/batchOrders` 按 staging 实测实现为 JSON `requestBody(orderIdList)`。

## 许可证

仓库当前未单独附带许可证文件。如需对外发布，请按你的仓库规范补充许可证与版本发布信息。
