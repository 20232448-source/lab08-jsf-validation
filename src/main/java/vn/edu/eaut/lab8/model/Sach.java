package vn.edu.eaut.lab8.model;

import java.io.Serializable;
import java.util.Objects;

public class Sach implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String tenSach;
    private String tacGia;
    private int namXuatBan;
    private String nhaXuatBan;
    private double gia;

    public Sach() {}

    public Sach(int id, String tenSach, String tacGia, int namXuatBan, String nhaXuatBan, double gia) {
        this.id = id;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.namXuatBan = namXuatBan;
        this.nhaXuatBan = nhaXuatBan;
        this.gia = gia;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) { this.tenSach = tenSach; }

    public String getTacGia() { return tacGia; }
    public void setTacGia(String tacGia) { this.tacGia = tacGia; }

    public int getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(int namXuatBan) { this.namXuatBan = namXuatBan; }

    public String getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(String nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    public double getGia() { return gia; }
    public void setGia(double gia) { this.gia = gia; }

    @Override
    public String toString() {
        return "Sach{" + "id=" + id + ", tenSach='" + tenSach + "', tacGia='" + tacGia + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Sach sach = (Sach) o;
        return id == sach.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
