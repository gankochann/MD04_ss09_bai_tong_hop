package ra.com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.com.model.Category;
import ra.com.model.Seed;
import ra.com.service.CategoryService;
import ra.com.service.SeedService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/seedController")
public class SeedController {

    @Autowired
    private SeedService seedService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/findAll")
    public String findAll(Model model , @RequestParam(name = "page", defaultValue = "1") int page,
                          @RequestParam(name = "size" , defaultValue = "5") int size,
                          @RequestParam(name = "searchName", required = false) String searchName){
        List<Seed> seedList = seedService.findAllAndSearch(searchName, page, size);
        Long count = seedService.countTotalSeedAndSearch(searchName);
        int totalPage = (int) Math.ceil((double)count / size);
        List<Integer> pageList = new ArrayList<>();
        for(int i = 1 ; i<= totalPage; i++){
            pageList.add(i);
        }
        model.addAttribute("pageList",pageList);
        model.addAttribute("seedList",seedList);


        return "listSeeds";
    }

    @GetMapping("/init")
    public String showFormAddSeed(Model model){
        Seed seed = new Seed();
        model.addAttribute("seed", seed);
        List<Category> categoryList = categoryService.findAll();
        model.addAttribute("categoryList",categoryList);
        return "addSeed";
    }

    @PostMapping("/add")
    public String addSeed(Seed seed){
        boolean result = seedService.save(seed);
        if(result){
            return "redirect:/seedController/findAll";
        }else {
            return "error";
        }
    }

    @GetMapping("/edit")
    public String showFormEditSeed(Model model, long id){
        Seed seed = seedService.findById(id);
        model.addAttribute("seed" ,seed);
        List<Category> categoryList = categoryService.findAll();
        model.addAttribute("categoryList",categoryList);
        return "editSeeds";
    }

    @PostMapping("/update")
    public String updateSeed(Seed seed){
        boolean result = seedService.update(seed);
        if(result){
            return "redirect:/seedController/findAll";
        }else {
            return "error";
        }
    }

    @GetMapping("/delete")
    public String deleteSeed(long id){
        boolean result = seedService.delete(id);
        if(result){
            return "redirect:/seedController/findAll";
        }else{
            return "error";
        }
    }

    @GetMapping("/searchSeed")
    public String searchSeed(Model model , String searchName){
        List<Seed> seedList = seedService.findAllSearchName(searchName);
        model.addAttribute("seedList",seedList);
        return  "listSeeds";
    }
}
