package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class u6d extends pzi {
    public final s24 b;
    public final n5g c;
    public final oyc d;

    public u6d(s24 s24Var) {
        this.b = s24Var;
        n5g n5gVarA = o5g.a(new s6d());
        this.c = n5gVarA;
        this.d = rn3.s(n5gVarA);
        ual.Q(new kh5(bv3.o(s24Var.c(), s24Var.e(), s24Var.b(), s24Var.d(), new bxc()), new t6a(this, null, (byte) 11), (byte) 2), e9e.r(this));
    }

    public final void e(boolean z, deb debVar) {
        deb debVar2;
        s6d s6dVarA;
        while (true) {
            n5g n5gVar = this.c;
            Object value = n5gVar.getValue();
            s6d s6dVar = (s6d) value;
            if (z) {
                deb debVar3 = debVar;
                s6dVarA = s6d.a(s6dVar, false, null, null, null, debVar3, 15);
                debVar2 = debVar3;
            } else {
                debVar2 = debVar;
                s6dVarA = s6d.a(s6dVar, false, null, null, debVar2, null, 23);
            }
            if (n5gVar.i(value, s6dVarA)) {
                return;
            } else {
                debVar = debVar2;
            }
        }
    }

    public final void f(mx6 mx6Var, boolean z) {
        mx6 mx6Var2;
        s6d s6dVarA;
        while (true) {
            n5g n5gVar = this.c;
            Object value = n5gVar.getValue();
            s6d s6dVar = (s6d) value;
            if (z) {
                mx6 mx6Var3 = mx6Var;
                s6dVarA = s6d.a(s6dVar, false, null, mx6Var3, null, null, 27);
                mx6Var2 = mx6Var3;
            } else {
                mx6Var2 = mx6Var;
                s6dVarA = s6d.a(s6dVar, false, mx6Var2, null, null, null, 29);
            }
            if (n5gVar.i(value, s6dVarA)) {
                return;
            } else {
                mx6Var = mx6Var2;
            }
        }
    }
}
