package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class u9h {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final s0h g;

    public u9h(long j, long j2, long j3, long j4, long j5, long j6, s0h s0hVar) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = s0hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u9h)) {
            return false;
        }
        u9h u9hVar = (u9h) obj;
        return ili.a(this.a, u9hVar.a) && ili.a(this.b, u9hVar.b) && ili.a(this.c, u9hVar.c) && ili.a(this.d, u9hVar.d) && ili.a(this.e, u9hVar.e) && ili.a(this.f, u9hVar.f) && this.g.equals(u9hVar.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }
}
