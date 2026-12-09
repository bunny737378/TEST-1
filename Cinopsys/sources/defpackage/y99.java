package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class y99 {
    public static final x99 Companion = new x99();
    public final String a;
    public final wa7 b;
    public final String c;

    public /* synthetic */ y99(int i, String str, wa7 wa7Var, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = wa7Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y99)) {
            return false;
        }
        y99 y99Var = (y99) obj;
        return e77.i(this.a, y99Var.a) && e77.i(this.b, y99Var.b) && e77.i(this.c, y99Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        wa7 wa7Var = this.b;
        int iHashCode2 = (iHashCode + (wa7Var == null ? 0 : wa7Var.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistWriteError(type=");
        sb.append(this.a);
        sb.append(", ids=");
        sb.append(this.b);
        sb.append(", error=");
        return tb2.q(sb, this.c, ")");
    }
}
