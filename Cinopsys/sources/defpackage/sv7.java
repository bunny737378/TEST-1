package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sv7 {
    public final String a;
    public final int b;
    public final String c;
    public final boolean d;

    public sv7(int i, String str, String str2, boolean z) {
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sv7)) {
            return false;
        }
        sv7 sv7Var = (sv7) obj;
        return this.a.equals(sv7Var.a) && this.b == sv7Var.b && e77.i(this.c, sv7Var.c) && this.d == sv7Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + bjb.e(bjb.b(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbN = b3.n("LinkItem(name=", this.b, this.a, ", iconRes=", ", url=");
        sbN.append(this.c);
        sbN.append(", monochromeIcon=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
