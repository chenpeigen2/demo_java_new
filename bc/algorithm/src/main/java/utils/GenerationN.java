package utils;

public class GenerationN {
    private static final int M;
    private static final int H;

    static {
        M = 20;
        H = 12;
    }

    private int m;
    private float λ;

    public GenerationN(int m, float λ) {
        this.m = m;
        this.λ = λ;
    }

    public static float C(int lower, int upper) {
        float up = NumPlex(lower);
        long low = NumPlex(upper) * NumPlex(lower - upper);
        return up / low;
    }

    /**
     * 普通的循环方法求阶乘
     */
    public static long NumPlex(int num) {
        long sum = 1;
        if (num < 0) {
            throw new IllegalArgumentException("需要计算的参数必须为正数！");//抛出不合理参数异常
        }
        for (int i = 1; i <= num; i++) {
            sum *= i;
        }
        return sum;
    }

    private long getTop() {
        long ans = 0;
        for (int i = (int) Math.ceil(λ * m); i <= m; i++) {
            ans += (C(H, i) * C(M - H, m - i));
        }
        return ans;
    }

    private long getBase() {
        long ans = 0;
        for (int i = (int) Math.ceil(λ * m); i <= m; i++) {
            ans += (C(H, i) * C(M - H, m - i) + C(H, m - i) * C(M - H, i));
        }
        return ans;
    }

    public float infPBA() {
        System.out.println(getTop());
        System.out.println(getBase());
        return (float) getTop() / (float) getBase();
    }

    public static void main(String[] args) {
        var app = new GenerationN(4, 0.767f);
        var ans = app.infPBA();
        System.out.println(ans);
    }
}
