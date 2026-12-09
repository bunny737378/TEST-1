package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l16 {
    public final Object a;
    public final float b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final jz5 f;

    public l16(Object obj, float f, Object obj2, Object obj3, Object obj4, jz5 jz5Var) {
        this.a = obj;
        this.b = f;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = jz5Var;
    }

    public final boolean a(l16 l16Var) {
        return e77.i(this.a, l16Var.a) && Float.compare(this.b, l16Var.b) == 0 && this.c.equals(l16Var.c) && e77.i(this.f, l16Var.f) && e77.i(this.d, l16Var.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l16)) {
            return false;
        }
        l16 l16Var = (l16) obj;
        return e77.i(this.a, l16Var.a) && Float.compare(this.b, l16Var.b) == 0 && this.c.equals(l16Var.c) && e77.i(this.d, l16Var.d) && e77.i(this.e, l16Var.e) && e77.i(this.f, l16Var.f);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (this.c.hashCode() + fk2.b(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31)) * 31;
        Object obj2 = this.d;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.e;
        int iHashCode3 = (iHashCode2 + (obj3 == null ? 0 : obj3.hashCode())) * 31;
        jz5 jz5Var = this.f;
        return iHashCode3 + (jz5Var != null ? jz5Var.hashCode() : 0);
    }

    public final String toString() {
        return "GlassStageInputs(blur=" + this.a + ", depth=" + this.b + ", optical=" + this.c + ", detail=" + this.d + ", rim=" + this.e + ", opticalInteraction=" + this.f + ")";
    }
}
