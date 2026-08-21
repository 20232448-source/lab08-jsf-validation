package vn.edu.eaut.lab8.bean;

import vn.edu.eaut.lab8.model.Sach;
import vn.edu.eaut.lab8.repository.SachRepository;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import java.io.Serializable;
import java.util.Calendar;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "sachBean")
@SessionScoped
public class SachBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private Sach current = new Sach();
    private SachRepository repo = new SachRepository();
    private String keyword = "";

    public Sach getCurrent() {
        return current;
    }

    public void setCurrent(Sach current) {
        this.current = current;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public List<Sach> getAll() {
        if (keyword == null || keyword.trim().isEmpty()) {
            return repo.findAll();
        }
        String searchKey = keyword.toLowerCase();
        List<Sach> result = new ArrayList<>();
        for (Sach sach : repo.findAll()) {
            if (sach.getTenSach() != null && sach.getTenSach().toLowerCase().contains(searchKey)) {
                result.add(sach);
            }
        }
        return result;
    }

    public String clearSearch() {
        keyword = "";
        return null;
    }

    public List<Sach> getAllBooks() {
        return repo.findAll();
    }

    public String save() {
        try {
            // Kiểm tra tên sách
            if (current.getTenSach() == null || current.getTenSach().trim().isEmpty()) {
                addMessage(FacesMessage.SEVERITY_WARN, "Lỗi", "Tên sách không được để trống");
                return null;
            }
            // Kiểm tra tác giả
            if (current.getTacGia() == null || current.getTacGia().trim().isEmpty()) {
                addMessage(FacesMessage.SEVERITY_WARN, "Lỗi", "Tác giả không được để trống");
                return null;
            }
            // Kiểm tra năm xuất bản
            int currentYear = Calendar.getInstance().get(Calendar.YEAR);
            if (current.getNamXuatBan() < 1000 || current.getNamXuatBan() > currentYear) {
                addMessage(FacesMessage.SEVERITY_WARN, "Lỗi", "Năm xuất bản phải hợp lệ (1000 - " + currentYear + ")");
                return null;
            }
            
            repo.save(current);
            addMessage(FacesMessage.SEVERITY_INFO, "Thành công", "Lưu sách thành công");
            current = new Sach();
            return "sach-list.xhtml?faces-redirect=true";
        } catch (Exception e) {
            addMessage(FacesMessage.SEVERITY_ERROR, "Lỗi", e.getMessage());
            return null;
        }
    }

    public String edit(Sach sach) {
        this.current = sach;
        return "sach-form.xhtml?faces-redirect=true";
    }

    public String delete(Sach sach) {
        try {
            repo.delete(sach);
            addMessage(FacesMessage.SEVERITY_INFO, "Thành công", "Xóa sách thành công");
            return null;
        } catch (Exception e) {
            addMessage(FacesMessage.SEVERITY_ERROR, "Lỗi", e.getMessage());
            return null;
        }
    }

    public String newBook() {
        current = new Sach();
        return "sach-form.xhtml?faces-redirect=true";
    }

    private void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, summary, detail));
    }
}
