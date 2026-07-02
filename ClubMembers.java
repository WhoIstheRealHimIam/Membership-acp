import java.util.ArrayList;

class MemberInfo {
    private String name;
    private int gradYear;
    private boolean goodStanding;

    public MemberInfo(String n, int year, boolean standing) {
        name = n;
        gradYear = year;
        goodStanding = standing;
    }

    public int getGradYear() {
        return gradYear;
    }

    public boolean inGoodStanding() {
        return goodStanding;
    }
}

public class ClubMembers {
    private ArrayList<MemberInfo> memberList;

    public ClubMembers() {
        memberList = new ArrayList<MemberInfo>();
    }

    // Part (a)
    public void addMembers(String[] names, int gradYear) {
        for (int i = 0; i < names.length; i++) {
            memberList.add(new MemberInfo(names[i], gradYear, true));
        }
    }

    // Part (b)
    public ArrayList<MemberInfo> removeMembers(int year) {
        ArrayList<MemberInfo> graduated = new ArrayList<MemberInfo>();

        for (int i = memberList.size() - 1; i >= 0; i--) {
            if (memberList.get(i).getGradYear() <= year) {
                graduated.add(memberList.get(i));
                memberList.remove(i);
            }
        }

        return graduated;
    }

    public static void main(String[] args) {
        ClubMembers club = new ClubMembers();

        String[] names = { "Alice", "Bob", "Charlie" };

        club.addMembers(names, 2026);

        ArrayList<MemberInfo> grads = club.removeMembers(2026);

        System.out.println("Graduated members: " + grads.size());
    }
}