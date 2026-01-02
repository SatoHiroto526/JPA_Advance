package com.example.repostory;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Base64;
import java.util.List;

import com.example.dto.EmployeeDto;
import com.example.entity.Employee;
import com.example.entity.Register;
import com.example.entity.StreamFile;

import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@RequestScoped
public class Repository {

    @PersistenceContext
    private EntityManager em;

    // RegisterとEmployeeを内部結合して全量取得
    public List<Register> getAllList() {
        String jpql = " SELECT r "
                    + " FROM Register r INNER JOIN FETCH r.employee ";
        TypedQuery<Register> query = em.createQuery(jpql, Register.class);
        return query.getResultList();
    }

    // Register登録処理
    public void addRegister(Register register) {
        em.persist(register);
    }

    // 店舗IDのみ取得
    public List<EmployeeDto> getStoreList() {
        String jpql = " SELECT NEW com.example.dto.EmployeeDto(e.id.storeId) FROM Employee e GROUP BY e.id.storeId ORDER BY e.id.storeId ASC ";
        TypedQuery<EmployeeDto> query = em.createQuery(jpql, EmployeeDto.class);
        return query.getResultList();
    }

    // Employee全量取得
    public List<Employee> getEmployeeList() {
        String jpql = " SELECT e FROM Employee e ";
        TypedQuery<Employee> query = em.createQuery(jpql, Employee.class);
        
        return query.getResultList();
    }

    // 店舗別Employees取得
    public List<Employee> getEmployeeByStoreId(int storeId) {
        String jpql = " SELECT e FROM Employee e WHERE e.id.storeId = :storeId ";
        TypedQuery<Employee> query = em.createQuery(jpql, Employee.class);
        query.setParameter("storeId",storeId);
        return query.getResultList();
    }

    // Employee削除処理
    public void deleteEmployee(Employee employee) {
        String jpql = " SELECT e FROM Employee e WHERE e.id.storeId = :storeId AND e.id.employeeId = :employeeId ";
        TypedQuery<Employee> query = em.createQuery(jpql, Employee.class);
        query.setParameter("storeId" ,employee.getId().getStoreId());
        query.setParameter("employeeId" ,employee.getId().getEmployeeId());
        Employee result = query.getSingleResult();

        if (result != null) {
            em.remove(result);
        }
    }

    // ファイル名リスト取得処理
    public List<StreamFile> getFileList() {
        String jpql = " SELECT s FROM StreamFile s ";
        return em.createQuery(jpql, StreamFile.class).getResultList();
    }

    // ファイルアップロード処理
    public void uplodFile(String filename, BigDecimal version, InputStream input) {
        StreamFile streamFile = new StreamFile();

        Integer maxId = em.createQuery(" SELECT MAX(s.id) FROM StreamFile s ", Integer.class).getSingleResult();
        if(maxId != null) {
            streamFile.setId(maxId + 1);
        } else {
            streamFile.setId(1);
        }

        streamFile.setFilename(filename);

        streamFile.setVersion(version);

        // InputStreamをbyte[]に変換
        byte[] bytes = null;
        try (ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[8192];
            int length;
            while ((length = input.read(buffer)) != -1) {
                output.write(buffer, 0, length);
            }
            bytes = output.toByteArray();
        } catch(IOException e) {
            e.printStackTrace();
        }

        // byte[]をBase64にエンコード
        String base64 = Base64.getEncoder().encodeToString(bytes);

        streamFile.setStreamFile(base64);

        em.persist(streamFile);
    }

    // ファイルダウンロード処理
    public InputStream downloadFile(int id) {
        String jpql = " SELECT s FROM StreamFile s WHERE s.id = :id ";
        StreamFile streamFile = em.createQuery(jpql, StreamFile.class).setParameter("id", id).getSingleResult();
        
        // Base64をbyte[]にデコード
        byte[] bytes = Base64.getDecoder().decode(streamFile.getStreamFile());

        // byte[]をInputStreamに変換してリターン
        return new ByteArrayInputStream(bytes);
    }
    
}
