package com.itproger.shop.controllers;

import com.itproger.shop.models.User;
import com.itproger.shop.repo.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.itproger.shop.models.Item;
import com.itproger.shop.repo.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;

import java.security.Principal;

@Controller
public class ItemController {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/item/add")
    public String add(){
        return "add-item";
    }

    @PostMapping("/item/add")
    public String store(
           Principal principal,
            @RequestParam String title,
            @RequestParam String image,
            @RequestParam String price,
            @RequestParam String info
    ){
        User user = userRepository.findByUsername(principal.getName());
   Item item = new Item(title, info, image, Short.parseShort(price), user);
   itemRepository.save(item);
   return "redirect:/";
    }

    @GetMapping("/item/{id}")
    public String showItem(@PathVariable(value = "id") long id, Model model){
        Item item = itemRepository.findById(id).orElse(new Item());
        model.addAttribute("item", item);
        return "show-item";
    }

    @GetMapping("/item/{id}/update")
    public String update(@PathVariable(value = "id") long id, Model model){
        Item item = itemRepository.findById(id).orElse(new Item());
        model.addAttribute("item", item);
        return "item-update";
    }

    @PostMapping("/item/{id}/update")
    public String updateItem(
            @PathVariable(value = "id") long id,
            @RequestParam String title,
            @RequestParam String image,
            @RequestParam String price,
            @RequestParam String info
    ){
        Item item = itemRepository.findById(id).orElse(new Item());
        item.setTitle(title);
        item.setImage(image);
        item.setInfo(info);
        item.setPrice(Short.parseShort(price));
        itemRepository.save(item);
        return "redirect:/item/" + id;
    }

    @PostMapping("/item/{id}/delete")
    public String itemDelete(@PathVariable(value = "id") long id){
        Item item = itemRepository.findById(id).orElse(new Item());
        itemRepository.delete(item);
        return "redirect:/";
    }


}
