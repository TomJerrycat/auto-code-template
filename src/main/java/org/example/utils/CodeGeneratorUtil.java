package org.example.utils;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.converts.PostgreSqlTypeConvert;
import com.baomidou.mybatisplus.generator.config.querys.PostgreSqlQuery;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;
import com.baomidou.mybatisplus.generator.fill.Column;
import com.baomidou.mybatisplus.generator.model.ClassAnnotationAttributes;
import com.baomidou.mybatisplus.generator.query.SQLQuery;
import lombok.Data;

import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @author fujiahua
 * @description
 * @since 2025/02/07
 */
// 演示例子，执行 main 方法控制台输入模块表名回车自动生成对应项目目录中
public class CodeGeneratorUtil {

    public static void main(String[] args) {
        FastAutoGenerator.create("jdbc:postgresql://{ip}:5433/{数据库名称}", "postgres", "postgres")
                .globalConfig(builder -> builder
                        .author("Fujiahua")
                        .outputDir(Paths.get(System.getProperty("user.dir")) + "/auto-code-template/src/main/java")
                        .commentDate("yyyy-MM-dd")
                )
                .dataSourceConfig(builder ->
                        builder.databaseQueryClass(SQLQuery.class)
                                .typeConvert(new PostgreSqlTypeConvert())
                                .dbQuery(new PostgreSqlQuery())
                )
                .packageConfig((scanner,builder) -> builder
                        .parent(scanner.apply("请输入包名？"))
                        .entity("entity")
                        .mapper("mapper")
                        .service("service")
                        .serviceImpl("service.impl")
                )
                // 策略配置
                .strategyConfig((scanner, builder) -> builder.addInclude(getTables(scanner.apply("请输入表名，多个英文逗号分隔？所有输入 all")))
                        .entityBuilder()
                        .enableLombok(new ClassAnnotationAttributes("@Data","lombok.Data"))
                        .fieldUseJavaDoc(true)
                        .enableTableFieldAnnotation()
                        .logicDeleteColumnName("del_flag")
                        .idType(IdType.ASSIGN_UUID)
//                        .formatFileName("%sPO")//设置文件名
                        .formatFileName("%sEntity")
                        .javaTemplate("/templates/entity.java")// 设置实体类模板
                        .controllerBuilder()
                        .enableRestStyle()
                        .template("/templates/controller.java")
                        .build())
                .templateEngine(new VelocityTemplateEngine())
                .execute();
    }
    // 处理 all 情况
    protected static List<String> getTables(String tables) {
        return "all".equals(tables) ? Collections.emptyList() : Arrays.asList(tables.split(","));
    }

}
