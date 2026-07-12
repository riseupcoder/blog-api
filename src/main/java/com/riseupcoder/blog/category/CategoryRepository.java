package com.riseupcoder.blog.category;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

	@Query(value = "SELECT EXISTS(SELECT 1 FROM categories where LOWER(name) = LOWER(:categoryName))",
			nativeQuery = true)
	boolean existsByCategoryName(String categoryName);

}
