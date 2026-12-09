package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yua implements x0h {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ u57 B;
    public final /* synthetic */ s1b C;
    public final /* synthetic */ s0h D;
    public final /* synthetic */ cz2 E;
    public final /* synthetic */ xq3 q;
    public final /* synthetic */ y3h t;
    public final /* synthetic */ z1h u;
    public final /* synthetic */ f2h v;
    public final /* synthetic */ cz2 w;
    public final /* synthetic */ cz2 x;
    public final /* synthetic */ cz2 y;
    public final /* synthetic */ boolean z;

    public yua(xq3 xq3Var, y3h y3hVar, z1h z1hVar, f2h f2hVar, cz2 cz2Var, cz2 cz2Var2, cz2 cz2Var3, boolean z, boolean z2, u57 u57Var, s1b s1bVar, s0h s0hVar, cz2 cz2Var4) {
        this.q = xq3Var;
        this.t = y3hVar;
        this.u = z1hVar;
        this.v = f2hVar;
        this.w = cz2Var;
        this.x = cz2Var2;
        this.y = cz2Var3;
        this.z = z;
        this.A = z2;
        this.B = u57Var;
        this.C = s1bVar;
        this.D = s0hVar;
        this.E = cz2Var4;
    }

    @Override // defpackage.x0h
    public final void b(cz2 cz2Var, uu5 uu5Var, int i) {
        CharSequence charSequence;
        uu5Var.k0(794272399);
        int i2 = i | (uu5Var.g(this) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            xq3 xq3Var = this.q;
            y3h y3hVar = this.t;
            if (xq3Var == null) {
                charSequence = y3hVar.c().u;
            } else {
                q0h q0hVar = new q0h(y3hVar.c(), null, null, null, 14);
                xq3Var.a(q0hVar);
                charSequence = q0hVar.u;
            }
            h7e.a(charSequence, cz2Var, this.u, this.w, this.x, null, null, this.y, e77.i(this.v, bgd.H), this.z, this.A, this.B, this.C, this.D, this.E, uu5Var, 48, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(this, cz2Var, i, (byte) 1);
        }
    }
}
