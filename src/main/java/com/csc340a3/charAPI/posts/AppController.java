package com.csc340a3.charAPI.posts;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {
  @GetMapping
  public ResponseEntity<String> homePage() {
    String html = "<html> <body><h1>Hello from RestController!</h1>" +
        "<p>Our API endpoints:</p>" +
        " <ul><li><a href=\"/api/chars\">/api/chars</a></li>"+
        "<li><a href=\"/api/chars/1\">/api/chars/{id} (you can replace 1 with any char ID)</a></li>"+
        "<li><a href=\"/api/chars/class?startClass=Lord\">/api/chars/class?startClass=Lord (find chars by starting class)</a></li>"+
        "<li><a href=\"/api/chars/search?query=Chrom\">/api/chars/search?query=Chrom (search chars using name)</a></li>"+
        "</ul>"+
        "<p> Try POST, PUT, and DELETE requests using tools like EchoAPI, Postman, ThunderClient or curl.</p>" +
        "<p> For example, to create a new char, send a POST request to <code>/api/chars</code> with a JSON body like:</p>" +
        "<pre>{\"name\": \"New Character\", \"description\": \"This is the description of a new character.\", \"debutGame\": \"Game name\", \"startClass\": \"Starting Class\"}</pre>" +
        "<p>To update a char, send a PUT request to <code>/api/chars/{id}</code> with a JSON body containing the updated fields.</p>" +
        "<p>To delete a char, send a DELETE request to <code>/api/chars/{id}</code>.</p>"
        +
        " </body></html>";

    return ResponseEntity.status(HttpStatus.OK)
        .contentType(MediaType.TEXT_HTML)
        .body(html);

    }
}