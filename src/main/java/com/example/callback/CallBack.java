package com.example.callback;

import com.example.entity.StreamFile;

import jakarta.persistence.PostPersist;

public class CallBack {

    // ライフサイクルコールバック（エンティティリスナクラスを作成してコールバックを指定する例）
    // 指定できるアノテーションは以下
    // @PrePersist：エンティティのpersistの前に実行
    // @PostPersist： エンティティのpersistの後に実行
    // @PreUpdate：エンティティの更新の前に実行
    // @PostUpdate：エンティティの更新の後に実行
    // @PreRemove：エンティティのremoveの前に実行
    // @PostRemove：エンティティのremoveの後に実行
    // @PostLoad：エンティティの取得の後に実行

    @PostPersist
    // エンティティリスナの場合、エンティティ型（もしくはObject型）の引数を取らなければならない
    public void prePersistForStreamFile(StreamFile file) {
        System.out.println("ファイルのバイナリをPostgresに書き込みました。（エンティティリスナクラスに指定したコールバック）");
        System.out.println("ファイル名：" + file.getFilename());
    }
    
}
