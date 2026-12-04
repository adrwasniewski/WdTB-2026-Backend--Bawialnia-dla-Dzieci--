package pl.wsb.bawialnia.room.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.bawialnia.room.entity.PlayRoom;

public interface PlayRoomRepository extends JpaRepository<PlayRoom, Long> {
}