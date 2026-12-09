package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f5e {
    public long a;
    public hxi b;
    public boolean c;
    public float d;
    public final f30 e = new f30(0.0f);
    public f30 f;
    public long g;
    public long h;

    public final dxi a() {
        return this.b;
    }

    public final long b() {
        return this.h;
    }

    public final long c() {
        return this.g;
    }

    public final f30 d() {
        return this.f;
    }

    public final long e() {
        return this.a;
    }

    public final f30 f() {
        return this.e;
    }

    public final float g() {
        return this.d;
    }

    public final boolean h() {
        return this.c;
    }

    public final void i(long j) {
        this.h = j;
    }

    public final void j(boolean z) {
        this.c = z;
    }

    public final void k(long j) {
        this.g = j;
    }

    public final void l(long j) {
        this.a = j;
    }

    public final void m(float f) {
        this.d = f;
    }

    public final String toString() {
        long j = this.a;
        hxi hxiVar = this.b;
        boolean z = this.c;
        float f = this.d;
        f30 f30Var = this.f;
        long j2 = this.g;
        long j3 = this.h;
        StringBuilder sb = new StringBuilder("progress nanos: ");
        sb.append(j);
        sb.append(", animationSpec: ");
        sb.append(hxiVar);
        sb.append(", isComplete: ");
        sb.append(z);
        sb.append(", value: ");
        sb.append(f);
        sb.append(", start: ");
        sb.append(this.e);
        sb.append(", initialVelocity: ");
        sb.append(f30Var);
        bjb.B(sb, ", durationNanos: ", j2, ", animationSpecDuration: ");
        sb.append(j3);
        return sb.toString();
    }
}
