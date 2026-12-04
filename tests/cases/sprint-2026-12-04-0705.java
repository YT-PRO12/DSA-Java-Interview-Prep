class RegressionTest {
    public static void main(String[] args) {
        MyHashSet set=new MyHashSet();
        assert !set.contains(1);
        set.add(1);set.add(2);
        assert set.contains(1)&&set.contains(2);
        assert !set.contains(3);
        set.add(2);
        assert set.contains(2);
        set.remove(2);
        assert !set.contains(2);
        set.remove(2);
        set.add(0);set.add(1_000_000);
        assert set.contains(0)&&set.contains(1_000_000);
        set.remove(0);set.remove(1_000_000);
        assert !set.contains(0)&&!set.contains(1_000_000);
    }
}
