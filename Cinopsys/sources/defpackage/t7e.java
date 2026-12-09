package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t7e {
    public final long a;
    public final float b;
    public final float c;
    public final boolean d;
    public final s7e e;
    public final s7e f;

    public t7e(long j, float f, float f2, boolean z, s7e s7eVar, s7e s7eVar2) {
        this.a = j;
        this.b = f;
        this.c = f2;
        this.d = z;
        this.e = s7eVar;
        this.f = s7eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t7e)) {
            return false;
        }
        t7e t7eVar = (t7e) obj;
        return a57.b(this.a, t7eVar.a) && Float.compare(this.b, t7eVar.b) == 0 && Float.compare(this.c, t7eVar.c) == 0 && this.d == t7eVar.d && this.e.equals(t7eVar.e) && this.f.equals(t7eVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + tb2.d(fk2.b(this.c, fk2.b(this.b, Long.hashCode(this.a) * 31, 31), 31), 31, this.d)) * 31);
    }

    public final String toString() {
        return "SemanticBlurPlan(sampleSize=" + a57.c(this.a) + ", effectiveRadiusPx=" + this.b + ", sigmaPx=" + this.c + ", usesNativeWideBlur=" + this.d + ", horizontalKernel=" + this.e + ", verticalKernel=" + this.f + ")";
    }
}
