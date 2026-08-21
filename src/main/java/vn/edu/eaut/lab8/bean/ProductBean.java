package vn.edu.eaut.lab8.bean;

import vn.edu.eaut.lab8.model.Product;
import vn.edu.eaut.lab8.repository.ProductRepository;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "productBean")
@SessionScoped
public class ProductBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private Product current = new Product();
    private ProductRepository repo = new ProductRepository();
    private String keyword = "";

    public Product getCurrent() {
        return current;
    }

    public void setCurrent(Product current) {
        this.current = current;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public List<Product> getAll() {
        if (keyword == null || keyword.trim().isEmpty()) {
            return repo.findAll();
        }
        String searchKey = keyword.toLowerCase();
        List<Product> result = new ArrayList<>();
        for (Product product : repo.findAll()) {
            if (product.getName() != null && product.getName().toLowerCase().contains(searchKey)) {
                result.add(product);
            }
        }
        return result;
    }

    public String clearSearch() {
        keyword = "";
        return null;
    }

    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    public String save() {
        try {
            // Kiểm tra tên không rỗng
            if (current.getName() == null || current.getName().trim().isEmpty()) {
                addMessage(FacesMessage.SEVERITY_WARN, "Lỗi", "Tên sản phẩm không được để trống");
                return null;
            }
            // Kiểm tra giá > 0
            if (current.getPrice() <= 0) {
                addMessage(FacesMessage.SEVERITY_WARN, "Lỗi", "Giá phải lớn hơn 0");
                return null;
            }
            // Kiểm tra số lượng >= 0
            if (current.getQuantity() < 0) {
                addMessage(FacesMessage.SEVERITY_WARN, "Lỗi", "Số lượng phải >= 0");
                return null;
            }

            repo.save(current);
            addMessage(FacesMessage.SEVERITY_INFO, "Thành công", "Lưu sản phẩm thành công");
            current = new Product();
            return "product-list.xhtml?faces-redirect=true";
        } catch (Exception e) {
            addMessage(FacesMessage.SEVERITY_ERROR, "Lỗi", e.getMessage());
            return null;
        }
    }

    public String edit(Product product) {
        this.current = product;
        return "product-form.xhtml?faces-redirect=true";
    }

    public String delete(Product product) {
        try {
            repo.delete(product);
            addMessage(FacesMessage.SEVERITY_INFO, "Thành công", "Xóa sản phẩm thành công");
            return null;
        } catch (Exception e) {
            addMessage(FacesMessage.SEVERITY_ERROR, "Lỗi", e.getMessage());
            return null;
        }
    }

    public String newProduct() {
        current = new Product();
        return "product-form.xhtml?faces-redirect=true";
    }

    private void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, summary, detail));
    }
}
