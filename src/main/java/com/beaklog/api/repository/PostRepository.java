package com.beaklog.api.repository;

import com.beaklog.api.domain.*;
import org.springframework.data.jpa.repository.*;

public interface PostRepository  extends JpaRepository<Post, Long> {

}
