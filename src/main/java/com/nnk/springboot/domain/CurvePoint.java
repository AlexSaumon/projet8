
package com.nnk.springboot.domain;

import org.hibernate.validator.constraints.Length;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.sql.Timestamp;

@Entity
@Table(name = "CurvePoint")
public class CurvePoint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotNull(message = "Curve ID est obligatoire")
    @PositiveOrZero(message = "Curve ID doit être positif ou égal à zéro")
    private Integer curveId;
    private Timestamp asOfDate;
    @NotNull(message = "Term est obligatoire")
    @PositiveOrZero(message = "Term doit être positif ou égal à zéro")
    private Double term;
    @NotNull(message = "Value est obligatoire")
    private Double value;
    private Timestamp creationDate;

    public CurvePoint(int curveId, double term, double value) {
        this.curveId = curveId;
        this.term = term;
        this.value = value;
    }

    public CurvePoint() {

    }

    public Integer getId() {return id;}

    public void setId(Integer id) {this.id = id;}

    public Integer getCurveId() {return curveId;}

    public void setCurveId(Integer curveId) {this.curveId = curveId;}

    public Timestamp getAsOfDate() {return asOfDate;}

    public void setAsOfDate(Timestamp asOfDate) {this.asOfDate = asOfDate;}

    public Double getTerm() {return term;}

    public void setTerm(Double term) {this.term = term;}

    public Double getValue() {return value;}

    public void setValue(Double value) {this.value = value;}

    public Timestamp getCreationDate() {return creationDate;}

    public void setCreationDate(Timestamp creationDate) {this.creationDate = creationDate;}
}
