package vn.edu.eaut.lab8.bean;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import java.io.Serializable;

@ManagedBean(name = "loginBean")
@SessionScoped
public class LoginBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private String username;
    private String password;
    private boolean loggedIn = false;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public String login() {
        // Kiểm tra tài khoản cố định (demo)
        if ("admin".equals(username) && "123456".equals(password)) {
            loggedIn = true;
            addMessage(FacesMessage.SEVERITY_INFO, "Thành công", "Đăng nhập thành công!");
            return "index.xhtml?faces-redirect=true";
        } else {
            addMessage(FacesMessage.SEVERITY_ERROR, "Lỗi", "Tài khoản hoặc mật khẩu sai!");
            return null;
        }
    }

    public String logout() {
        loggedIn = false;
        username = null;
        password = null;
        return "login.xhtml?faces-redirect=true";
    }

    private void addMessage(FacesMessage.Severity severity, String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, summary, detail));
    }
}
