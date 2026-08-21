package vn.edu.eaut.lab8.repository;

import vn.edu.eaut.lab8.model.Sach;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class SachRepository {
    private static final List<Sach> STORE = Collections.synchronizedList(new ArrayList<>());
    private static final AtomicInteger SEQ = new AtomicInteger(1);

    static {
        STORE.add(new Sach(SEQ.getAndIncrement(), "Lập Trình Java", "Hoàng Mạnh Hùng", 2020, "NXB Giáo Dục", 150000));
        STORE.add(new Sach(SEQ.getAndIncrement(), "JSF và Web", "Nguyễn Văn A", 2021, "NXB Công Nghệ", 200000));
    }

    public List<Sach> findAll() {
        return new ArrayList<>(STORE);
    }

    public void save(Sach sach) {
        if (sach.getId() == 0) {
            sach.setId(SEQ.getAndIncrement());
            STORE.add(sach);
        } else {
            for (int i = 0; i < STORE.size(); i++) {
                if (STORE.get(i).getId() == sach.getId()) {
                    STORE.set(i, sach);
                    return;
                }
            }
            STORE.add(sach);
        }
    }

    public void delete(Sach sach) {
        STORE.removeIf(s -> s.getId() == sach.getId());
    }
}
