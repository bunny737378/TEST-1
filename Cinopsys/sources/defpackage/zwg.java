package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zwg {
    public static final zwg e = new zwg(null, null, null, null);
    public final t5h a;
    public final e6h b;
    public final wl2 c;
    public final Float d;

    public zwg(t5h t5hVar, e6h e6hVar, wl2 wl2Var, Float f) {
        this.a = t5hVar;
        this.b = e6hVar;
        this.c = wl2Var;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zwg)) {
            return false;
        }
        zwg zwgVar = (zwg) obj;
        return e77.i(this.a, zwgVar.a) && e77.i(this.b, zwgVar.b) && e77.i(this.c, zwgVar.c) && e77.i(this.d, zwgVar.d);
    }

    public final int hashCode() {
        t5h t5hVar = this.a;
        int iHashCode = (t5hVar == null ? 0 : t5hVar.hashCode()) * 31;
        e6h e6hVar = this.b;
        int iHashCode2 = (iHashCode + (e6hVar == null ? 0 : Long.hashCode(e6hVar.a))) * 31;
        wl2 wl2Var = this.c;
        int iHashCode3 = (iHashCode2 + (wl2Var == null ? 0 : Long.hashCode(wl2Var.a))) * 31;
        Float f = this.d;
        return iHashCode3 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        return "TableStyle(headerTextStyle=" + this.a + ", cellPadding=" + this.b + ", borderColor=" + this.c + ", borderStrokeWidth=" + this.d + ")";
    }
}
