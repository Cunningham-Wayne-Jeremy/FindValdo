package com.find.valdo.jeremy.cunningham.FindValdo;
import com.find.valdo.jeremy.cunningham.FindValdo.PuzzleGenerationService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.awt.image.BufferedImage;
import java.io.IOException;

//
@SpringBootApplication
public class FindValdoApplication {

	public static void main(String[] args) throws IOException, InterruptedException {
        PuzzleGenerationService puzzle = new PuzzleGenerationService();
        PuzzleGenerationService.GeneratedPuzzle image = puzzle.generate("beach",1200,1200);
        SpringApplication.run(FindValdoApplication.class, args);

	}

}
// run it go here http://localhost:8080/