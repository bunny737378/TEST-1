package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wd3 extends pzi {
    public final cme b;
    public final hg7 c;
    public final n5g d;
    public final oyc e;
    public final n5g f;
    public p4g g;
    public p4g h;

    public wd3(cme cmeVar, hg7 hg7Var) {
        this.b = cmeVar;
        this.c = hg7Var;
        n5g n5gVarA = o5g.a(new rd3());
        this.d = n5gVarA;
        this.e = rn3.s(n5gVarA);
        n5g n5gVarA2 = o5g.a("");
        this.f = n5gVarA2;
        ja3 ja3Var = null;
        i53.A(e9e.r(this), null, null, new k6((Object) this, ja3Var, (byte) 16), 3);
        ual.Q(new kh5(leg.a0(qt.q(new vd3(n5gVarA2, (byte) 0), new v52((byte) 21))), new p6(this, ja3Var, (byte) 14), (byte) 2), e9e.r(this));
    }

    public final void e() {
        n5g n5gVar;
        Object value;
        p4g p4gVar = this.h;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        do {
            n5gVar = this.d;
            value = n5gVar.getValue();
        } while (!n5gVar.i(value, rd3.a((rd3) value, null, null, null, false, false, null, dvf.t, false, false, 31)));
    }

    public final void f(String str) {
        String str2;
        while (true) {
            n5g n5gVar = this.d;
            Object value = n5gVar.getValue();
            str2 = str;
            if (n5gVar.i(value, rd3.a((rd3) value, str2, null, null, false, false, null, null, false, false, 478))) {
                break;
            } else {
                str = str2;
            }
        }
        p4g p4gVar = this.h;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        n5g n5gVar2 = this.f;
        n5gVar2.getClass();
        n5gVar2.n(null, str2);
    }

    public final void g(j31 j31Var) {
        j31Var.getClass();
        p4g p4gVar = this.h;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        while (true) {
            n5g n5gVar = this.d;
            Object value = n5gVar.getValue();
            j31 j31Var2 = j31Var;
            if (n5gVar.i(value, rd3.a((rd3) value, null, null, null, false, false, j31Var2, dvf.t, true, false, 31))) {
                this.h = i53.A(e9e.r(this), null, null, new n93((byte) 4, ja3Var, this, j31Var2), 3);
                return;
            }
            j31Var = j31Var2;
        }
    }

    public final void h(String str) {
        Object value;
        Object value2;
        p4g p4gVar = this.g;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        int length = str.length();
        n5g n5gVar = this.d;
        if (length < 2) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, rd3.a((rd3) value2, null, null, dvf.t, false, false, null, null, false, false, 483)));
        } else {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, rd3.a((rd3) value, null, null, null, true, false, null, null, false, false, 487)));
            this.g = i53.A(e9e.r(this), null, null, new n93((byte) 5, ja3Var, this, str), 3);
        }
    }
}
