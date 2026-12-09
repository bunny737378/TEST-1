package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rz5 {
    public final o16 a;
    public final o26 b;
    public final n26 c;
    public final h06 d;
    public final lz5 e;
    public final oz5 f;

    public rz5(o16 o16Var, o26 o26Var, n26 n26Var, h06 h06Var, lz5 lz5Var, oz5 oz5Var) {
        this.a = o16Var;
        this.b = o26Var;
        this.c = n26Var;
        this.d = h06Var;
        this.e = lz5Var;
        this.f = oz5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rz5)) {
            return false;
        }
        rz5 rz5Var = (rz5) obj;
        return this.a.equals(rz5Var.a) && this.b == rz5Var.b && this.c == rz5Var.c && this.d == rz5Var.d && this.e.equals(rz5Var.e) && this.f == rz5Var.f;
    }

    public final int hashCode() {
        return (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 29791)) * 31)) * 31)) * 31)) * 961)) * 31;
    }

    public final String toString() {
        return "GlassNodeConfiguration(style=" + this.a + ", performanceMode=null, interactionSource=null, interactionTransformTarget=" + this.b + ", interactionTransformPivot=" + this.c + ", interactionReducedMotionPolicy=" + this.d + ", member=" + this.e + ", surfaceSnapshot=null, memberTransition=" + this.f + ", groupKey=null)";
    }
}
