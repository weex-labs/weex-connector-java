# WEEX Java Spot SDK

这是一个面向 WEEX Spot API 的 Java 客户端，README 结构参考 Binance Java Spot Connector。当前工作区通过三类入口覆盖现货交易与实时订阅能力：

- [REST API](./src/main/java/com/weex/connector/client/spot/rest/api)
- [WebSocket API](./src/main/java/com/weex/connector/client/spot/websocket/api)
- [WebSocket Streams](./src/main/java/com/weex/connector/client/spot/websocket/stream)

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

- 提供现货 REST 服务分组：`GeneralApi`、`MarketApi`、`TradeApi`、`AccountApi`、`RebateApi`。
- 提供私有 WebSocket API 与公共 WebSocket Streams。
- 提供统一入口类 [`WeexSpotClient`](./src/main/java/com/weex/connector/client/spot/WeexSpotClient.java)。
- 提供位于工作区公共测试目录的 [live 集成测试](../../../../tests/live/java/spot/live_integration.py) 与打包后的 CLI 入口 `target/weex-spot-sdk-0.1.0-SNAPSHOT-all.jar`。

## 安装

建议使用 Java 11 或更高版本。

当前目录只包含 Spot 客户端模块；共享运行时已经上提到 [`../common`](../common)。推荐从 `output/weex-connector-java` 根目录执行：

```powershell
mvn -q -f pom.xml install
```

如果你只想构建 Spot 相关模块，也建议从根目录带上 `common` 一起执行：

```powershell
mvn -q -f pom.xml -pl clients/common,clients/spot -am test
mvn -q -f pom.xml -pl clients/common,clients/spot -am package
```

如果你需要在其它 Maven 项目中引用，可使用当前产物坐标：

```xml
<dependency>
  <groupId>com.weex.connector.client</groupId>
  <artifactId>weex-spot-sdk</artifactId>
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

返佣/代理链路可通过 `WeexSpotClient.fromEnv("WEEX_PARTNER_")` 使用单独凭证。

## 文档

详细接口说明以当前工作区产物为准：

- [中文源文档](../../../../resources/source_docs/zh-CN/)
- [英文源文档](../../../../resources/source_docs/en/)
- [OpenAPI 规格](../../../../specs/openapi.yaml)
- [spec 与实测差异](../../../../analysis/shared/spec_vs_actual.md)

## REST API

所有 REST 能力通过 [`SpotRestApi`](./src/main/java/com/weex/connector/client/spot/rest/api/SpotRestApi.java) 聚合暴露。

```java
import com.weex.connector.client.common.ApiResponse;
import com.weex.connector.client.spot.WeexSpotClient;
import java.util.Map;

public class Demo {
    public static void main(String[] args) {
        WeexSpotClient client = WeexSpotClient.fromEnv();
        ApiResponse response = client.getRestApi().getGeneralApi().ping(Map.of());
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
WeexSpotClient client = WeexSpotClient.fromEnv();
WeexSpotClient partnerClient = WeexSpotClient.fromEnv("WEEX_PARTNER_");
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
$env:WEEX_BASE_URL='https://stg-spotpro-openapi.weex.tech'
```

如需覆盖 WebSocket 地址，可同时设置 `WEEX_WS_PRIVATE_URL` 与 `WEEX_WS_PUBLIC_URL`。

## WebSocket API

私有 WebSocket API 通过 [`SpotWebsocketApi`](./src/main/java/com/weex/connector/client/spot/websocket/api/SpotWebsocketApi.java) 暴露。

```java
import com.weex.connector.client.spot.WeexSpotClient;

public class WsPrivateDemo {
    public static void main(String[] args) {
        WeexSpotClient client = WeexSpotClient.fromEnv();
        client.getWebsocketApi().connect();
        client.getWebsocketApi().subscribeOrders();
        System.out.println(client.getWebsocketApi().receive());
        client.getWebsocketApi().close();
    }
}
```

## WebSocket Streams

公共流式订阅通过 [`SpotWebsocketStream`](./src/main/java/com/weex/connector/client/spot/websocket/stream/SpotWebsocketStream.java) 暴露。

```java
import com.weex.connector.client.spot.WeexSpotClient;

public class WsPublicDemo {
    public static void main(String[] args) {
        WeexSpotClient client = WeexSpotClient.fromEnv();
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
mvn -q -f pom.xml -pl clients/common,clients/spot -am test
mvn -q -f pom.xml -pl clients/common,clients/spot -am package
```

如果你已经准备好完整的 full-live 前置产物与环境变量，请回到 `weex-connector-sdk` 工作区根目录后执行：

```powershell
python .\tests\live\java\spot\live_integration.py
```

说明：

- 现货 live 验证默认读取 `WEEX_API_*`。
- 返佣/代理链路验证在存在 `WEEX_PARTNER_*` 时会使用 partner 凭证。

## 当前边界

- `POST /api/v3/order/batch` (`placeBatchOrders`) 已按用户要求排除，不生成对应 SDK 方法。
- README 结构参考 Binance 原版 SDK，但安装方式、`common + client` 模块布局、配置项与边界说明均以当前 WEEX 工作区为准。

## 许可证

当前交付工作区未单独附带许可证文件。如需对外发布，请按你的仓库规范补充许可证与版本发布信息。
