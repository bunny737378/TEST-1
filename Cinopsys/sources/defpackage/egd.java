package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class egd {
    public final boolean a;
    public final float b;
    public final g04 c;
    public final dgd d;
    public final yfd e;
    public final agd f;
    public final wfd g;

    public egd(boolean z, float f, g04 g04Var, dgd dgdVar, yfd yfdVar, agd agdVar, wfd wfdVar) {
        this.a = z;
        this.b = f;
        this.c = g04Var;
        this.d = dgdVar;
        this.e = yfdVar;
        this.f = agdVar;
        this.g = wfdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof egd)) {
            return false;
        }
        egd egdVar = (egd) obj;
        return this.a == egdVar.a && cf4.c(this.b, egdVar.b) && e77.i(this.c, egdVar.c) && this.d.equals(egdVar.d) && this.e.equals(egdVar.e) && this.f.equals(egdVar.f) && this.g.equals(egdVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + fk2.b(this.b, Boolean.hashCode(this.a) * 31, 31)) * 31)) * 31)) * 31)) * 31);
    }
}
