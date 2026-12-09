package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hn7 extends rr9 implements b8e {
    public fd7 G;
    public bn7 H;
    public dsa I;
    public boolean J;
    public spd K;
    public final fn7 L = new fn7(this, 0);
    public fn7 M;

    public hn7(fd7 fd7Var, bn7 bn7Var, dsa dsaVar, boolean z) {
        this.G = fd7Var;
        this.H = bn7Var;
        this.I = dsaVar;
        this.J = z;
        t1();
    }

    @Override // defpackage.b8e
    public final void Y0(l8e l8eVar) {
        j8e.x(l8eVar);
        l8eVar.b(i8e.R, this.L);
        dsa dsaVar = this.I;
        spd spdVar = this.K;
        if (dsaVar == dsa.q) {
            if (spdVar == null) {
                e77.X("scrollAxisRange");
                throw null;
            }
            k8e k8eVar = i8e.x;
            hd7 hd7Var = j8e.a[15];
            k8eVar.getClass();
            l8eVar.b(k8eVar, spdVar);
        } else {
            if (spdVar == null) {
                e77.X("scrollAxisRange");
                throw null;
            }
            j8e.n(l8eVar, spdVar);
        }
        fn7 fn7Var = this.M;
        if (fn7Var != null) {
            l8eVar.b(u7e.f, new k4(null, fn7Var));
        }
        l8eVar.b(u7e.C, new k4(null, new iqd((Object) new gn7(this, (byte) 2), (byte) 3)));
        Object objF = this.H.f();
        k8e k8eVar2 = i8e.f;
        hd7 hd7Var2 = j8e.a[26];
        k8eVar2.getClass();
        l8eVar.b(k8eVar2, objF);
    }

    @Override // defpackage.rr9
    public final boolean i1() {
        return false;
    }

    public final void t1() {
        this.K = new spd(new gn7(this, (byte) 0), new gn7(this, (byte) 1));
        this.M = this.J ? new fn7(this, (byte) 1) : null;
    }
}
