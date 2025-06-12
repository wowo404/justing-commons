#TODO

- 把date相关的util工具类中的SimpleDateFormat及Calendar相关类移除，用LocalDate、LocalTime、LocalDateTime代替，如果能完全移除到Date最好
- validation增加对double和float的大小校验，原生的不支持
- 错误枚举没有国际化

#说明
对过往的一些整理

#项目结构
justing-commons

- justing-commons-base commons项目的基础模块，异常类，异常枚举，通用响应对象等
- justing-commons-cache 缓存相关
- justing-commons-model 模型（PO,DTO,VO）
- justing-commons-service 公共service
- justing-commons-util 工具类、公共请求响应、异常等集合
- justing-commons-validation 扩展javax.validation
- justing-commons-web web相关的整合，包含公共的请求、web工具、过滤器等

#TIPS
本项目关于spring的依赖的scope都是provided