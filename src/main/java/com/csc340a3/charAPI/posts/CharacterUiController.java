package com.csc340a3.charAPI.posts;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CharacterUiController {

    private final CharacterService charService;

    public CharacterUiController(CharacterService charService) {
        this.charService = charService;
    }

    @GetMapping("/about")
    public String about(){
    return "about";
    } 
    
    @GetMapping("/chars/{id}")
    public String getCharacterbyId(@PathVariable Long id, Model model) {
        Character chara = charService.getCharById(id);
        model.addAttribute("chara", chara);
        return "details";
    }
    
    @GetMapping("/new-char")
    public String newCharacterForm(Model model) {
        model.addAttribute("chara", new Character());
        model.addAttribute("pageTitle", "Create New Character");
        return "new-character-form";
    }

    @PostMapping("/save-char")
    public String createCharacter(Character chara) {
        charService.createChar(chara);
        return "redirect:/chars/" + chara.getCharacterId();
    }

    @GetMapping("/index")
    public String gallery(Model model) {
        model.addAttribute("charaList", charService.getAllChars());
        return "index";
    }

    @GetMapping("/update-char/{id}")
    public Object showUpdateForm(@PathVariable Long id, Model model) {
        Character character= charService.getCharById(id);
        model.addAttribute("character", character);
        model.addAttribute("title", "Update Character: " + id);
        return "character-update";
    }

    @PostMapping("/update-char/{id}")
    public String updateCharacter(@PathVariable Long id, Character updatedChar) {
        Character updatedCharacter = charService.updateChar(id, updatedChar);
        if (updatedCharacter != null) {
            return "redirect:/chars/" + updatedCharacter.getCharacterId();
        }
        return "redirect:/index";
    }

    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable Long id) {
        boolean isDeleted = charService.deleteChar(id);
        if (isDeleted) {
            return "redirect:/index";
        }
        return "redirect:/index/" + id + "?error=true";
    }

    @GetMapping("/search")
    public String searchPosts(String query, Model model) {
        model.addAttribute("charaList", charService.searchChars(query));
        model.addAttribute("pageTitle", "Search Results for: " + query);
        return "index";
    }


}
