/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rs.ac.bg.fon.didate0406;

import java.time.LocalDateTime;
import java.util.Random;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

/**
 *
 * @author natal
 */
@ComponentScan(basePackages = {"rs.ac.bg.fon.didate0406"})
public class DiDateApplication {
    @Bean(value = "vreme")
    private LocalDateTime vratiVreme(){
        return LocalDateTime.now();
    }
    
    @Bean(value = "random")
    private int vratiRandom(){
        return new Random().nextInt(101);
    }
}
