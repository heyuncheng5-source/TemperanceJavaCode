package com.tt.testoop;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

/*要求实现的功能(method)：
    1.显示菜单；
    2.展示明细；
    3.能收益入账；
    4.能消费；
    5.退出系统*/
public class SmallChangeOOP {
    //先把属性拿来：
    char key = ' ';
    //零钱通明细的页面：
    String details = "==========明细===========";
    String note = " ";//消费原因
    double incomeMoney = 0;//收益金额（不能叫 income，会和 income() 方法重名）
    double summary = 0;
    double expense = 0;
    Date date = new Date();//初始化日期
    //将日期输出格式化：
    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH-mm");
    char key1 = ' ';
    boolean loop = true;//loop为true，若不进行操作则一直显示菜单
    //Scanner 提升为成员变量，这样各个方法都能用同一个 scanner
    Scanner scanner = new Scanner(System.in);

    //第一个method：显示菜单
    public void printMenu() {
        {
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
                        this.printDetails();
                        break;
                    case '2' :
                        this.income();
                        break;
                    case '3' :
                        this.expense();
                        break;
                    case '4' :
                        this.exit();
                        break;
                    default :
                        System.out.println("非法操作，请重新输入合法操作序号");
                }
            } while (loop);
            System.out.println("已退出零钱通系统……");
        }
    }

    //第二个method：展示明细
    public void printDetails() {
        System.out.println(details);
    }

    //第三个method：收益入账
    public void income() {
        //使用while初步审查入账金额是否合理，否则重复要求输入合理金额
        while (true) {
            System.out.print("收益金额：");
            incomeMoney = scanner.nextDouble();
            if(incomeMoney <= 0) {
                System.out.print("收益金额应大于0元！请重新输");
            } else {
                break;
            }
        }
        //审查完合规后再同步余额
        date = new Date();//每次入账都取当前时间
        //同步余额统计：把本次收益累加到余额中
        summary += incomeMoney;
        //拼接入账信息到details(用 += 追加，否则会覆盖之前的明细):
        details += "\n收益入账:+" + incomeMoney + " " + simpleDateFormat.format(date) + " " + "余额:" + summary;
    }

    //第四个method：消费
    public void expense() {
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
    }

    //第五个method：退出
    public void exit() {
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
    }
}
