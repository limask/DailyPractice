package org;

public class TrainTest03 {
    public class Shuzu{
        public void merge(int[] num1,int[] num2,int m,int n){
            // 从前往后填充，避免覆盖num1的数据，
            int i = m-1;
            int j = n-1;
            int k = m + n -1;

            while(i>0&&j>0){
                if (num1[i]>num2[j]) {
                    num1[k--] = num1[i--];
                }else {
                    num1[k--] = num2[j--];


                }
            }
            // 如果num2还有剩余，则填充
            while(j>=0){
                num1[k--] = num2[j--];

            }

        }


    }

}
