package iuh.fit.se.dao;

import iuh.fit.se.entities.NhaCungCap;
import java.util.List;

public interface NhaCungCapDAO {
    List<NhaCungCap> findAll();
    NhaCungCap findById(int maNCC);
    List<NhaCungCap> search(String keyword);
    void save(NhaCungCap ncc);
    void delete(int maNCC);
}
