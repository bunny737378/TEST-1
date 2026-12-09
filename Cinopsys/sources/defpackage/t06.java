package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t06 {
    public final float a;
    public final x3g b;
    public final x3g c;

    public t06(float f, x3g x3gVar, x3g x3gVar2) {
        this.a = f;
        this.b = x3gVar;
        this.c = x3gVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t06)) {
            return false;
        }
        t06 t06Var = (t06) obj;
        return Float.compare(this.a, t06Var.a) == 0 && e77.i(this.b, t06Var.b) && e77.i(this.c, t06Var.c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.a) * 31;
        x3g x3gVar = this.b;
        int iHashCode2 = (iHashCode + (x3gVar == null ? 0 : x3gVar.hashCode())) * 31;
        x3g x3gVar2 = this.c;
        return iHashCode2 + (x3gVar2 != null ? x3gVar2.hashCode() : 0);
    }

    public final String toString() {
        return "GlassResponseValue(value=" + this.a + ", toSpec=" + this.b + ", fromSpec=" + this.c + ")";
    }
}
