import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

class Solution {
    public int solution(int n) {
        if (n == 2) {
            //System.out.println(1);
            return 1;
        }

        List<Integer> primeNumbers = new ArrayList<>();
        primeNumbers.add(2);
        boolean isPrime;
        int prime;

        int k = 2;
        while (k <= n){
            isPrime = true; // 소수 탐지 결과 반환
            int primeNumberIndex=0; // k값을 나눌 소수 p의 인덱스
            prime = primeNumbers.get(primeNumberIndex); // 소수 p 대입

            // k/2보다 작은 소수 p에 대해서만 나눠서 비교
            // 소수 리스트 범위 넘어가면 비교 중단
            while ((prime <= k / 2) && (primeNumberIndex < primeNumbers.size())) {
                prime = primeNumbers.get(primeNumberIndex);
                if (k % prime == 0) {
                    isPrime = false;
                    break;
                }
                primeNumberIndex
            }
            if(isPrime){
                if (!primeNumbers.contains(k)) {
                    primeNumbers.add(k);
                }
            }

            //다음 정수 K 비교
            k++;

        }

        int totalPrimeCount = primeNumbers.toArray().length;
//        System.out.println("primeNumbers = " + primeNumbers);
        return = totalPrimeCount;
    }
}