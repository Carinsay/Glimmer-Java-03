
//Readme！！！这是使用ArrayList实现的除了多次统计的其他功能
//感觉还是得换一个数据类型存储->见另一份代码
package 错题记录;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Record {
    public static void main(String[] args) {

        System.out.println("保存错题吗?如果是,则输入姓名;如果不是,请输入finish结束");
        Scanner scanner = new Scanner(System.in);

        while(true)
        {
            String name = scanner.nextLine();

            if(name.equals("finish")){
                System.out.println("终于结束了？！你自己想想你错了多少");
                break;
            }

            String data = scanner.nextLine();

            List<Classification> classificationList = new ArrayList<>();//创建集合存储对象信息

            String[] sub_grade = data.split(",");//以“，”分割得到每一科及其对应数量
            for (int i = 0; i < sub_grade.length; i++) {
                String[] item = sub_grade[i].split(":");//以“：”分割，每个小数组包含学科与错题数的信息

                Classification s1 = new Classification(name, item[0]);//创建科目对象

                boolean exist = false;

                for (Classification k : classificationList) {
                    if (k.equals(s1)) //如果已经存在相同对象。
                    {
                        exist = true;
                        k.add(Integer.parseInt(item[1]));
                        break;
                    }
                }
                if (exist == false) {
                    s1.add(Integer.parseInt(item[1]));//增加错题数量（在这里强制转换为int）
                    classificationList.add(s1);//保存对象到集合中。
                }
            }
            System.out.print("这是排序前" + " ");
            System.out.println(classificationList.get(0).getPerson() + "错的题:");
            for (Classification s : classificationList)//遍历并输出
            {

                System.out.print(s.getSubject() + " ");
                System.out.println(s.getCount());
            }

            //现在进行排序
            int len = classificationList.size();

            for (int i = 0; i < len - 1; i++) //冒泡排序
            {
                for (int j = 0; j < len - 1 - i; j++) {
                    if (classificationList.get(j).getCount() < classificationList.get(j + 1).getCount()) {//有点麻烦
                        Classification temp = classificationList.get(j);
                        classificationList.set(j, classificationList.get(j + 1));
                        classificationList.set(j + 1, temp);
                    }
                }
            }
            System.out.print("这是排序后" + " ");
            System.out.println(classificationList.get(0).getPerson() + "错的题(从多到少):");
            for (Classification s : classificationList)//遍历并输出
            {
                System.out.print(s.getSubject() + " ");
                System.out.println(s.getCount());
            }
            System.out.println("错题最多的科目是:");
            System.out.print(classificationList.get(0).getSubject() + "->");
            System.out.println(classificationList.get(0).getCount() + "道");


        }
    }
}
