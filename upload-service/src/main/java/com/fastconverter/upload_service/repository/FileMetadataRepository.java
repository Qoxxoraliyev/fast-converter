package com.fastconverter.upload_service.repository;

import com.fastconverter.upload_service.entity.FileMetadata;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FileMetadataRepository  extends JpaRepository<FileMetadata, UUID> {

}
