package com.oakintschool.service;

import com.oakintschool.entity.Notice;
import com.oakintschool.repository.NoticeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NoticeService {

    private final NoticeRepository noticeRepository;

    public NoticeService(NoticeRepository noticeRepository) {
        this.noticeRepository = noticeRepository;
    }

    public List<Notice> getAllNotices() {
        log.debug("Executing getAllNotices in NoticeService");
        List<Notice> notices = noticeRepository.findAll();
        log.info("Returning {} notices", notices.size());
        return notices;
    }

    public Notice createNotice(Notice notice) {
        log.debug("Saving new notice to repository");
        return noticeRepository.save(notice);
    }
}
