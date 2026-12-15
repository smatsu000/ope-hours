package com.example.demo.controller;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TestController {

    private final JdbcTemplate jdbc;

    public TestController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // 入力画面
    @GetMapping("/form")
    public String form() {
        return "form";
    }

    // 確認画面へ。名前はform.htmlのnameと同じ
    @PostMapping("/confirm")
    public String confirm(@RequestParam(name = "company") String company,
                          @RequestParam(name = "driver") String driver,
                          @RequestParam(name = "order_no") String orderNo,
                          @RequestParam(name = "startTime", defaultValue = "") String startTime,
                          @RequestParam(name = "finishTime", defaultValue = "") String finishTime,
                          @RequestParam(name = "comment", defaultValue = "") String comment,
                          Model model) {
        model.addAttribute("company", company);
        model.addAttribute("driver", driver);
        model.addAttribute("order_no", orderNo);
        model.addAttribute("startTime", startTime);
        model.addAttribute("finishTime", finishTime);
        model.addAttribute("comment", comment);
        return "confirm";
    }

    // confirm押下後の登録とデータベース保存
    @PostMapping("/register")
    public String register(@RequestParam(name = "company") String company,
                           @RequestParam(name = "driver") String driver,
                           @RequestParam(name = "order_no") String orderNo,
                           @RequestParam(name = "startTime", defaultValue = "") String startTime,
                           @RequestParam(name = "finishTime", defaultValue = "") String finishTime,
                           @RequestParam(name = "comment", defaultValue = "") String comment) {

        String sql = "INSERT INTO unload_record "
                   + "(company, driver, order_no, start_time, finish_time, comment_text) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        jdbc.update(sql, company, driver, orderNo,
                emptyToNull(startTime), emptyToNull(finishTime), comment);

        return "redirect:/complete";
    }

    @GetMapping("/complete")
    public String complete() {
        return "complete";
    }

    // 時刻が空欄のときは、空文字ではなくnullをデータベースに渡す
    private String emptyToNull(String s) {
        return (s == null || s.isEmpty()) ? null : s;
    }
}
