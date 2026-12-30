package com.tt.test0;
//这个包使用过程编程来构建零钱通项目
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Test0 {
    public static void main(String[] args) {
        /*任务：设计零钱通系统：
          化繁为简：1.先使其能显示菜单并可以做出选择
                   2.使选1后可以进入明细
                   3.完善收益入账和同步余额统计功能
                   4.完善消费出账、同步余额
                   5.增加收益和消费的验证机制：拒绝0及负数的收益金额、拒绝超出余额的消费
                   6.完善退出功能：先判断输入的需求字符是否合法;
                                 然后再根据需求字符来判断是否确定要退出*/
        try (Scanner scanner = new Scanner(System.in)) {
            boolean loop = true;//loop为true，若不进行操作则一直显示菜单
            char key = ' ';
            //零钱通明细的页面：
            String details = "==========明细===========";
            String note = " ";//消费原因
            double income = 0;
            double summary = 0;
            double expense = 0;
            Date date = new Date();//初始化日期
            //将日期输出格式化：
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH-mm");
            char key1 = ' ';
            //选用do-while控制结构是为了一开始就能显示一次菜单：
            do {
                                  //先打印(显示)菜单：
                System.out.println("==========零钱通==========");
                System.out.println("       1.零钱通明细");
                System.out.println("        2.收益入账");
                System.out.println("        3.支付消息");
                System.out.println("        4.退    出");

                System.out.print("请输入想要执行操作的序号：");
                key = scanner.next().charAt(0);
                //选用switch控制结构来实现选择的功能
                switch(key) {
                    case '1' :
                        System.out.println(details);
                        break;
                    case '2' :
                        //使用while初步审查入账金额是否合理，否则重复要求输入合理金额
                        while (true) {
                            System.out.print("收益金额：");
                            income = scanner.nextDouble();
                            if(income <= 0) {
                                System.out.print("收益金额应大于0元！请重新输");
                            } else {
                                break;
                            }
                        }
                        //审查完合规后再同步余额
                        date = new Date();//每次入账都取当前时间
                        //同步余额统计：把本次收益累加到余额中
                        summary += income;
                        //拼接入账信息到details(用 += 追加，否则会覆盖之前的明细):
                        details += "\n收益入账:+" + income + " " + simpleDateFormat.format(date) + " " + "余额:" + summary;
                        break;
                    case '3' :
                        System.out.print("请输入消费金额：");
                        expense = scanner.nextDouble();
                        if (expense <= summary) {
                            summary -= expense;
                            System.out.print("消费说明：");
                            note = scanner.next();
                            date = new Date();//每次出账也取当前时间
                            //拼接出账信息到details(用 += 追加，否则会覆盖之前的明细):
                            details += "\n" + note + ":-" + expense + " " + simpleDateFormat.format(date) + " " + "余额:" + summary;
                        } else {
                            System.out.println("余额不足，无法完成该次消费");
                        }
                        break;
                    case '4' :
                        //为了达到输入y/n以外的字符就重复要求重新输入的效果，我们使用while循环控制结构
                        //先用while来判断输入的字符是否合法：
                        while(true) {
                            System.out.print("确定退出？(y/n)：");
                            key1 = scanner.next().charAt(0);
                            if(key1 == 'y' || key1 == 'n') {
                                break;//字符合法则退出while
                            } else {
                                System.out.print("非法字符！请重新输入合法字符…");
                            }
                        }
                        //判定字符合法则退出while后再根据字符来判断需求
                        if(key1 == 'y') {
                            loop = false;
                        }
                        break;
                    default :
                        System.out.println("非法操作，请重新输入合法操作序号");
                }
            } while (loop);
            System.out.println("已退出零钱通系统……");
        }
    }
}