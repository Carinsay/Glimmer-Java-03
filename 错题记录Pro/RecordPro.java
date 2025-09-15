package 错题记录Pro;
import 错题记录.Classification;

import java.util.*;

public class RecordPro {
    public static void main(String[] args) {

        System.out.println("保存错题吗?如果是,则输入姓名;如果不是,请输入finish结束");
        Scanner scanner = new Scanner(System.in);
        Map<String,List<Classification>> personaldata = new HashMap<>();//尝试用Map存储不同人的数据
        while(true)
        {
            String name = scanner.nextLine();

            if(name.equals("finish")){
                System.out.println("终于结束了？！你(们)自己想想你错了多少");
                break;
            }
            //排序部分

            if(name.equals("check"))//输入check，则进入数据查询模式
            {
                System.out.println("您想查看谁的错题记录？");
                String name2 = scanner.nextLine();
                //Classification list_to_sort = personaldata.get(name2);
                List<Classification> list_to_sort = personaldata.get(name2);
                int len = list_to_sort.size();

                System.out.print("这是排序前" + " ");
                System.out.println(list_to_sort.get(0).getPerson() + "错的题:");
                for (Classification s : list_to_sort)//遍历并输出
                {

                    System.out.print(s.getSubject() + " ");
                    System.out.println(s.getCount());
                }

                for (int i = 0; i < len - 1; i++) //冒泡排序
                {
                    for (int j = 0; j < len - 1 - i; j++) {
                        if (list_to_sort.get(j).getCount() < list_to_sort.get(j + 1).getCount()) {//有点麻烦
                            Classification temp = list_to_sort.get(j);
                            list_to_sort.set(j, list_to_sort.get(j + 1));
                            list_to_sort.set(j + 1, temp);
                        }
                    }
                }


                System.out.print("这是排序后" + " ");
                System.out.println(list_to_sort.get(0).getPerson() + "错的题(从多到少):");
                for (Classification s : list_to_sort)//遍历并输出
                {
                    System.out.print(s.getSubject() + " ");
                    System.out.println(s.getCount());
                }
                System.out.println("错题最多的科目是:");
                System.out.print(list_to_sort.get(0).getSubject() + "->");
                System.out.println(list_to_sort.get(0).getCount() + "道");
                continue;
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
            }//此时该同学错题统计完毕，下面存入map里








            //该存放数据进Map了
            List<Classification> existdata = personaldata.get(name);//如果存在该同学姓名，则取出这个同学的数据ArrayList
            if(existdata ==null) //如果没有该同学的数据，则创建一个
            {
                personaldata.put(name, classificationList);
            }

            else//存在该同学数据，在其基础上添加
            {

                for(Classification item :classificationList)
                {
                    boolean subject_exist =false;//先默认不存在输入的学科

                    for(Classification sub:existdata)//遍历已存在的学科
                    {
                        if(item.getSubject().equals(sub.getSubject()))
                        {
                            sub.add(item.getCount());//在原来的基础上增加
                            subject_exist=true;
                            break;
                        }

                    }
                    if(subject_exist==false)
                    {
                        existdata.add(item);//如果没有该学科，则重新再创建
                    }
                }
            }



        }
//        System.out.println();
//        personaldata.forEach((name,Classification)->{
//            System.out.println("学生:"+name+"的错题记录是");
//            Classification.forEach(i -> System.out.println("科目"+i.getSubject()+"一共有"+i.getCount()+"道，太多了"));
//        });
    }
}
