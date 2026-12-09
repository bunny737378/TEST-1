package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g6f {
    public static final f6f Companion = new f6f();
    public final d6f a;
    public final d6f b;
    public final x5f c;
    public final Double d;
    public final String e;

    public /* synthetic */ g6f(int i, d6f d6fVar, d6f d6fVar2, x5f x5fVar, Double d, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d6fVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = d6fVar2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = x5fVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = d;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g6f)) {
            return false;
        }
        g6f g6fVar = (g6f) obj;
        return e77.i(this.a, g6fVar.a) && e77.i(this.b, g6fVar.b) && e77.i(this.c, g6fVar.c) && e77.i(this.d, g6fVar.d) && e77.i(this.e, g6fVar.e);
    }

    public final int hashCode() {
        d6f d6fVar = this.a;
        int iHashCode = (d6fVar == null ? 0 : d6fVar.a.hashCode()) * 31;
        d6f d6fVar2 = this.b;
        int iHashCode2 = (iHashCode + (d6fVar2 == null ? 0 : d6fVar2.a.hashCode())) * 31;
        x5f x5fVar = this.c;
        int iHashCode3 = (iHashCode2 + (x5fVar == null ? 0 : x5fVar.hashCode())) * 31;
        Double d = this.d;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.e;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklCheckInRequest(movie=");
        sb.append(this.a);
        sb.append(", show=");
        sb.append(this.b);
        sb.append(", episode=");
        sb.append(this.c);
        sb.append(", progress=");
        sb.append(this.d);
        sb.append(", message=");
        return tb2.q(sb, this.e, ")");
    }

    public g6f(d6f d6fVar, d6f d6fVar2, x5f x5fVar, String str, int i) {
        d6fVar = (i & 1) != 0 ? null : d6fVar;
        d6fVar2 = (i & 2) != 0 ? null : d6fVar2;
        x5fVar = (i & 4) != 0 ? null : x5fVar;
        this.a = d6fVar;
        this.b = d6fVar2;
        this.c = x5fVar;
        this.d = null;
        this.e = str;
    }
}
