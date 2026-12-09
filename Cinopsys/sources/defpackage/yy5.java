package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yy5 {
    public final jy5 a;
    public final float b;
    public final mb3 c;

    public yy5(jy5 jy5Var, float f, mb3 mb3Var) {
        this.a = jy5Var;
        this.b = f;
        this.c = mb3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yy5)) {
            return false;
        }
        yy5 yy5Var = (yy5) obj;
        return this.a.equals(yy5Var.a) && Float.compare(this.b, yy5Var.b) == 0 && this.c.equals(yy5Var.c);
    }

    public final int hashCode() {
        return (this.c.hashCode() + fk2.b(this.b, this.a.hashCode() * 31, 31)) * 31;
    }

    public final String toString() {
        return "GlassInteractionLightingKey(coordinates=" + this.a + ", edgeSoftnessPx=" + this.b + ", cornerRadii=" + this.c + ", mergedField=null)";
    }
}
