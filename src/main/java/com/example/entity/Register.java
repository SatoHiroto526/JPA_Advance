package com.example.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
// テーブル名、スキーマ名を明示
@Table(name = "register", schema = "jakartaee")
@Getter
@Setter
// シーケンスジェネレーター
// initialValue：シーケンスの初期値
@SequenceGenerator(name = "idSeq", sequenceName = "idseq", initialValue = 100, allocationSize = 1)
@EqualsAndHashCode(of =  {"id"})
public class Register implements Serializable {

    @Id
    @Column(name = "id")
    // strategy = GenerationType.SEQUENCE：シーケンスから値を生成
    // generator：シーケンスジェネレーターのname指定
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "idSeq")
    private int id;

    // JPAのエンティティで日付を扱うフィールドは、日付、時間、日時別にjava.time配下の以下データ型を指定
    // 日付：LocalDate⇒java.sql.Dateに対応
    // 時間：LocalTime⇒java.sql.Timeに対応
    // 日時：LocalDateTime⇒java.sql.Timestampに対応
    // タイムゾーン付き：OffsetDateTime
    // もともとはjava.util.Timestamp型のフィールドに@Temporalを付与する方式だったがJava8以降はjava.timeが標準になり、それに合わせてJPA3.2以降は@Temporalは非推奨に
    // 以下は日時を扱う例
    @Column(name = "registTimestamp")
    private LocalDateTime registTimestamp;

    // リレーション先が複合主キーの場合は@JoinColumnsの中に@JoinColumnを記載
    @ManyToOne
    @JoinColumns({
        @JoinColumn(name = "storeId", referencedColumnName = "storeId"),
        @JoinColumn(name = "employeeId", referencedColumnName = "employeeId")
    })
    private Employee employee;


    public Register() {
        super();
    }

}