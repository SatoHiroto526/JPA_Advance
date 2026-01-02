package com.example.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import com.example.callback.CallBack;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.Id;
import jakarta.persistence.PostPersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
// uniqueConstraintsと@UniqueConstraint：複数カラムで一意性制約を付与する場合に使用。（単一カラムでももちろん可）
// 単一カラムで一意性制約をかける場合は@Columnのunique = trueを記載すればOK（例：@Column(name = "id", unique = true)）
@Table(schema = "jakartaee", name = "streamfile", uniqueConstraints = {@UniqueConstraint(columnNames = {"filename", "version"})})
@Getter
@Setter
@EqualsAndHashCode(of = "{id}")
// エンティティリスナクラスを設定
@EntityListeners(value={CallBack.class})
public class StreamFile implements Serializable {

    @Id
    @Column(name = "id")
    private int id;

    @Column(name = "filename")
    private String filename;

    // 精度制約
    // precision：全体の最大桁数
    // scale：小数部分の最大桁数
    @Column(precision = 3, scale = 1)
    private BigDecimal version;

    // 大きなバイナリや文字列を格納する際に使用
    // String型とbyte[]にのみ使用可能    
    // @Lob ※Base64エンコードしたデータを@LabをつけてTEXT形で保存しようとすると、PostgresのLarge Objectの参照番号が入ってしまうため、本バージョンでは@Labを削除
    @Column(name = "streamFile", columnDefinition = "TEXT")
    private String streamFile;

    public StreamFile() {}

    // ライフサイクルコールバック（エンティティにコールバックを指定する例）
    // 指定できるアノテーションは以下
    // @PrePersist：エンティティのpersistの前に実行
    // @PostPersist： エンティティのpersistの後に実行
    // @PreUpdate：エンティティの更新の前に実行
    // @PostUpdate：エンティティの更新の後に実行
    // @PreRemove：エンティティのremoveの前に実行
    // @PostRemove：エンティティのremoveの後に実行
    // @PostLoad：エンティティの取得の後に実行
    @PostPersist
    public void prePersistForStreamFile() {
        System.out.println("ファイルのバイナリをPostgresに書き込みました。（エンティティに指定したコールバック）");
    }
    
}
