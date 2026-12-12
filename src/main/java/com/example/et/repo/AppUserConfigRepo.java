package com.example.et.repo;

import com.example.et.model.core.AppUserConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;
import java.util.UUID;

public interface AppUserConfigRepo extends JpaRepository<AppUserConfig, UUID> {
  @Query("""
         select c
         from AppUserConfig c
         left join fetch c.appUser u
         left join fetch c.paymentMode p
         where c.appUser.id = :userId
      """)
  Optional<AppUserConfig> findByUserId(UUID userId);
}
