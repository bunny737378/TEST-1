package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ypc {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public ypc(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ypc)) {
            return false;
        }
        ypc ypcVar = (ypc) obj;
        return ili.a(this.a, ypcVar.a) && ili.a(this.b, ypcVar.b) && ili.a(this.c, ypcVar.c) && ili.a(this.d, ypcVar.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + bjb.d(bjb.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }
}
