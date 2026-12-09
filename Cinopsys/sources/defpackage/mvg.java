package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mvg {
    public final String a;
    public final int b;
    public final int c;

    public mvg(int i, int i2, String str) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mvg)) {
            return false;
        }
        mvg mvgVar = (mvg) obj;
        return e77.i(this.a, mvgVar.a) && this.b == mvgVar.b && this.c == mvgVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return bjb.r(b3.n("SystemIdInfo(workSpecId=", this.b, this.a, ", generation=", ", systemId="), this.c, ")");
    }
}
