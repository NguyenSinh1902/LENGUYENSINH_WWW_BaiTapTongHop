package iuh.fit.se.dao;

import iuh.fit.se.entities.DienThoai;
import java.util.List;

public interface DienThoaiDAO {
    List<DienThoai> findAllByNCC(int maNCC);
    List<DienThoai> search(String keyword);
    void save(DienThoai dt);
    void delete(int maDT);
}
