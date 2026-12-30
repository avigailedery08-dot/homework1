import java.util.Scanner;

public class h2 {

    public static void main(String[] args) {

    }

    //תרגיל 1
    public static boolean isThereABiggerNum(int[] arr, int num) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > num) {
                return true;
            }
        }
        return false;
    }

    //תרגיל 2
    public static int[] combinationOfArray(int[] arr1, int[] arr2) {
        int[] arr3 = new int[arr1.length + arr2.length];
        int index = 0;
        for (int i = 0; i < arr1.length; i++) {
            arr3[index] = arr1[i];
            index++;
        }
        for (int i = 0; i < arr2.length; i++) {
            arr3[index] = arr2[i];
            index++;

        }
        return arr3;
    }

    //תרגיל 3
    public static int[] withoutRepetition(int[] arr1) {
        int[] arr2 = new int[arr1.length];
        int count = 0;
        for (int i = 0; i < arr1.length; i++) {
            if (!exists(arr2, count, arr1[i])) {
                arr2[count] = arr1[i];
                count++;
            }
        }
        int[] arr3 = new int[count];
        for (int i = 0; i < arr3.length; i++) {
            arr3[i] = arr2[i];
        }
        return arr3;
    }


    //פעולת עזר למציאת כפילויות
    // כלומר נבדוק האם בcount המספרים הראשונים של המערך קיים המספר num
    public static boolean exists(int[] arr, int count, int num) {
        for (int i = 0; i < count; i++) {
            if (arr[i] == num) {
                return true;
            }
        }
        return false;
    }

    //תרגיל 4
    public static boolean[] evenNumberArray(int[] arr1) {
        boolean[] arr2 = new boolean[arr1.length];
        int index = 0;
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] % 2 == 0) {
                arr2[index] = true;
            } else {
                arr2[index] = false;
            }
            index++;
        }
        return arr2;
    }

    //תרגיל 5
    public static int upAndDown(int[] arr1) {
        int index = whereItsDown(arr1);
        if (index <= 0) {
            return -1;
        } else {
            for (int i = index; i < arr1.length - 1; i++) {
                if (arr1[i] <= arr1[i + 1]) {
                    return -1;
                }
            }
        }
        return index;


    }

    //פעולת עזר שתבדוק באיזה מקום בדיוק במערך מתחיל ירידה
    public static int whereItsDown(int[] arr) {

        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                return i;
            }

        }
        return -1;
    }

    //תרגיל 6
    public static int HowManyTimesDoesNumExist(int[] arr, int num) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == num) {
                count++;
            }
        }
        return count;
    }

    //תרגיל 7
    public static void multiplyEvenIndexBy3(int[] arr) {
        for (int i = 0; i < arr.length; i += 2) {
            arr[i] *= 3;

        }
    }

    //תרגיל 8
    public static int UntilWhenItsBiggerThanNum(int[] array, int number) {
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
            if (sum > number) {
                return i;

            }
        }
        return -1;
    }

    //תרגיל 9
    public static int[] arraySize3(int[] array, int number) {
        int[] array2 = new int[3];
        array2[0] = howManyAreSmallerThanNumber(array, number);
        array2[1] = HowManyTimesDoesNumExist(array, number);
        array[2] = howManyAreBiggerThanNumber(array, number);
        return array2;
    }


    //פעולת עזר הבודקת כמה מספרים במערך קטנים מnumber
    public static int howManyAreSmallerThanNumber(int[] array, int number) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] < number) {
                count++;
            }
        }
        return count;
    }

    //פעןלת עזר הבודקת כמה מספרים במערך גדולים מnumber
    public static int howManyAreBiggerThanNumber(int[] array, int number) {
        int count = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > number) {
                count++;
            }
        }
        return count;
    }

    //תרגיל 10
    public static boolean haveTheSameChar(String str1, String str2) {
        if (str1.charAt(0) == str2.charAt(0) && str1.charAt(str1.length() - 1) == str2.charAt(str2.length() - 1)) {
            return true;
        }
        return false;
    }

    //תרגיל 11
    public static int howManyTimesDoesCharExist(String[] arr, char c) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length(); j++) {
                if (arr[i].charAt(j) == c) {
                    count++;
                }

            }
        }
        return count;
    }


    //תרגיל 13
    public static int howManyTimesThisWordsExist(String[] arr, String target) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].contains(target)) {
                count++;

            }

        }
        return count;
    }

    //תרגיל 12
    public static String reverse(String str) {
        String r = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            r += str.charAt(i);
        }
        return r;
    }

    //תרגיל 13
    public static String mergeString(String str1, String str2) {
        String str3 = "";
        for (int i = 0; i < str1.length(); i++) {
            if (i < str1.length()) {
                str3 += str1.charAt(i);
            }
            if (i < str2.length()) {
                str3 += str2.charAt(i);
            }
        }
        return str3;
    }

    //תרגיל 14
    public static void printAboveAverage() {
        Scanner scanner = new Scanner(System.in);
        int [] arr = new int[10];
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            System.out.print("enter a number");
            int x = scanner.nextInt();
            arr[i]=x;
            sum+=x;

        }
        double average = sum/arr.length;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]> average){
                System.out.println(arr[i]);
            }
        }
    }

    //תרגיל 15
    public static char firstCharTwice(String str){
        for (int i = 0; i < str.length(); i++) {
            for (int j = 0; j < i; j++) {
                if(str.charAt(i)== str.charAt(j)){
                    return str.charAt(i);
                }

            }

        }
        return '0';
    }

    //תרגיל 16
    public static void changingAToC(String [] arr){
        for (int i = 0; i < arr.length; i++) {
           arr[i]= arr[i].replace('a', 'c');

        }
    }

    //תרגיל 17
    public static int theLongestString(String [] arr){
        int max =0;
        int  index = -1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i].length()> max){
                max= arr[i].length();
                index= i;
            }

        }
        return index;
    }

    //תרגיל 18
    public static String stringWithMoreChar(String str1 , String  str2, char x){
        if(countChar(str1 , x) > countChar(str2 , x)){
            return str1;
        } else if (countChar(str1 , x) < countChar(str2 , x)) {
            return str2;
        }
        else{
            return str1 + str2;
        }

    }

    //פעןלת עזר
    public static int countChar(String str , char x){
        int count=0;
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == x){
                count++;
            }

        }
        return count;
    }

    //תרגיל 19
    public static char lastFrequentChar(String str){
        int min=str.length()+1;
        char a = '0';
        for (int i = 0; i < str.length(); i++) {
            int x = countChar(str, str.charAt(i));
            if(x < min){
                min = x;
                 a = str.charAt(i);
            }

        }
        return a;
    }

    //תרגיל 20
    public static boolean ifTheCodeIsStrong(String str){
        if(str.length() != 9){
            return false;
            
        }
        else if (!isThereOneOfThisChar(str, '!') && !isThereOneOfThisChar(str, '&') && !isThereOneOfThisChar(str, '%') && !isThereOneOfThisChar(str, '$')) {
            return false;
        }
        else if (!containTwoNumbers(str)) {
            return false;

        }
        return true;

    }
            
        }

    //פעולת עזר
    public static boolean isThereOneOfThisChar(String str, char a){
        int count=0;
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i)== a){
                    count++;
            }

        }
        if (count >= 1){
            return true;
        }
        return false;
    }

    //עוד פעולת עזר
 public static boolean containTwoNumbers(String str){
    int count=0;
     for (int i = 0; i < str.length(); i++) {

             if(str.charAt(i) >= '0' && str.charAt(i) <= '9'){
                 count++;
             }
     }
     if(count >= 2){
         return true;
     }
     return false;
}

void main() {
}