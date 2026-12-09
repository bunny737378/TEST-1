package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cx5 extends pzi {
    public final gx5 b;
    public final n5g c;
    public final oyc d;
    public final n5g e;
    public p4g f;
    public String g;
    public int h;

    public cx5(gx5 gx5Var) {
        this.b = gx5Var;
        n5g n5gVarA = o5g.a(new zw5());
        this.c = n5gVarA;
        this.d = rn3.s(n5gVarA);
        n5g n5gVarA2 = o5g.a("");
        this.e = n5gVarA2;
        this.g = "";
        ual.Q(new kh5(leg.a0(qt.q(new vd3(n5gVarA2, (byte) 1), new sp5((byte) 7))), new p6(this, null, (byte) 22), (byte) 2), e9e.r(this));
        i53.A(e9e.r(this), null, null, new k6((Object) this, (ja3) null, (byte) 28), 3);
    }

    public final void e(String str) {
        n5g n5gVar;
        Object value;
        p4g p4gVar = this.f;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.g = str;
        do {
            n5gVar = this.c;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, zw5.a((zw5) value, null, dvf.t, true, false, false, false, null, 65)));
        this.f = i53.A(e9e.r(this), null, null, new n93((byte) 20, ja3Var, this, str), 3);
    }

    public final void f() {
        Object value;
        n5g n5gVar = this.c;
        zw5 zw5Var = (zw5) n5gVar.getValue();
        if (!zw5Var.b() || zw5Var.d()) {
            return;
        }
        p4g p4gVar = this.f;
        if (p4gVar == null || !p4gVar.c()) {
            String str = this.g;
            int i = 1 + this.h;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, zw5.a((zw5) value, null, null, false, true, false, false, null, 119)));
            this.f = i53.A(e9e.r(this), null, null, new p12((Object) this, (Object) str, i, (ja3) null, (byte) 5), 3);
        }
    }

    public final void g(String str) {
        str.getClass();
        while (true) {
            n5g n5gVar = this.c;
            Object value = n5gVar.getValue();
            String str2 = str;
            if (n5gVar.i(value, zw5.a((zw5) value, str2, null, false, false, false, false, null, 126))) {
                n5g n5gVar2 = this.e;
                n5gVar2.getClass();
                n5gVar2.n(null, str2);
                return;
            }
            str = str2;
        }
    }

    public final void h() {
        Object value;
        n5g n5gVar = this.c;
        if (((zw5) n5gVar.getValue()).c().isEmpty()) {
            e(this.g);
            return;
        }
        do {
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, zw5.a((zw5) value, null, null, false, false, false, false, null, 95)));
        f();
    }
}
