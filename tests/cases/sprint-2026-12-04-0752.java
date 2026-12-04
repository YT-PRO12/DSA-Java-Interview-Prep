class RegressionTest {
    public static void main(String[] args) {
        Solution s=new Solution();
        assert s.openLock(new String[]{"0201","0101","0102","1212","2002"},"0202")==6;
        assert s.openLock(new String[]{"8888"},"0009")==1;
        assert s.openLock(new String[]{"0000"},"8888")==-1;
        assert s.openLock(new String[]{},"0000")==0;
        assert s.openLock(new String[]{"0001"},"0002")==4;
        assert s.openLock(new String[]{"0001","0010","0100","1000"},"0009")==1;
    }
}
