package com.example.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
// テーブル名、スキーマ名を明示
@Table(name = "employee", schema = "jakartaee")
@Getter
@Setter
// @Embeddableを使う場合、@EqualsAndHashCodeはエンティティには不要
public class Employee implements Serializable {

    // @EmbeddedIdを付与し、複合主キークラスを指定
    // @Idは不要
    @EmbeddedId
    private EmployeeId id;

    @Column(name = "name")    
    private String name;

    // カスケード：エンティティに何かしら変更を加えた際に、リレーションまで操作を伝播させる。
    // リレーションを表すアノテーションにcascade = {CascadeType.}で指定する。
    // ※JPQLでDELETE文を書いてもcascadeは呼ばれない（JPQL DELETEとremoveメソッドは別物）ため注意！！！
    // REMOVE：removeメソッドをリレーション先まで伝播する。
    // DETACH：デタッチをリレーション先まで伝播する。
    // MERGE：mergeメソッドをリレーション先まで伝播する。
    // REFLESH：refreshメソッドをリレーション先まで伝播する。
    // PERSIST：persistメソッドをリレーション先まで伝播する。
    // 上記すべてを対象とする。
    // 以下はEmployeeを削除した際に関連するRegisterも削除する。
    @OneToMany(mappedBy = "employee", cascade = {CascadeType.REMOVE})
    private List<Register> registerList;

    public Employee() {
        super();
        this.registerList = new ArrayList<>();
    }
}