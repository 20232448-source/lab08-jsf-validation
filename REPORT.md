# Báo Cáo So Sánh: Servlet/JSP (Lab 7) vs JSF (Lab 8)

## 1. Quy Trình Xử Lý Form

### Servlet/JSP (Lab 7):
- **Request Flow**: Người dùng → HTML Form → Servlet → JSP → HTML Response
- **Processing**: Servlet xử lý tất cả logic business, validation, database
- **View**: JSP là view layer, in dữ liệu từ request attributes
- **Code Separation**: Tách riêng Servlet (Controller) và JSP (View)

### JSF (Lab 8):
- **Request Flow**: Người dùng → JSF Form → Backing Bean → Database → JSF Page
- **Processing**: JSF tự động bind data từ form vào object bean
- **View**: JSF page (.xhtml) chứa cả markup và binding expressions
- **Code Separation**: Bean là Controller, xhtml là View, tự động binding

**Kết Luận**: JSF tự động hóa quy trình binding dữ liệu, Servlet/JSP yêu cầu thủ công.

---

## 2. Validation

### Servlet/JSP (Lab 7):
```java
// Validation trong Servlet
String name = request.getParameter("name");
if (name == null || name.trim().isEmpty()) {
    errors.add("Tên không được để trống");
}
// Gửi errors về JSP
request.setAttribute("errors", errors);
```

### JSF (Lab 8):
```xml
<!-- Validation khai báo trong xhtml -->
<h:inputText id="name" value="#{bean.name}" required="true" 
             requiredMessage="Tên không được để trống">
    <f:validateRegex pattern="[a-zA-Z0-9]+" />
    <f:validateLength minimum="3" maximum="50" />
</h:inputText>
<h:message for="name" />
```

**Kết Luận**: JSF cung cấp validator có sẵn (@NotNull, regex, custom), Servlet/JSP phải code thủ công.

---

## 3. Message (Error/Success)

### Servlet/JSP (Lab 7):
```java
// Trong Servlet
if (success) {
    response.sendRedirect("success.jsp?msg=Thành công");
} else {
    request.setAttribute("error", "Lỗi khi lưu");
    request.getRequestDispatcher("form.jsp").forward(request, response);
}

// Trong JSP
<% String error = request.getAttribute("error"); %>
<% if (error != null) { %>
    <span style="color: red;"><%= error %></span>
<% } %>
```

### JSF (Lab 8):
```java
// Trong Backing Bean
FacesContext.getCurrentInstance().addMessage(null, 
    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lỗi", "Lỗi khi lưu"));

// Trong xhtml
<h:messages globalOnly="true" style="color:red" />
```

**Kết Luận**: JSF FacesMessage tích hợp sẵn, Servlet/JSP sử dụng request attributes hoặc URL parameters.

---

## 4. Điều Hướng (Navigation)

### Servlet/JSP (Lab 7):
```java
// Điều hướng thủ công
if (success) {
    response.sendRedirect("list.jsp");
} else {
    request.getRequestDispatcher("form.jsp").forward(request, response);
}
```

### JSF (Lab 8):
```java
public String save() {
    if (validate()) {
        repo.save(current);
        return "list.xhtml?faces-redirect=true"; // Redirect
    }
    return null; // Stay on same page
}

// Hoặc định nghĩa trong faces-config.xml (nếu có)
```

**Kết Luận**: JSF sử dụng navigation rules, return string từ action method, Servlet/JSP sử dụng sendRedirect.

---

## 5. Tách Mã (Code Separation)

### Servlet/JSP (Lab 7):
- **Model**: Entity/POJO
- **View**: JSP (HTML + Expression Language)
- **Controller**: Servlet (xử lý request, gọi service/repository)
- **Tách mã rõ ràng**: Servlet và JSP riêng biệt, nhưng JSP có thể chứa logic

### JSF (Lab 8):
- **Model**: POJO Bean (Entity)
- **View**: XHTML (JSF tags + Expression Language) + Backing Bean
- **Controller**: Managed Bean (ManagedBean)
- **Automatic Binding**: EL tự động bind dữ liệu

**Kết Luận**: JSF có tách mã rõ ràng hơn nhờ ManagedBean, Servlet/JSP cần coder tự kỷ luật để tách.

---

## 6. Lifecycle

### Servlet/JSP (Lab 7):
```
1. Request từ client
2. Servlet nhận request
3. Xử lý business logic
4. Gửi data đến JSP
5. JSP render HTML
6. Response về client
```

### JSF (Lab 7):
```
1. Request từ client
2. Restore Component Tree
3. Apply Request Values
4. Process Validations (validators)
5. Update Model Values
6. Invoke Application (action method)
7. Render Response
8. Response về client
```

**Kết Luận**: JSF có lifecycle phức tạp hơn, tự động handle validation, Servlet/JSP đơn giản hơn.

---

## 7. Component Reusability

### Servlet/JSP (Lab 7):
- Sử dụng JSP Include để tái sử dụng header, footer
- `<%@ include file="header.jsp" %>`
- Khó maintain, tĩnh

### JSF (Lab 8):
- Sử dụng Facelets (ui:composition, ui:include, ui:define)
- `<ui:include src="header.xhtml" />`
- Template-based, dễ bảo trì
- Hỗ trợ dynamic component binding

**Kết Luận**: JSF Facelets tốt hơn JSP Include, template dễ bảo trì hơn.

---

## 8. Bảng So Sánh Tổng Hợp

| Tiêu Chí | Servlet/JSP (Lab 7) | JSF (Lab 8) |
|----------|---------------------|-----------|
| **Data Binding** | Thủ công (request.getParameter) | Tự động (EL binding) |
| **Validation** | Code thủ công | Khai báo (validators) |
| **Message Handling** | request attributes, URL params | FacesMessage |
| **Navigation** | sendRedirect, forward | Return string, rules |
| **Code Separation** | Tách rõ (Servlet, JSP) | Rõ hơn (Bean, XHTML) |
| **Component Reuse** | JSP Include (static) | Facelets template |
| **Lifecycle** | Đơn giản | Phức tạp (6 giai đoạn) |
| **Learning Curve** | Dễ (cơ bản HTTP) | Khó (framework) |
| **Productivity** | Trung bình | Cao (tự động hóa) |
| **Scalability** | Tốt cho small apps | Tốt cho large apps |

---

## 9. Khi Nào Dùng Cái Nào?

### Dùng Servlet/JSP (Lab 7):
- Ứng dụng nhỏ, đơn giản
- Cần kiểm soát fine-grained
- Legacy project
- Team familiar với HTTP/Servlets

### Dùng JSF (Lab 8):
- Ứng dụng enterprise lớn
- Cần high productivity
- Rich UI components
- Form-heavy applications

---

## 10. Kết Luận

**JSF** là framework hiện đại với:
- ✅ Automatic data binding
- ✅ Built-in validators
- ✅ Component-based
- ✅ Facelets templating
- ✅ High productivity

**Servlet/JSP** là nền tảng cơ bản:
- ✅ Lightweight
- ✅ Easy to learn
- ✅ Full control
- ✅ Foundation for other frameworks

JSF xây dựng trên nền Servlet/JSP nhưng thêm abstraction layer để tăng productivity.

---

**Tác giả**: Lab 8 - JSF Validation  
**Ngày**: 2024  
**Môn học**: Công Nghệ Java - IT3242
