package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class lp5 implements Comparable {
    public final int q;
    public final int t;
    public final String u;
    public final String v;

    public lp5(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.q = i;
        this.t = i2;
        this.u = str;
        this.v = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        lp5 lp5Var = (lp5) obj;
        lp5Var.getClass();
        int i = this.q - lp5Var.q;
        return i == 0 ? this.t - lp5Var.t : i;
    }
}
