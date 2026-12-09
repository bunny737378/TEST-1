package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c3f {
    public static final b3f Companion = new b3f();
    public final krf a;
    public final String b;
    public final String c;

    public /* synthetic */ c3f(int i, krf krfVar, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = krfVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
    }

    public final krf a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c3f)) {
            return false;
        }
        c3f c3fVar = (c3f) obj;
        return e77.i(this.a, c3fVar.a) && e77.i(this.b, c3fVar.b) && e77.i(this.c, c3fVar.c);
    }

    public final int hashCode() {
        krf krfVar = this.a;
        int iHashCode = (krfVar == null ? 0 : krfVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklAddStatusRequest(ids=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", watchedAt=");
        return tb2.q(sb, this.c, ")");
    }
}
