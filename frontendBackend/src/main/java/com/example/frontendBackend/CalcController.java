package com.example.frontendBackend;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;
import java.util.*;

@RestController
public class CalcController {

        @GetMapping("/calc/spiral/{n}")
        public List<Integer> getSpiral(@PathVariable int n) {

            int[][] mat = new int[n][n];

            int value = 1;
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    mat[i][j] = value++;
                }
            }

            return spiral(mat);
        }



        private List<Integer> spiral(int[][] matrix) {

            List<Integer> res = new ArrayList<>();

            int top = 0;
            int bottom = matrix.length - 1;
            int left = 0;
            int right = matrix[0].length - 1;

            while (top <= bottom && left <= right) {

                for (int i = left; i <= right; i++) {
                    res.add(matrix[top][i]);
                }
                top++;

                for (int i = top; i <= bottom; i++) {
                    res.add(matrix[i][right]);
                }
                right--;

                if (top <= bottom) {
                    for (int i = right; i >= left; i--) {
                        res.add(matrix[bottom][i]);
                    }
                    bottom--;
                }

                if (left <= right) {
                    for (int i = bottom; i >= top; i--) {
                        res.add(matrix[i][left]);
                    }
                    left++;
                }
            }

            return res;
        }

    @GetMapping("/calc/perfect/{n1}")
    public String perfect(@PathVariable int n1){
        int res = 0;
        for(int i=2;i<n1;i++){
            if(n1%i==0){
                res+=i;
            }
        }
        if(1+res==n1){
            return "It's a perfect number";
        }

        return "It's not a perfect number";

    }

    @GetMapping("/calc/add/{n1}/{n2}")
    public Map<String,Object> addNum(@PathVariable int n1, @PathVariable int n2){
        //int temp = n1+n2;
        return Map.of("Operation","Addition","Result",n1+n2);
    }
    @GetMapping("/calc/sub/{n1}/{n2}")
    public Map<String,Object> subNum(@PathVariable int n1, @PathVariable int n2){
        //int temp = n1+n2;
        return Map.of("Operation","Subraction","Result",n1-n2);
    }
    @GetMapping("/calc/mul/{n1}/{n2}")
    public Map<String,Object> mulNum(@PathVariable int n1, @PathVariable int n2){
        //int temp = n1+n2;
        return Map.of("Operation","Multiplication","Result",n1*n2);
    }
    @GetMapping("/calc/div/{n1}/{n2}")
    public Map<String,Object> divNum(@PathVariable int n1, @PathVariable int n2){
        //int temp = n1+n2;
        return Map.of("Operation","Division","Result",n1/n2);
    }
    @GetMapping("/calc/rem/{n1}/{n2}")
    public Map<String,Object> remNum(@PathVariable int n1, @PathVariable int n2){
        //int temp = n1+n2;
        return Map.of("Operation","Remainder","Result",n1%n2);
    }
    @GetMapping("/calc/sq/{n1}")
    public String sqNum(@PathVariable double n1){
        double temp = Math.sqrt(n1);
        return "Square Root : " + String.format("%.2f",temp);
    }
    @GetMapping("/calc/sin/{n1}")
    public String sinNum(@PathVariable double n1){
        double temp = Math.sin(n1);
        return "Sin value : " + String.format("%.2f",temp);
    }
    @GetMapping("/calc/cos/{n1}")
    public String cosNum(@PathVariable double n1){
        double temp = Math.cos(n1);
        return "Cos value : " + String.format("%.2f",temp);
    }
    @GetMapping("/calc/log/{n1}")
    public String logNum(@PathVariable double n1){
        double temp = Math.log(n1);
        return "Logarithm value : " + String.format("%.2f",temp);
    }
}
