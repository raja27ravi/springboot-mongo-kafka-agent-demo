//package com.example.demo.common;
//
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Comparator;
//import java.util.List;
//import java.util.stream.Collectors;
//
//public class test {
//    //java8 we need o filter out empty or null values in array list
//
//
//
//    public static void main(String[] args)
//    {
//
////        List<String> inputList = Arrays.asList("Apple","",null,"Banan","Dog");
////
////        List<String> filterdList = inputList.stream().filter(
////                s ->  s !=null && !s.trim().isEmpty())
////                        .collect(Collectors.toList());
////        System.out.println(filterdList);
//
//
//        //second largest number in arraylist
//
//        List<Integer> inputList = Arrays.asList(10,589,56,5,250,20);
//
//        List<Integer> secLargest = inputList.stream().distinct()
//                .sorted(Comparator.reverseOrder())
//                .collect(Collectors.toList());
//
//        if(secLargest.size() < 2)
//        {
//            System.out.println("No second largest number exist");
//        }
//
//        else {
//            System.out.println("Second largest is : " + secLargest.get(1));
//        }
//
//    }
//}
//
//
//public interface PaymentStrgty{
//
//
//    void pay(int amount)
//
//        }
//
//
//        class creditcardPaymenet implemnt paymentstrgty{
//
//    public void pay (int amount )
//    {
//
//
//    }
//        }
//
//        class Paypaypayment implemnts payment stgty(
//
//        {
//
//            void pay(int amount )
//        }
//)
//
//
//class paymentcontext{
//
//    private paymentstrgt stragety;
//
//    public paymentcontecxt(paymentstrgty strgt){
//
//        this.strgty = strgty
//    }
//
//    publicv void executepayment(int amount )
//    {
//        stragety.pay(amount)
//    }
//}
//psvm(
//        paymentsrgty strgty = new Creditpaypayment();
//        paymnetcontext ocntext = new paymentcontext(strgty)
//                context.executepayment(100);
//)
//
//
//
//Select MAX(Salary) As SecondHighestSalary
//    From Employees
//            Where Salary < (Select MAX(Salary) from Employees)
//
//
