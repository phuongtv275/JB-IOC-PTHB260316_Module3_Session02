package com.example.taskmanagement;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@AutoConfigureMockMvc
@SpringBootTest
class Session02ApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void quanLyTaskVaUserTraDungStatus() throws Exception {
        mockMvc.perform(get("/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(10)));

        mockMvc.perform(get("/tasks").param("search", "Task1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Task1"));

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":20,"title":"Task12","priority":"high","assignedTo":1}
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":20,"title":"Trùng id","priority":"high","assignedTo":1}
                                """))
                .andExpect(status().isBadRequest());

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":11,"title":"Sai user","priority":"high","assignedTo":999}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("User được giao việc không tồn tại"));

        mockMvc.perform(post("/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":12,"title":"","priority":"high","assignedTo":1}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Tiêu đề không được để trống"));

        mockMvc.perform(put("/tasks/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":2,"title":"Task2","priority":"low","assignedTo":1}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

        mockMvc.perform(put("/tasks/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":999,"title":"Không có task","priority":"low","assignedTo":999}
                                """))
                .andExpect(status().isNotFound());

        mockMvc.perform(delete("/tasks/1"))
                .andExpect(status().isNoContent());

        mockMvc.perform(delete("/tasks/111"))
                .andExpect(status().isNotFound());

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk());

        mockMvc.perform(get("/users/999/tasks"))
                .andExpect(status().isNotFound());

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":4,"username":"linh","email":"linh@example.com","role":"user"}
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":4,"username":"trung","email":"trung@example.com","role":"user"}
                                """))
                .andExpect(status().isBadRequest());

        mockMvc.perform(put("/users/4")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"id":4,"username":"linh2","email":"linh2@example.com","role":"admin"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("linh2"));

        mockMvc.perform(delete("/users/4"))
                .andExpect(status().isNoContent());
    }

}
