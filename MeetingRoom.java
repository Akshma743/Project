import java.util.*;

class Meeting {
    int start, end;

    Meeting(int s, int e) {
        start = s;
        end = e;
    }
}

public class MeetingRoom {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of meetings: ");
        int n = sc.nextInt();

        Meeting[] m = new Meeting[n];

        System.out.println("Enter start time and end time:");

        for(int i=0;i<n;i++)
            m[i]=new Meeting(sc.nextInt(),sc.nextInt());

        Arrays.sort(m,(a,b)->a.end-b.end);

        int count=1;
        int lastEnd=m[0].end;

        System.out.println("Selected Meetings:");
        System.out.println(m[0].start+" "+m[0].end);

        for(int i=1;i<n;i++){
            if(m[i].start>=lastEnd){
                System.out.println(m[i].start+" "+m[i].end);
                count++;
                lastEnd=m[i].end;
            }
        }

        System.out.println("Maximum Meetings = "+count);

        sc.close();
    }
}