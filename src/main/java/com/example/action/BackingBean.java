package com.example.action;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import com.example.dto.EmployeeDto;
import com.example.dto.RegisterDto;
import com.example.dto.StreamFileDto;
import com.example.service.Service;

import jakarta.annotation.PostConstruct;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.servlet.http.Part;
import lombok.Getter;
import lombok.Setter;

@ViewScoped
@Named
@Getter
@Setter
public class BackingBean implements Serializable {

    @Inject
    private Service service;

    private List<RegisterDto> registerList;

    private RegisterDto register;

    private List<EmployeeDto> storeList;

    private List<EmployeeDto> employeeList;

    private List<EmployeeDto> tmpEmployeeList;

    private EmployeeDto employee;

    private List<StreamFileDto> fileList;

    private Part inputFile;

    private int fileId;

    private String fileName;

    private BigDecimal version;

    @PostConstruct
    public void init() {
        this.registerList = new ArrayList<>();
        this.storeList = new ArrayList<>();
        this.employeeList = new ArrayList<>();
        this.register = new RegisterDto();
        this.employee = new EmployeeDto();
        this.fileList = new ArrayList<>();
        getAllList();
        getAllStoreList();
        getEmployeeAllList();
        getAllFileList();
        this.tmpEmployeeList = employeeList;
    }

    public void getAllList() {
        this.registerList = service.getAllList();
    }

    public void addRegister() {
        service.addRegister(this.register);
        init();
    }

    public void getAllStoreList() {
        this.storeList = service.getStoreList();
    }

    public void getEmployeeAllList() {
        this.employeeList = service.getEmployeeList();
    }

    public void getEmployeeByStoreId() {
        this.tmpEmployeeList = service.getEmployeeByStoreId(this.register.getEmployee().getStoreId());
    }

    public void deleteEmployee() {
        service.deleteEmployee(this.employee);
        init();
    }

    public void getAllFileList() {
        this.fileList = service.getFileList();
    }

    public void upload() {
        this.fileName = getUtf8FileName(inputFile);
        try (InputStream input = inputFile.getInputStream()) {
            service.uplodFile(fileName, version, input);
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    // ExternalContextを使ってHTTPレスポンスを直接操作し、ダウンロードする。
    public void download () {
        // JSFからServletAPIを直接操作するための窓口
        // HttpServletResponseに相当する機能を持つ
        ExternalContext ec = FacesContext.getCurrentInstance().getExternalContext();

        try {
            // HTTPレスポンス初期化処理
            ec.responseReset();

            // Content-Typeを指定
            ec.setResponseContentType("application/octet-stream");

            // 日本語ファイル名をURLエンコード（HTTPヘッダはデフォルトでアスキーのため）
            String encodedFilename = URLEncoder.encode(this.fileName, "UTF-8").replaceAll("\\+", "%20");

            // attachment：ダウンロード強制
            // filename*=UTF-8：UTF-8に準拠
            ec.setResponseHeader(
                "Content-Disposition",
                "attachment; filename*=UTF-8''" + encodedFilename
            );

            // ファイル内容をレスポンスに書き込み
            try (InputStream in = service.downloadFile(fileId);
                OutputStream out = ec.getResponseOutputStream()) {
                byte[] buffer = new byte[8192];
                int bytesRead;
                while ((bytesRead = in.read(buffer)) != -1) {
                    out.write(buffer, 0, bytesRead);
                }
                out.flush();
            }
            
            // JSFのレスポンス完了通知
            // これをしないとIllegalStateExceptionがスローされる。
            FacesContext.getCurrentInstance().responseComplete();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // ファイル名をUTF-8にエンコードする。
    private String getUtf8FileName(Part part) {
        String submittedFileName = part.getSubmittedFileName();
        if (submittedFileName != null) {
            try {
                return new String(submittedFileName.getBytes("ISO-8859-1"), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                // 変換できなかった場合は元の文字列を返す
                return submittedFileName;
            }
        }
        return null;
    }

    
}