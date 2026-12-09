package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class eu3 {
    public static final vt3 Companion = new vt3();
    public static final zt3 a;
    public static final bu3 b;
    public static final bu3 c;

    static {
        new du3(1L).b(1000).b(1000).b(1000).b(60).b(60);
        a = new zt3(1);
        new zt3(7);
        b = new bu3(1);
        new bu3(3);
        c = new bu3(12);
        new bu3(Math.multiplyExact(12, 100));
    }

    public static String a(int i, String str) {
        if (i == 1) {
            return str;
        }
        return i + '-' + str;
    }
}
