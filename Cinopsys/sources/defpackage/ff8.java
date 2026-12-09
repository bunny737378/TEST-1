package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface ff8 {
    boolean a();

    boolean b();

    boolean c();

    boolean d();

    boolean e();

    void f(String str, Throwable th);

    void g(String str, Throwable th);

    void h(String str);

    void i(String str);

    default boolean j(int i) {
        int iA = ee6.a(i);
        if (iA == 0) {
            return e();
        }
        if (iA == 10) {
            return b();
        }
        if (iA == 20) {
            return d();
        }
        if (iA == 30) {
            return a();
        }
        if (iA == 40) {
            return c();
        }
        throw new IllegalArgumentException("Level [" + ee6.z(i) + "] not recognized.");
    }
}
