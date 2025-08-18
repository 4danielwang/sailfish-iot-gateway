# Details

Date : 2025-08-18 09:13:53

Directory /Users/wangpeixin/IdeaProjects/sailfish-iot-gateway

Total : 82 files,  10702 codes, 926 comments, 1367 blanks, all 12995 lines

[Summary](results.md) / Details / [Diff Summary](diff.md) / [Diff Details](diff-details.md)

## Files
| filename | language | code | comment | blank | total |
| :--- | :--- | ---: | ---: | ---: | ---: |
| [.cursor/docs/TODO.md](/.cursor/docs/TODO.md) | Markdown | 196 | 0 | 72 | 268 |
| [.cursor/docs/requirements.md](/.cursor/docs/requirements.md) | Markdown | 615 | 0 | 131 | 746 |
| [.cursor/docs/system-design.md](/.cursor/docs/system-design.md) | Markdown | 137 | 0 | 11 | 148 |
| [.cursor/rules/springboot.mdc](/.cursor/rules/springboot.mdc) | Markdown | 64 | 0 | 31 | 95 |
| [.idea/checkstyle-idea.xml](/.idea/checkstyle-idea.xml) | XML | 15 | 0 | 0 | 15 |
| [.idea/encodings.xml](/.idea/encodings.xml) | XML | 15 | 0 | 0 | 15 |
| [.idea/inspectionProfiles/Project_Default.xml](/.idea/inspectionProfiles/Project_Default.xml) | XML | 68 | 0 | 0 | 68 |
| [.idea/misc.xml](/.idea/misc.xml) | XML | 18 | 0 | 0 | 18 |
| [.idea/vcs.xml](/.idea/vcs.xml) | XML | 6 | 0 | 0 | 6 |
| [logs/sailfish-gateway.log](/logs/sailfish-gateway.log) | Log | 5,431 | 0 | 40 | 5,471 |
| [pom.xml](/pom.xml) | XML | 13 | 0 | 5 | 18 |
| [sailfish-iot-admin-api/pom.xml](/sailfish-iot-admin-api/pom.xml) | XML | 75 | 0 | 3 | 78 |
| [sailfish-iot-admin-api/src/test/java/com/sailfish/admin/SailfishIotAdminApiApplicationTests.java](/sailfish-iot-admin-api/src/test/java/com/sailfish/admin/SailfishIotAdminApiApplicationTests.java) | Java | 9 | 0 | 5 | 14 |
| [sailfish-iot-admin-server/pom.xml](/sailfish-iot-admin-server/pom.xml) | XML | 69 | 0 | 4 | 73 |
| [sailfish-iot-admin-server/src/main/java/com/sailfish/admin/SailfishIotAdminServerApplication.java](/sailfish-iot-admin-server/src/main/java/com/sailfish/admin/SailfishIotAdminServerApplication.java) | Java | 9 | 0 | 5 | 14 |
| [sailfish-iot-admin-server/src/test/java/com/sailfish/admin/SailfishIotAdminServerApplicationTests.java](/sailfish-iot-admin-server/src/test/java/com/sailfish/admin/SailfishIotAdminServerApplicationTests.java) | Java | 9 | 0 | 5 | 14 |
| [sailfish-iot-gateway-api/pom.xml](/sailfish-iot-gateway-api/pom.xml) | XML | 65 | 0 | 3 | 68 |
| [sailfish-iot-gateway-api/src/test/java/com/sailfish/gateway/SailfishIotGatewayApiApplicationTests.java](/sailfish-iot-gateway-api/src/test/java/com/sailfish/gateway/SailfishIotGatewayApiApplicationTests.java) | Java | 9 | 0 | 5 | 14 |
| [sailfish-iot-gateway-server/pom.xml](/sailfish-iot-gateway-server/pom.xml) | XML | 147 | 8 | 20 | 175 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/SailfishIotGatewayServerApplication.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/SailfishIotGatewayServerApplication.java) | Java | 16 | 5 | 5 | 26 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/adapter/in/dubbo/DemoService.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/adapter/in/dubbo/DemoService.java) | Java | 9 | 4 | 6 | 19 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/adapter/in/dubbo/IDemoSerivce.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/adapter/in/dubbo/IDemoSerivce.java) | Java | 4 | 4 | 2 | 10 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/Constants.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/Constants.java) | Java | 59 | 63 | 24 | 146 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/annotation/YunChargeCommand.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/annotation/YunChargeCommand.java) | Java | 13 | 18 | 8 | 39 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/enums/MessageDirection.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/enums/MessageDirection.java) | Java | 27 | 12 | 11 | 50 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/utils/BCDUtil.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/utils/BCDUtil.java) | Java | 116 | 73 | 27 | 216 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/utils/ByteUtil.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/utils/ByteUtil.java) | Java | 28 | 11 | 10 | 49 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/utils/CP56Time2aUtil.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/utils/CP56Time2aUtil.java) | Java | 72 | 35 | 23 | 130 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/utils/CommandAnnotationUtil.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/utils/CommandAnnotationUtil.java) | Java | 38 | 42 | 11 | 91 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/utils/CrcUtil.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/common/utils/CrcUtil.java) | Java | 69 | 24 | 15 | 108 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/config/GatewayProperties.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/config/GatewayProperties.java) | Java | 224 | 97 | 79 | 400 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/config/ThreadPoolConfig.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/config/ThreadPoolConfig.java) | Java | 32 | 17 | 19 | 68 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/IMessageBodyCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/IMessageBodyCodec.java) | Java | 7 | 25 | 6 | 38 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/MessageBodyCodecFactory.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/MessageBodyCodecFactory.java) | Java | 59 | 36 | 17 | 112 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelRequestCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelRequestCodec.java) | Java | 34 | 0 | 7 | 41 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelResponseCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelResponseCodec.java) | Java | 62 | 0 | 11 | 73 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelSettingCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelSettingCodec.java) | Java | 62 | 0 | 11 | 73 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelSettingReplyCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelSettingReplyCodec.java) | Java | 38 | 0 | 8 | 46 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelValidationRequestCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelValidationRequestCodec.java) | Java | 38 | 0 | 8 | 46 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelValidationResponseCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/BillingModelValidationResponseCodec.java) | Java | 42 | 0 | 9 | 51 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/HeartbeatRequestCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/HeartbeatRequestCodec.java) | Java | 41 | 11 | 15 | 67 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/HeartbeatResponseCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/HeartbeatResponseCodec.java) | Java | 42 | 11 | 15 | 68 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/LoginAuthRequestCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/LoginAuthRequestCodec.java) | Java | 58 | 21 | 25 | 104 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/LoginAuthResponseCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/LoginAuthResponseCodec.java) | Java | 40 | 9 | 13 | 62 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/OfflineMonitorDataRequestCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/OfflineMonitorDataRequestCodec.java) | Java | 72 | 0 | 12 | 84 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteRebootCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteRebootCodec.java) | Java | 38 | 0 | 8 | 46 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteRebootReplyCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteRebootReplyCodec.java) | Java | 38 | 0 | 8 | 46 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteStartCommandCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteStartCommandCodec.java) | Java | 50 | 0 | 12 | 62 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteStartCommandReplyCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteStartCommandReplyCodec.java) | Java | 44 | 0 | 9 | 53 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteStopCommandReplyCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteStopCommandReplyCodec.java) | Java | 40 | 0 | 8 | 48 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteStopCommandRequestCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteStopCommandRequestCodec.java) | Java | 36 | 0 | 8 | 44 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteUpdateCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteUpdateCodec.java) | Java | 62 | 0 | 14 | 76 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteUpdateReplyCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/RemoteUpdateReplyCodec.java) | Java | 38 | 0 | 8 | 46 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/TimeSettingCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/TimeSettingCodec.java) | Java | 41 | 0 | 8 | 49 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/TimeSettingReplyCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/TimeSettingReplyCodec.java) | Java | 41 | 0 | 8 | 49 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/TransactionRecordAckResponseCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/TransactionRecordAckResponseCodec.java) | Java | 38 | 0 | 8 | 46 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/TransactionRecordCodec.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/codec/impl/TransactionRecordCodec.java) | Java | 109 | 0 | 18 | 127 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/YunChargeMessage.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/YunChargeMessage.java) | Java | 165 | 24 | 34 | 223 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/BillingModelRequest.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/BillingModelRequest.java) | Java | 29 | 8 | 9 | 46 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/BillingModelSetting.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/BillingModelSetting.java) | Java | 128 | 5 | 31 | 164 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/BillingModelSettingReply.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/BillingModelSettingReply.java) | Java | 37 | 11 | 12 | 60 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/BillingModelValidationRequest.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/BillingModelValidationRequest.java) | Java | 38 | 11 | 12 | 61 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/HeartbeatRequest.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/HeartbeatRequest.java) | Java | 46 | 18 | 15 | 79 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/LoginAuthRequest.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/LoginAuthRequest.java) | Java | 93 | 34 | 30 | 157 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/OfflineMonitorDataRequest.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/OfflineMonitorDataRequest.java) | Java | 114 | 77 | 41 | 232 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteReboot.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteReboot.java) | Java | 38 | 11 | 12 | 61 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteRebootReply.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteRebootReply.java) | Java | 37 | 11 | 12 | 60 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteStartCommand.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteStartCommand.java) | Java | 74 | 23 | 24 | 121 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteStartCommandReply.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteStartCommandReply.java) | Java | 64 | 20 | 21 | 105 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteStopCommandReply.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteStopCommandReply.java) | Java | 55 | 17 | 18 | 90 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteStopCommandRequest.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteStopCommandRequest.java) | Java | 38 | 14 | 12 | 64 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteUpdate.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteUpdate.java) | Java | 110 | 5 | 27 | 142 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteUpdateReply.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/RemoteUpdateReply.java) | Java | 37 | 11 | 12 | 60 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/TimeSetting.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/TimeSetting.java) | Java | 39 | 11 | 13 | 63 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/TimeSettingReply.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/TimeSettingReply.java) | Java | 38 | 11 | 13 | 62 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/TransactionRecord.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/request/TransactionRecord.java) | Java | 301 | 6 | 71 | 378 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/response/BillingModelResponse.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/response/BillingModelResponse.java) | Java | 128 | 5 | 32 | 165 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/response/BillingModelValidationResponse.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/response/BillingModelValidationResponse.java) | Java | 46 | 14 | 15 | 75 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/response/HeartbeatResponse.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/response/HeartbeatResponse.java) | Java | 46 | 17 | 15 | 78 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/response/LoginAuthResponse.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/response/LoginAuthResponse.java) | Java | 36 | 15 | 12 | 63 |
| [sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/response/TransactionRecordAckResponse.java](/sailfish-iot-gateway-server/src/main/java/com/sailfish/gateway/protocol/dto/response/TransactionRecordAckResponse.java) | Java | 36 | 15 | 12 | 63 |
| [sailfish-iot-gateway-server/src/main/resources/application.yml](/sailfish-iot-gateway-server/src/main/resources/application.yml) | YAML | 82 | 6 | 8 | 96 |

[Summary](results.md) / Details / [Diff Summary](diff.md) / [Diff Details](diff-details.md)