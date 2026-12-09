package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class r0b {
    public final gz5 a;
    public final ez5 b;
    public final t06 c;
    public final float d;

    public r0b(gz5 gz5Var, ez5 ez5Var, t06 t06Var, float f) {
        this.a = gz5Var;
        this.b = ez5Var;
        this.c = t06Var;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0b)) {
            return false;
        }
        r0b r0bVar = (r0b) obj;
        return this.a == r0bVar.a && e77.i(this.b, r0bVar.b) && e77.i(this.c, r0bVar.c) && Float.compare(this.d, r0bVar.d) == 0;
    }

    public final int hashCode() {
        gz5 gz5Var = this.a;
        int iHashCode = (gz5Var == null ? 0 : gz5Var.hashCode()) * 31;
        ez5 ez5Var = this.b;
        int iHashCode2 = (iHashCode + (ez5Var == null ? 0 : ez5Var.hashCode())) * 31;
        t06 t06Var = this.c;
        return Float.hashCode(this.d) + ((iHashCode2 + (t06Var != null ? t06Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "OwnedGlassResponseValue(state=" + this.a + ", owner=" + this.b + ", declaration=" + this.c + ", identity=" + this.d + ")";
    }
}
