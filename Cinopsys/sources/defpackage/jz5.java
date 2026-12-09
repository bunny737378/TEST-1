package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jz5 {
    public final long a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public jz5(float f, float f2, float f3, float f4, long j) {
        this.a = j;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }

    public final boolean a() {
        return this.c > 0.0f && this.b > 0.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jz5)) {
            return false;
        }
        jz5 jz5Var = (jz5) obj;
        return rma.c(this.a, jz5Var.a) && Float.compare(this.b, jz5Var.b) == 0 && Float.compare(this.c, jz5Var.c) == 0 && Float.compare(this.d, jz5Var.d) == 0 && Float.compare(this.e, jz5Var.e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.e) + fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        String strK = rma.k(this.a);
        StringBuilder sb = new StringBuilder("GlassInteractionUniforms(position=");
        sb.append(strK);
        sb.append(", radiusPx=");
        sb.append(this.b);
        sb.append(", lightingIntensity=");
        tb2.z(sb, this.c, ", refractionMultiplier=", this.d, ", whitePointDelta=");
        return bvc.k(sb, this.e, ")");
    }
}
