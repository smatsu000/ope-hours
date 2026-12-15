package com.example.demo.controller;

//他の場所にあるファイルを呼び出す(import)

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RecordController {

    // SQLを実行(application.properties から自動で使われるので、SQL接続は不要)
    private final JdbcTemplate jdbc;

    public RecordController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // http://localhost:8080/records を開いたときに動く
    @GetMapping("/records")
    public String records(Model model) {

        String sql = "SELECT id, company, driver, order_no, "
                   + "TIME_FORMAT(start_time, '%H:%i') AS start_time, "
                   + "TIME_FORMAT(finish_time, '%H:%i') AS finish_time, "
                   + "comment_text, "
                   + "DATE_FORMAT(created_at, '%Y/%m/%d %H:%i') AS created_at "
                   + "FROM unload_record ORDER BY id DESC";

        // 取り出した全件を、画面に "rows" という名前で渡す
        model.addAttribute("rows", jdbc.queryForList(sql));

        return "records";   // templates/records.html を表示する
    }
}

