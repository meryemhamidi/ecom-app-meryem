package ma.hamidi.supplierservice.repositories;

import ma.hamidi.supplierservice.entities.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}
