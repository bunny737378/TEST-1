package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ivg {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public ivg(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ivg)) {
            return false;
        }
        ivg ivgVar = (ivg) obj;
        return this.a == ivgVar.a && this.b == ivgVar.b && this.c == ivgVar.c && this.d == ivgVar.d && this.e == ivgVar.e && this.f == ivgVar.f && this.g == ivgVar.g && this.h == ivgVar.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sbO = bvc.o("SynopsisSupport(comments=", this.a, ", hide=", this.b, ", note=");
        ee6.t(sbO, this.c, ", rewatch=", this.d, ", viewHistory=");
        ee6.t(sbO, this.e, ", collection=", this.f, ", favourite=");
        return lra.s(sbO, this.g, ", customLists=", this.h, ")");
    }
}
