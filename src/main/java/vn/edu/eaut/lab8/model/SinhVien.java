package vn.edu.eaut.lab8.model;

import java.io.Serializable;
import java.util.Objects;

public class SinhVien implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String name;
    private String email;
    private String phone;
    private int age;
    private String gpa;
    private String lop; // Thêm trường lớp

    public SinhVien() {}

    public SinhVien(int id, String name, String email, String phone, int age, String gpa, String lop) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.gpa = gpa;
        this.lop = lop;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGpa() {
        return gpa;
    }

    public void setGpa(String gpa) {
        this.gpa = gpa;
    }

    public String getLop() {
        return lop;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    @Override
    public String toString() {
        return "SinhVien{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", age=" + age +
                ", gpa='" + gpa + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SinhVien sinhVien = (SinhVien) o;
        return id == sinhVien.id &&
                age == sinhVien.age &&
                Objects.equals(name, sinhVien.name) &&
                Objects.equals(email, sinhVien.email) &&
                Objects.equals(phone, sinhVien.phone) &&
                Objects.equals(gpa, sinhVien.gpa);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, email, phone, age, gpa);
    }
}
