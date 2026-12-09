package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dfi {
    public static final cfi Companion = new cfi();
    public final z0a a;
    public final f1f b;
    public final c0e c;
    public final mx4 d;
    public final saa e;
    public final qxc f;

    public /* synthetic */ dfi(int i, z0a z0aVar, f1f f1fVar, c0e c0eVar, mx4 mx4Var, saa saaVar, qxc qxcVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = z0aVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = f1fVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = c0eVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = mx4Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = saaVar;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = qxcVar;
        }
    }

    public final mx4 a() {
        return this.d;
    }

    public final z0a b() {
        return this.a;
    }

    public final saa c() {
        return this.e;
    }

    public final qxc d() {
        return this.f;
    }

    public final f1f e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dfi)) {
            return false;
        }
        dfi dfiVar = (dfi) obj;
        return e77.i(this.a, dfiVar.a) && e77.i(this.b, dfiVar.b) && e77.i(this.c, dfiVar.c) && e77.i(this.d, dfiVar.d) && e77.i(this.e, dfiVar.e) && e77.i(this.f, dfiVar.f);
    }

    public final int f() {
        z0a z0aVar = this.a;
        int i = z0aVar != null ? z0aVar.c : 0;
        mx4 mx4Var = this.d;
        return i + (mx4Var != null ? mx4Var.c : 0);
    }

    public final int hashCode() {
        z0a z0aVar = this.a;
        int iHashCode = (z0aVar == null ? 0 : z0aVar.hashCode()) * 31;
        f1f f1fVar = this.b;
        int iHashCode2 = (iHashCode + (f1fVar == null ? 0 : f1fVar.hashCode())) * 31;
        c0e c0eVar = this.c;
        int iHashCode3 = (iHashCode2 + (c0eVar == null ? 0 : c0eVar.hashCode())) * 31;
        mx4 mx4Var = this.d;
        int iHashCode4 = (iHashCode3 + (mx4Var == null ? 0 : mx4Var.hashCode())) * 31;
        saa saaVar = this.e;
        int iHashCode5 = (iHashCode4 + (saaVar == null ? 0 : saaVar.hashCode())) * 31;
        qxc qxcVar = this.f;
        return iHashCode5 + (qxcVar != null ? qxcVar.hashCode() : 0);
    }

    public final String toString() {
        return "TraktUserStats(movies=" + this.a + ", shows=" + this.b + ", seasons=" + this.c + ", episodes=" + this.d + ", network=" + this.e + ", ratings=" + this.f + ")";
    }
}
