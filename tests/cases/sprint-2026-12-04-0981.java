class RegressionTest {
    public static void main(String[] args) {
        TimeMap t=new TimeMap();
        t.set("foo","bar",1);
        assert t.get("foo",1).equals("bar");
        assert t.get("foo",3).equals("bar");
        t.set("foo","bar2",4);
        assert t.get("foo",4).equals("bar2");
        assert t.get("foo",5).equals("bar2");
        assert t.get("foo",0).equals("");
        assert t.get("missing",10).equals("");
        t.set("x","later",20);
        t.set("x","earlier",5);
        assert t.get("x",10).equals("earlier");
        assert t.get("x",20).equals("later");
        t.set("x","replace",20);
        assert t.get("x",20).equals("replace");
    }
}
