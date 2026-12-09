package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lb3 extends sz3 implements b8e {
    public agi I;
    public c4h J;
    public eq7 K;
    public boolean L;
    public ana M;
    public z2h N;
    public ww6 O;
    public ck5 P;

    public static void w1(eq7 eq7Var, String str, boolean z) {
        if (z) {
            m4h m4hVar = eq7Var.e;
            ya3 ya3Var = eq7Var.v;
            if (m4hVar == null) {
                int length = str.length();
                ya3Var.j(new c4h(4, ual.c(length, length), str));
            } else {
                c4h c4hVarE0 = eq7Var.d.e0(bn1.O(new i04(), new dv2(str, 1)));
                m4hVar.a(null, c4hVarE0);
                ya3Var.j(c4hVarE0);
            }
        }
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        b40 b40Var = this.J.a;
        hd7[] hd7VarArr = j8e.a;
        k8e k8eVar = i8e.G;
        hd7[] hd7VarArr2 = j8e.a;
        hd7 hd7Var = hd7VarArr2[20];
        k8eVar.getClass();
        l8eVar.b(k8eVar, b40Var);
        b40 b40Var2 = this.I.a;
        k8e k8eVar2 = i8e.H;
        hd7 hd7Var2 = hd7VarArr2[21];
        k8eVar2.getClass();
        l8eVar.b(k8eVar2, b40Var2);
        long j = this.J.b;
        k8e k8eVar3 = i8e.I;
        hd7 hd7Var3 = hd7VarArr2[22];
        h5h h5hVar = new h5h(j);
        k8eVar3.getClass();
        l8eVar.b(k8eVar3, h5hVar);
        j8e.i(l8eVar, pp6.w);
        yu yuVarH = bs.h(this.J.a);
        if (yuVarH != null) {
            j8e.m(l8eVar, yuVarH);
        }
        j8e.f(l8eVar, new kb3(this, (byte) 0));
        int i = this.O.d;
        byte b = 8;
        if (i == 6) {
            p83.a.getClass();
            j8e.k(l8eVar, l83.c);
        } else if (i == 7 || i == 8) {
            p83.a.getClass();
            j8e.k(l8eVar, l83.b);
        } else if (i == 4) {
            p83.a.getClass();
            j8e.k(l8eVar, l83.d);
        }
        if (!this.L) {
            j8e.a(l8eVar);
        }
        boolean z = this.L;
        k8e k8eVar4 = i8e.S;
        hd7 hd7Var4 = hd7VarArr2[30];
        Boolean boolValueOf = Boolean.valueOf(z);
        k8eVar4.getClass();
        l8eVar.b(k8eVar4, boolValueOf);
        j8e.c(l8eVar, new kb3(this, (byte) 1));
        if (z) {
            l8eVar.b(u7e.k, new k4(null, new kb3(this, (byte) 2)));
            l8eVar.b(u7e.o, new k4(null, new kb3(this, l8eVar)));
        }
        l8eVar.b(u7e.j, new k4(null, new t6(this, b)));
        j8e.g(l8eVar, this.O.e, new jb3(this, (byte) 6));
        j8e.e(l8eVar, null, new jb3(this, (byte) 7));
        l8eVar.b(u7e.c, new k4(null, new jb3(this, (byte) 1)));
        if (!h5h.d(this.J.b)) {
            l8eVar.b(u7e.q, new k4(null, new jb3(this, (byte) 2)));
            if (this.L) {
                l8eVar.b(u7e.r, new k4(null, new jb3(this, (byte) 3)));
            }
        }
        if (this.L) {
            l8eVar.b(u7e.s, new k4(null, new jb3(this, (byte) 5)));
        }
    }

    @Override // defpackage.b8e
    public final boolean Z0() {
        return true;
    }
}
