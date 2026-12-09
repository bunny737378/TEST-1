package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t67 {
    public final int a;
    public final int b;
    public final bm7 c;

    public t67(int i, int i2, bm7 bm7Var) {
        this.a = i;
        this.b = i2;
        this.c = bm7Var;
        if (i < 0) {
            m17.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        m17.a("size should be > 0");
    }
}
