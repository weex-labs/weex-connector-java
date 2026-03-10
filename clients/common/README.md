# WEEX Java Common

`clients/common` 对齐 Binance Java Connector 的共享模块层，提供 `com.weex.connector.client.common` 下的响应模型、配置、签名、传输、异常与 WebSocket 基础能力。

## 构建

推荐在 `output/weex-connector-java` 根目录执行：

```bash
mvn -q -f pom.xml -pl clients/common -am install
```

如果你要继续构建 Spot 或 Contract Connector，可以直接在根目录带上对应模块：

```bash
mvn -q -f pom.xml -pl clients/common,clients/spot -am package
mvn -q -f pom.xml -pl clients/common,clients/contract -am package
```

## 说明

- `weex-common` 是共享运行时模块，不直接暴露 Spot 或 Contract 业务入口。
- `weex-spot-sdk` 与 `weex-contract-sdk` 会通过 Maven 依赖复用这里的公共实现。
