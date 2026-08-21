package vn.edu.eaut.lab8.repository;

import vn.edu.eaut.lab8.model.SinhVien;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class SinhVienRepository {
    private static final List<SinhVien> STORE = Collections.synchronizedList(new ArrayList<>());
    private static final AtomicInteger SEQ = new AtomicInteger(1);

    static {
        // Initialize with sample data
        STORE.add(new SinhVien(SEQ.getAndIncrement(), "Nguyễn Văn A", "nguyenvana@example.com", "0123456789", 20, "3.5", "D20CQCN01"));
        STORE.add(new SinhVien(SEQ.getAndIncrement(), "Trần Thị B", "tranthib@example.com", "0987654321", 21, "3.8", "D20CQCN02"));
    }

    public List<SinhVien> findAll() {
        return new ArrayList<>(STORE);
    }

    public SinhVien findById(int id) {
        return STORE.stream().filter(s -> s.getId() == id).findFirst().orElse(null);
    }

    public void save(SinhVien sv) {
        if (sv.getId() == 0) {
            sv.setId(SEQ.getAndIncrement());
            STORE.add(sv);
        } else {
            // update
            for (int i = 0; i < STORE.size(); i++) {
                if (STORE.get(i).getId() == sv.getId()) {
                    STORE.set(i, sv);
                    return;
                }
            }
            STORE.add(sv);
        }
    }

    public void delete(SinhVien sv) {
        STORE.removeIf(s -> s.getId() == sv.getId());
    }
}
