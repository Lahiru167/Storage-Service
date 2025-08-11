package org.techwox.storageservice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.techwox.storageservice.Entity.ImageData;

import java.util.Optional;

public interface StorageRepo extends JpaRepository<ImageData,Long> {


   Optional <ImageData> findByName(String fileName);


}
