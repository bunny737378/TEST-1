package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nbd {
    public bad a;
    public dgc b;
    public String d;
    public i76 e;
    public w1 h;
    public obd i;
    public obd j;
    public obd k;
    public long l;
    public long m;
    public b05 n;
    public int c = -1;
    public sbd g = sbd.q;
    public ssh o = ssh.h;
    public na6 f = new na6();

    public static void b(String str, obd obdVar) {
        if (obdVar != null) {
            if (obdVar.A != null) {
                ds.g(str.concat(".networkResponse != null"));
            } else if (obdVar.B != null) {
                ds.g(str.concat(".cacheResponse != null"));
            } else if (obdVar.C != null) {
                ds.g(str.concat(".priorResponse != null"));
            }
        }
    }

    public final obd a() {
        int i = this.c;
        if (i < 0) {
            w46.f(this.c, "code < 0: ");
            return null;
        }
        bad badVar = this.a;
        if (badVar == null) {
            ds.r("request == null");
            return null;
        }
        dgc dgcVar = this.b;
        if (dgcVar == null) {
            ds.r("protocol == null");
            return null;
        }
        String str = this.d;
        if (str == null) {
            ds.r("message == null");
            return null;
        }
        i76 i76Var = this.e;
        na6 na6Var = this.f;
        na6Var.getClass();
        return new obd(badVar, dgcVar, str, i, i76Var, i53.k(na6Var), this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
    }

    public final void c(String str, String str2) {
        na6 na6Var = this.f;
        na6Var.getClass();
        i53.w(str);
        i53.x(str2, str);
        na6Var.c(str);
        i53.j(na6Var, str, str2);
    }
}
