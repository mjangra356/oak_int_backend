package com.oakintschool.controller;

import com.oakintschool.entity.Notice;
import com.oakintschool.service.NoticeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/notices")
@CrossOrigin(origins = "*")
@Slf4j
public class NoticeController {

    private final NoticeService noticeService;

    public NoticeController(NoticeService noticeService) {
        this.noticeService = noticeService;
    }

    @GetMapping
    public List<Notice> getAllNotices() {
        log.info("Fetching all notices");
        return noticeService.getAllNotices();
    }

    @PostMapping
    public Notice createNotice(@RequestBody Notice notice) {
        log.info("Creating new notice with title: {}", notice.getTitle());
        return noticeService.createNotice(notice);
    }
}
