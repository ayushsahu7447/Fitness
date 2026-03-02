package com.project.fitnessEnd.Repositories;

import com.project.fitnessEnd.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // if we change interface to class - error comes or all function need to defines
public interface UserRepository extends JpaRepository<User,String> {

}
