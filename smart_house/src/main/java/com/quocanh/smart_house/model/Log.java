package com.quocanh.smart_house.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

@Entity
public class Log {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String uid;           // UID thẻ
    private boolean success;      // true = mở cửa thành công, false = thất bại
    private String note;          // Ghi chú (ví dụ: "Quá 3 lần, khóa tạm")

    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime time = LocalDateTime.now();

    public Log() {}

    public Log(String uid, boolean success, String note) {
        this.uid = uid;
        this.success = success;
        this.note = note;
        this.time = LocalDateTime.now();
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public LocalDateTime getTime() { return time; }
    public void setTime(LocalDateTime time) { this.time = time; }
}
