package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eoh {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public eoh(long j, long j2, long j3, long j4, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof eoh)) {
            return false;
        }
        eoh eohVar = (eoh) obj;
        return ili.a(this.a, eohVar.a) && ili.a(this.b, eohVar.b) && ili.a(this.c, eohVar.c) && ili.a(this.d, eohVar.d) && ili.a(this.e, eohVar.e) && ili.a(this.f, eohVar.f);
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + bjb.d(bjb.d(bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }
}
