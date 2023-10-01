package hu.progmasters.hotel.controller;


import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//import com.javawhizz.fileServer.service.FileUpload;
import hu.progmasters.hotel.service.FileUpload;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

@RestController
@RequestMapping("api/file-upload")
@Slf4j
@Tag(name = "Uploading files")
//@Controller
//@RequiredArgsConstructor
public class FileUploaderController {

    private final FileUpload fileUpload;

    public FileUploaderController(FileUpload fileUpload) {
        this.fileUpload = fileUpload;
    }

    @RequestMapping("/")
    public String home(){
        return "home";
    }
    @PostMapping("/upload")
    public String uploadFile(@RequestParam("image")MultipartFile multipartFile,
                             Model model) throws IOException {
        String imageURL = fileUpload.uploadFile(multipartFile);
        model.addAttribute("imageURL",imageURL);
        return "gallery";
    }

}
