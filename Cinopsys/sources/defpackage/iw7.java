package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iw7 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public iw7(String str, int i, int i2, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iw7)) {
            return false;
        }
        iw7 iw7Var = (iw7) obj;
        return this.a.equals(iw7Var.a) && this.b == iw7Var.b && this.c == iw7Var.c && e77.i(this.d, iw7Var.d);
    }

    public final int hashCode() {
        int iB = bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
        String str = this.d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return b3.k(this.c, ", sharedListId=", this.d, ")", b3.n("ListAddOutcome(listLocalId=", this.b, this.a, ", added=", ", skipped="));
    }
}
