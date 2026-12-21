package org.example.pb.repository;

import org.example.pb.modules.TokenBucket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TokenBucketRepository extends JpaRepository<TokenBucket, UUID> {

}
