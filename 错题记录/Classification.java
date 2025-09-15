
package 错题记录;

import javax.security.auth.Subject;
import java.util.ArrayList;
import java.util.Objects;

public class Classification {

    private String person;
    private String subject;
    private int count;
    public Classification(String a,String b)
    {
        this.person=a;
        this.subject=b;
        this.count=0;
    }


    //getter

    public String getPerson() {
        return person;
    }

    public String getSubject() {
        return subject;
    }
    public int getCount() {
        return count;
    }

    public void add(int m)
    {
        this.count+=m;
    }

    public boolean equals(Object c){//判断学科是否存在

        if (this == c) return true;
        if (c == null || getClass() != c.getClass()) return false;
        Classification that = (Classification) c;
        return Objects.equals(subject, that.subject);
    }
    public int hashCode() {
        return Objects.hash(subject);
    }
}


