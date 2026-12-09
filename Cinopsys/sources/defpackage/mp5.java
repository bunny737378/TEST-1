package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mp5 implements Comparable {
    public final int q;
    public final int t;
    public final String u;
    public final String v;

    public mp5(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.q = i;
        this.t = i2;
        this.u = str;
        this.v = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        mp5 mp5Var = (mp5) obj;
        mp5Var.getClass();
        int i = this.q - mp5Var.q;
        return i == 0 ? this.t - mp5Var.t : i;
    }
}
