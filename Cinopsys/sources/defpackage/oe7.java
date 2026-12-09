package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oe7 {
    public static final ne7 Companion = new ne7();
    public final re7 a;
    public final re7 b;
    public final re7 c;
    public final re7 d;

    public /* synthetic */ oe7(int i, re7 re7Var, re7 re7Var2, re7 re7Var3, re7 re7Var4) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = re7Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = re7Var2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = re7Var3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = re7Var4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oe7)) {
            return false;
        }
        oe7 oe7Var = (oe7) obj;
        return e77.i(this.a, oe7Var.a) && e77.i(this.b, oe7Var.b) && e77.i(this.c, oe7Var.c) && e77.i(this.d, oe7Var.d);
    }

    public final int hashCode() {
        re7 re7Var = this.a;
        int iHashCode = (re7Var == null ? 0 : re7Var.hashCode()) * 31;
        re7 re7Var2 = this.b;
        int iHashCode2 = (iHashCode + (re7Var2 == null ? 0 : re7Var2.hashCode())) * 31;
        re7 re7Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (re7Var3 == null ? 0 : re7Var3.hashCode())) * 31;
        re7 re7Var4 = this.d;
        return iHashCode3 + (re7Var4 != null ? re7Var4.hashCode() : 0);
    }

    public final String toString() {
        return "KlipyGifFile(hd=" + this.a + ", md=" + this.b + ", sm=" + this.c + ", xs=" + this.d + ")";
    }
}
