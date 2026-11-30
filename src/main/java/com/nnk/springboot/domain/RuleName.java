package com.nnk.springboot.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "RuleName")
public class RuleName {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "Name est obligatoire")
    private String name;
    @NotBlank(message = "Description est obligatoire")
    private String description;
    private String json;
    private String template;
    private String sqlStr;
    private String sqlPart;

    public RuleName(String ruleName, String description, String json, String template, String sql, String sqlPart) {
        this.name = ruleName;
        this.description = description;
        this.json = json;
        this.template = template;
        this.sqlStr = sql;
        this.sqlPart = sqlPart;
    }

    public RuleName() {

    }

    public Integer getId() {return id;}

    public void setId(Integer id) {this.id = id;}

    public String getName() {return name;}

    public void setName(String name) {this.name = name;}

    public String getDescription() {return description;}

    public void setDescription(String description) {this.description = description;}

    public String getJson() {return json;}

    public void setJson(String json) {this.json = json;}

    public String getTemplate() {return template;}

    public void setTemplate(String template) {this.template = template;}

    public String getSqlStr() {return sqlStr;}

    public void setSqlStr(String sqlStr) {this.sqlStr = sqlStr;}

    public String getSqlPart() {return sqlPart;}

    public void setSqlPart(String sqlPart) {this.sqlPart = sqlPart;}
}