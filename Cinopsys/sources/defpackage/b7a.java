package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b7a {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    public b7a(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b7a)) {
            return false;
        }
        b7a b7aVar = (b7a) obj;
        return ili.a(this.a, b7aVar.a) && ili.a(this.d, b7aVar.d) && ili.a(this.b, b7aVar.b) && ili.a(this.e, b7aVar.e) && ili.a(this.c, b7aVar.c) && ili.a(this.f, b7aVar.f) && ili.a(this.g, b7aVar.g);
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + bjb.d(bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.d), 31, this.b), 31, this.e), 31, this.c), 31, this.f);
    }
}
