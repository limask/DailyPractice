package org;

import java.util.Arrays; // 1. 导入工具包用于打印

public class TrainTest01 {

    // 将 quickSort 改为一个独立的工具类，或者保持内部类但逻辑要独立
    public static class QuickSortHelper {

        // 入口方法：供外部调用
        public void sort(int[] array, int left, int right) {
            // 2. 修正递归终止条件：必须是 left < right
            if (left < right) {
                int pivotIndex = partition(array, left, right);
                // 递归排序左半部分
                sort(array, left, pivotIndex - 1);
                // 递归排序右半部分
                sort(array, pivotIndex + 1, right);
            }
        }

        // 分区逻辑（保持不变，这是标准的 Lomuto 分区方案）
        private int partition(int[] array, int left, int right) {
            int pivot = array[right];
            int i = left;
            for (int j = left; j < right; j++) {
                if (array[j] < pivot) {
                    swap(array, i, j);
                    i++;
                }
            }
            swap(array, i, right);
            return i;
        }

        // 交换逻辑
        private void swap(int[] array, int i, int j) {
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 3, 5, 8, 12, 0, 3, 96};

        // 3. 修正打印方式
        System.out.println("排序前: " + Arrays.toString(array));

        // 创建对象并调用 sort 方法
        QuickSortHelper sorter = new QuickSortHelper();
        sorter.sort(array, 0, array.length - 1);

        System.out.println("排序后: " + Arrays.toString(array));
    }
}