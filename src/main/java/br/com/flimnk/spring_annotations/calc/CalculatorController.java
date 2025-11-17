package br.com.flimnk.spring_annotations.calc;

import br.com.flimnk.spring_annotations.annotation.Calc;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {

    @PostMapping("/calc/divisao")
    @Calc
    public ResponseEntity<Integer> hello(@RequestParam("v1") String v1,
                                        @RequestParam("v2") String  v2  ){
        return ResponseEntity.ok().body(Integer.valueOf(v1) / Integer.valueOf(v2));
    }
}
