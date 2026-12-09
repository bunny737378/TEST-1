package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class az5 {
    public final long a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public az5(long j, float f, float f2, float f3, float f4, float f5) {
        this.a = j;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof az5)) {
            return false;
        }
        az5 az5Var = (az5) obj;
        return rma.c(this.a, az5Var.a) && Float.compare(this.b, az5Var.b) == 0 && Float.compare(this.c, az5Var.c) == 0 && Float.compare(this.d, az5Var.d) == 0 && Float.compare(this.e, az5Var.e) == 0 && Float.compare(this.f, az5Var.f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + fk2.b(this.e, fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        String strK = rma.k(this.a);
        StringBuilder sb = new StringBuilder("GlassInteractionRenderState(position=");
        sb.append(strK);
        sb.append(", lightingIntensity=");
        sb.append(this.b);
        sb.append(", refractionMultiplier=");
        tb2.z(sb, this.c, ", whitePointDelta=", this.d, ", scaleX=");
        sb.append(this.e);
        sb.append(", scaleY=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ az5(long j) {
        this(j, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f);
    }
}
