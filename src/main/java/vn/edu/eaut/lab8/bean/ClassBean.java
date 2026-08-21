package vn.edu.eaut.lab8.bean;

import javax.faces.bean.ApplicationScoped;
import javax.faces.bean.ManagedBean;
import javax.faces.model.SelectItem;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@ManagedBean(name = "classBean")
@ApplicationScoped
public class ClassBean implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<SelectItem> classes;

    public ClassBean() {
        classes = new ArrayList<>();
        classes.add(new SelectItem("", "-- Chọn lớp --"));
        classes.add(new SelectItem("D20CQCN01", "D20CQCN01"));
        classes.add(new SelectItem("D20CQCN02", "D20CQCN02"));
        classes.add(new SelectItem("D20CQCN03", "D20CQCN03"));
        classes.add(new SelectItem("D20CNPM01", "D20CNPM01"));
        classes.add(new SelectItem("D20CNPM02", "D20CNPM02"));
    }

    public List<SelectItem> getClasses() {
        return classes;
    }
}
