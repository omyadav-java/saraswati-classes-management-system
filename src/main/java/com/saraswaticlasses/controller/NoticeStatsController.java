package com.saraswaticlasses.controller;

import com.saraswaticlasses.model.Notice;
import com.saraswaticlasses.model.Stats;
import com.saraswaticlasses.repository.NoticeRepository;
import com.saraswaticlasses.repository.StatsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class NoticeStatsController {

    @Autowired
    private NoticeRepository noticeRepo;

    @Autowired
    private StatsRepository statsRepo;

    // ADD NOTICE

    @PostMapping("/updateNotice")
    public String updateNotice(@RequestBody Notice notice) {

        noticeRepo.deleteAll();

        noticeRepo.save(notice);

        return "Notice Updated Successfully";

    }

    // GET ALL NOTICES

    @GetMapping("/allNotices")
    public List<Notice> getAllNotices() {

        return noticeRepo.findAll();
    }

    // DELETE NOTICE

    @DeleteMapping("/deleteAllNotices")
    public String deleteAllNotices() {

        noticeRepo.deleteAll();

        return "All Notices Deleted";

    }
    @PostMapping("/saveNotice")
    public String saveNotice(@RequestBody Notice notice) {

        noticeRepo.save(notice);

        return "Notice Saved Successfully";

    }
    @DeleteMapping("/deleteNotice/{id}")
    public String deleteNotice(@PathVariable Integer id) {

        noticeRepo.deleteById(id);

        return "Notice Deleted";

    }

    // SAVE STATS

    @PostMapping("/saveStats")
    public Stats saveStats(
            @RequestBody Stats stats) {

        return statsRepo.save(stats);
    }

    // GET STATS

    @GetMapping("/getStats")
    public List<Stats> getStats() {

        return statsRepo.findAll();
    }
}