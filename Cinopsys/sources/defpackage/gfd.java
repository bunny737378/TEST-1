package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gfd {
    public static final gfd i = new gfd(null, 255);
    public final e6h a;
    public final qj3 b;
    public final u58 c;
    public final fj1 d;
    public final bj2 e;
    public final zwg f;
    public final r07 g;
    public final ffd h;

    public gfd(e6h e6hVar, qj3 qj3Var, u58 u58Var, fj1 fj1Var, bj2 bj2Var, zwg zwgVar, r07 r07Var, ffd ffdVar) {
        this.a = e6hVar;
        this.b = qj3Var;
        this.c = u58Var;
        this.d = fj1Var;
        this.e = bj2Var;
        this.f = zwgVar;
        this.g = r07Var;
        this.h = ffdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gfd)) {
            return false;
        }
        gfd gfdVar = (gfd) obj;
        return e77.i(this.a, gfdVar.a) && e77.i(this.b, gfdVar.b) && e77.i(this.c, gfdVar.c) && e77.i(this.d, gfdVar.d) && e77.i(this.e, gfdVar.e) && e77.i(this.f, gfdVar.f) && e77.i(this.g, gfdVar.g) && e77.i(this.h, gfdVar.h);
    }

    public final int hashCode() {
        e6h e6hVar = this.a;
        int iHashCode = (e6hVar == null ? 0 : Long.hashCode(e6hVar.a)) * 31;
        qj3 qj3Var = this.b;
        int iHashCode2 = (iHashCode + (qj3Var == null ? 0 : qj3Var.hashCode())) * 31;
        u58 u58Var = this.c;
        int iHashCode3 = (iHashCode2 + (u58Var == null ? 0 : u58Var.hashCode())) * 31;
        fj1 fj1Var = this.d;
        int iHashCode4 = (iHashCode3 + (fj1Var == null ? 0 : fj1Var.hashCode())) * 31;
        bj2 bj2Var = this.e;
        int iHashCode5 = (iHashCode4 + (bj2Var == null ? 0 : bj2Var.hashCode())) * 31;
        zwg zwgVar = this.f;
        int iHashCode6 = (iHashCode5 + (zwgVar == null ? 0 : zwgVar.hashCode())) * 31;
        r07 r07Var = this.g;
        int iHashCode7 = (iHashCode6 + (r07Var == null ? 0 : r07Var.hashCode())) * 31;
        ffd ffdVar = this.h;
        return iHashCode7 + (ffdVar != null ? ffdVar.hashCode() : 0);
    }

    public final String toString() {
        return "RichTextStyle(paragraphSpacing=" + this.a + ", headingStyle=" + this.b + ", listStyle=" + this.c + ", blockQuoteGutter=" + this.d + ", codeBlockStyle=" + this.e + ", tableStyle=" + this.f + ", infoPanelStyle=" + this.g + ", stringStyle=" + this.h + ")";
    }

    public /* synthetic */ gfd(ffd ffdVar, int i2) {
        this(null, null, null, null, null, null, null, (i2 & 128) != 0 ? null : ffdVar);
    }
}
