# 代码自动生成工具

这是一个基于MyBatis-Plus Generator构建的代码自动生成工具，主要用于快速生成数据库表对应的Java代码（Entity、Mapper、Service、Controller）。

## 功能特性

- **自动代码生成**：基于PostgreSQL数据库表结构自动生成Java代码
- **自定义模板**：支持使用Velocity模板自定义生成的代码格式
- **Lombok支持**：生成的实体类自动集成Lombok注解
- **Restful风格控制器**：自动生成符合Restful规范的控制器类

## 技术栈

- **Java 8**
- **Maven**
- **MyBatis-Plus Generator 3.5.10.1**
- **Velocity模板引擎**
- **PostgreSQL数据库**
- **Lombok**

## 项目结构

```
auto-code-template/
├── src/
│   ├── main/
│   │   ├── java/org/example/
│   │   │   ├── Main.java                 # 示例主类
│   │   │   └── utils/
│   │   │       └── CodeGeneratorUtil.java # 代码生成工具类
│   │   └── resources/templates/           # 代码生成模板
│   │       ├── controller.java.vm
│   │       ├── entity.java.vm
│   │       ├── mapper.java.vm
│   │       ├── service.java.vm
│   │       └── serviceImpl.java.vm
│   └── test/
├── pom.xml                                 # Maven配置文件
└── README.md                               # 项目说明文档
```

## 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.0+
- PostgreSQL数据库

### 使用方法

1. 修改 `CodeGeneratorUtil.java` 中的数据库连接信息：

```java
FastAutoGenerator.create("jdbc:postgresql://{ip}:5433/{数据库名称}", "postgres", "postgres")
```

2. 运行 `CodeGeneratorUtil` 类的 `main` 方法

3. 在控制台按照提示输入：
   - 包名（例如：com.example.demo）
   - 表名（多个表用逗号分隔，输入all生成所有表）

4. 代码将自动生成到指定目录

## 配置说明

### 代码生成配置

在 `CodeGeneratorUtil.java` 中可以自定义以下配置：

- **作者信息**：修改 `author` 字段
- **输出目录**：修改 `outputDir` 字段
- **包结构**：自定义 entity、mapper、service 等包名
- **实体类配置**：开启 Lombok、字段注释、逻辑删除等
- **控制器配置**：开启 Restful 风格
- **自定义模板**：指定自定义的 Velocity 模板路径

### 模板自定义

可以修改 `resources/templates/` 目录下的模板文件来自定义生成的代码格式：

- `entity.java.vm`：实体类模板
- `mapper.java.vm`：Mapper接口模板
- `service.java.vm`：Service接口模板
- `serviceImpl.java.vm`：ServiceImpl实现类模板
- `controller.java.vm`：Controller控制器模板

## 注意事项

1. 默认支持 PostgreSQL 数据库，如需支持其他数据库，需要：
   - 添加对应数据库驱动依赖
   - 修改数据库连接 URL 和驱动类
   - 更换对应的数据库类型转换器和查询类

2. 生成的代码可能需要根据项目实际情况进行调整

## License

This project is licensed under the MIT License.# auto-code-template
