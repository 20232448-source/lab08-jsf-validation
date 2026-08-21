package vn.edu.eaut.lab8.bean;

import vn.edu.eaut.lab8.model.SinhVien;
import vn.edu.eaut.lab8.repository.SinhVienRepository;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "sinhVienBean")
@SessionScoped
public class SinhVienBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private SinhVien current = new SinhVien();
    private SinhVienRepository repo = new SinhVienRepository();
    private String message = "";
    private boolean isEdit = false;
    private String keyword = "";

    public SinhVien getCurrent() {
        return current;
    }

    public void setCurrent(SinhVien current) {
        this.current = current;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isEdit() {
        return isEdit;
    }

    public void setEdit(boolean edit) {
        isEdit = edit;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public List<SinhVien> getAll() {
        if (keyword == null || keyword.trim().isEmpty()) {
            return repo.findAll();
        }
        // Tìm kiếm theo tên
        String searchKey = keyword.toLowerCase();
        List<SinhVien> result = new ArrayList<>();
        for (SinhVien sv : repo.findAll()) {
            if (sv.getName() != null && sv.getName().toLowerCase().contains(searchKey)) {
                result.add(sv);
            }
        }
        return result;
    }

    public String save() {
        try {
            if (current.getName() == null || current.getName().trim().isEmpty()) {
                addMessage(FacesMessage.SEVERITY_WARN, "Lỗi", "Tên sinh viên không được để trống");
                return null;
            }
            if (current.getAge() < 16 || current.getAge() > 100) {
                addMessage(FacesMessage.SEVERITY_WARN, "Lỗi", "Tuổi phải từ 16 đến 100");
                return null;
            }
            repo.save(current);
            addMessage(FacesMessage.SEVERITY_INFO, "Thành công", "Lưu sinh viên thành công");
            current = new SinhVien();
            return "sinhvien-list.xhtml?faces-redirect=true";
        } catch (Exception e) {
            addMessage(FacesMessage.SEVERITY_ERROR, "Lỗi", "Lỗi khi lưu: " + e.getMessage());
            return null;
        }
    }

    public String edit(SinhVien sv) {
        this.current = sv;
        this.isEdit = true;
        return "sinhvien-form.xhtml?faces-redirect=true";
    }

    public String delete(SinhVien sv) {
        try {
            repo.delete(sv);
            addMessage(FacesMessage.SEVERITY_INFO, "Thành công", "Xóa sinh viên thành công");
            return null;
        } catch (Exception e) {
            addMessage(FacesMessage.SEVERITY_ERROR, "Lỗi", "Lỗi khi xóa: " + e.getMessage());
            return null;
        }
    }

    public String newStudent() {
        current = new SinhVien();
        this.isEdit = false;
        return "sinhvien-form.xhtml?faces-redirect=true";
    }

    public String clearSearch() {
        keyword = "";
        return null;
    }

    private void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, summary, detail));
    }
}
