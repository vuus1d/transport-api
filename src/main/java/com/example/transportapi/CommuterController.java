package com.example.transportapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.List;

@RestController
public class CommuterController {

    private final CommuterDAO dao = new CommuterDAO();

    @GetMapping("/commuters")
    public List<Commuter> getAll() throws SQLException {
        return dao.getAllCommuters();
    }
}
