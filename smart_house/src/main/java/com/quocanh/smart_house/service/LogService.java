package com.quocanh.smart_house.service;



import com.quocanh.smart_house.model.Log;
import com.quocanh.smart_house.repository.LogRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LogService {

    private final LogRepository logRepository;

    public LogService(LogRepository logRepository) {
        this.logRepository = logRepository;
    }

    public Log createLog(String uid, boolean success, String note) {
        Log log = new Log(uid, success, note);
        return logRepository.save(log);
    }

    public boolean canSwipe(String uid) {
        LocalDateTime threeMinutesAgo = LocalDateTime.now().minusMinutes(3);
        List<Log> recent = logRepository.findByUidAndTimeAfter(uid, threeMinutesAgo);

        return recent.stream().filter(Log::isSuccess).count() < 3;
    }

    public List<Log> getAllLogs() {
        return logRepository.findAll();
    }
}
