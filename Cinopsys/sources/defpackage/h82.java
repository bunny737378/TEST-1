package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h82 {
    public static final f82 Companion = new f82();
    public final r62 a;
    public final r62 b;
    public final r62 c;
    public final String d;

    public /* synthetic */ h82(int i, r62 r62Var, r62 r62Var2, r62 r62Var3, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = r62Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = r62Var2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = r62Var3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h82)) {
            return false;
        }
        h82 h82Var = (h82) obj;
        return e77.i(this.a, h82Var.a) && e77.i(this.b, h82Var.b) && e77.i(this.c, h82Var.c) && e77.i(this.d, h82Var.d);
    }

    public final int hashCode() {
        r62 r62Var = this.a;
        int iHashCode = (r62Var == null ? 0 : r62Var.hashCode()) * 31;
        r62 r62Var2 = this.b;
        int iHashCode2 = (iHashCode + (r62Var2 == null ? 0 : r62Var2.hashCode())) * 31;
        r62 r62Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (r62Var3 == null ? 0 : r62Var3.hashCode())) * 31;
        String str = this.d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "CheckInRequest(movie=" + this.a + ", episode=" + this.b + ", show=" + this.c + ", message=" + this.d + ")";
    }

    public h82(r62 r62Var, r62 r62Var2, String str, int i) {
        r62Var = (i & 1) != 0 ? null : r62Var;
        r62Var2 = (i & 2) != 0 ? null : r62Var2;
        this.a = r62Var;
        this.b = r62Var2;
        this.c = null;
        this.d = str;
    }
}
