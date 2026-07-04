// package com.consolidation.repository;

// import com.consolidation.model.Federation;
// import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;
// import org.springframework.stereotype.Repository;

// import java.util.List;

// @Repository
// public interface FederationRepository extends JpaRepository<Federation, String> {

//     // Find all federations
//     List<Federation> findAll();

//     // Find by fedcode
//     Federation findByFedcode(String fedcode);
// }

package com.consolidation.repository;

import com.consolidation.model.Federation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FederationRepository extends JpaRepository<Federation, String> {

    // Find all federations
    List<Federation> findAll();

    // Find by fedcode
    Federation findByFedcode(String fedcode);
}


