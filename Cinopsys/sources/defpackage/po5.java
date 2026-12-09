package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class po5 implements Comparable {
    public static final po5 A;
    public static final po5 t;
    public static final po5 u;
    public static final po5 v;
    public static final po5 w;
    public static final po5 x;
    public static final po5 y;
    public static final po5 z;
    public final int q;

    static {
        po5 po5Var = new po5(100);
        po5 po5Var2 = new po5(200);
        po5 po5Var3 = new po5(300);
        po5 po5Var4 = new po5(400);
        t = po5Var4;
        po5 po5Var5 = new po5(500);
        u = po5Var5;
        po5 po5Var6 = new po5(600);
        v = po5Var6;
        po5 po5Var7 = new po5(700);
        w = po5Var7;
        po5 po5Var8 = new po5(800);
        po5 po5Var9 = new po5(900);
        x = po5Var4;
        y = po5Var5;
        z = po5Var6;
        A = po5Var7;
        bn1.O(po5Var, po5Var2, po5Var3, po5Var4, po5Var5, po5Var6, po5Var7, po5Var8, po5Var9);
    }

    public po5(int i) {
        this.q = i;
        boolean z2 = false;
        if (1 <= i && i < 1001) {
            z2 = true;
        }
        if (z2) {
            return;
        }
        k17.a("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(po5 po5Var) {
        return e77.s(this.q, po5Var.q);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof po5) {
            return this.q == ((po5) obj).q;
        }
        return false;
    }

    public final int hashCode() {
        return this.q;
    }

    public final String toString() {
        return tb2.k(this.q, "FontWeight(weight=", ")");
    }
}
