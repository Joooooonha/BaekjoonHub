import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class Solution {
    public int solution(int n){
        int result = 0;

        if(n==2){
            result=1;
        }
        else{
            List<Integer> primeNumbersList = new ArrayList<>();
            primeNumbersList.add(2);
            boolean isPrime;
            int prime;

            int k=2;
            while(k<=n){
                isPrime = true;
                int primeNumberIndex = 0;
                prime = 2;

                while((prime <= Math.sqrt(k) && (primeNumberIndex < primeNumbersList.size()))){
                    prime = primeNumbersList.get(primeNumberIndex);
                    if (k% prime ==0){
                        isPrime = false;
                        break;
                    }
                    ++primeNumberIndex;
                }
                if(isPrime){
                    primeNumbersList.add(k);
                }
                k++;
            }
            Set<Integer> primeNumbersSet = new HashSet<>(primeNumbersList);
            result = primeNumbersSet.size();
        }
        return result;
    }
}

        