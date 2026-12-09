package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r07 {
    public static final r07 d = new r07(null, null, null);
    public final s1b a;
    public final np6 b;
    public final np6 c;

    public r07(s1b s1bVar, np6 np6Var, np6 np6Var2) {
        this.a = s1bVar;
        this.b = np6Var;
        this.c = np6Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r07)) {
            return false;
        }
        r07 r07Var = (r07) obj;
        return e77.i(this.a, r07Var.a) && e77.i(this.b, r07Var.b) && e77.i(this.c, r07Var.c);
    }

    public final int hashCode() {
        s1b s1bVar = this.a;
        int iHashCode = (s1bVar == null ? 0 : s1bVar.hashCode()) * 31;
        np6 np6Var = this.b;
        int iHashCode2 = (iHashCode + (np6Var == null ? 0 : np6Var.hashCode())) * 31;
        np6 np6Var2 = this.c;
        return iHashCode2 + (np6Var2 != null ? np6Var2.hashCode() : 0);
    }

    public final String toString() {
        return "InfoPanelStyle(contentPadding=" + this.a + ", background=" + this.b + ", textStyle=" + this.c + ")";
    }
}
