/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package rs.ac.bg.fon.didate0406;

import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

/**
 *
 * @author natal
 */
@Component
public class DiDate0406 {

    private final LocalDateTime now;
    private final int random;

    @Autowired
    public DiDate0406(@Qualifier("vreme")LocalDateTime now,@Qualifier("random") int random) {
        this.now = now;
        this.random = random;
    }
    
    public static void main(String[] args) {
        ApplicationContext ioc = new AnnotationConfigApplicationContext(DiDateApplication.class);
        DiDate0406 app = ioc.getBean(DiDate0406.class);
        System.out.println(app.now);
        System.out.println(app.random);
    }
}
