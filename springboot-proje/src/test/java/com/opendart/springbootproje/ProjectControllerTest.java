package com.opendart.springbootproje;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:test;DB_CLOSE_DELAY=-1",
        "spring.datasource.username=sa", "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop" })
@AutoConfigureMockMvc
class ProjectControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void kayitEkleVeListele() throws Exception {
        mvc.perform(post("/project").contentType(MediaType.APPLICATION_JSON)
                .content("{\"projectCode\":\"P1\",\"projectName\":\"Ilk proje\"}"))
                .andExpect(status().isCreated());
        mvc.perform(get("/allprojects")).andExpect(status().isOk()).andExpect(jsonPath("$[0].projectCode").value("P1"));
        mvc.perform(get("/projects/1")).andExpect(status().isOk());
        mvc.perform(get("/projects/999")).andExpect(status().isNotFound());
    }
}
