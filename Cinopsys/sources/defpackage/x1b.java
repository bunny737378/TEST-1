package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x1b implements z1b {
    public final int a;
    public final String b;

    public x1b(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final int a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final co6 c(String str) {
        String str2 = this.b;
        if (str2 == null || xcg.X0(str2)) {
            str2 = null;
        }
        String strConcat = str2 != null ? " ".concat(str2) : null;
        if (strConcat == null) {
            strConcat = "";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(": HTTP ");
        int i = this.a;
        sb.append(i);
        sb.append(strConcat);
        return new co6(i, str2, sb.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1b)) {
            return false;
        }
        x1b x1bVar = (x1b) obj;
        return this.a == x1bVar.a && e77.i(this.b, x1bVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.l("Failure(code=", this.a, ", reason=", this.b, ")");
    }
}
