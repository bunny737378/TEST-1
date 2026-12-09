package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dn7 implements bn7 {
    public final m14 a;
    public final /* synthetic */ do7 b;
    public final /* synthetic */ boolean c;

    public dn7(do7 do7Var, boolean z) {
        this.b = do7Var;
        this.c = z;
        this.a = gzf.a(new i52(do7Var, (byte) 5));
    }

    @Override // defpackage.bn7
    public final int a() {
        do7 do7Var = this.b;
        return (int) (do7Var.h().r == dsa.q ? do7Var.h().i() & 4294967295L : do7Var.h().i() >> 32);
    }

    @Override // defpackage.bn7
    public final Object b(int i, fl0 fl0Var) {
        Object objK = do7.k(this.b, i, fl0Var);
        return objK == jc3.q ? objK : woi.a;
    }

    @Override // defpackage.bn7
    public final float c() {
        do7 do7Var = this.b;
        return (((c4b) do7Var.d.b).h() * 500) + ((c4b) do7Var.d.c).h();
    }

    @Override // defpackage.bn7
    public final int d() {
        do7 do7Var = this.b;
        return (-do7Var.h().o) + do7Var.h().s;
    }

    @Override // defpackage.bn7
    public final float e() {
        do7 do7Var = this.b;
        int iH = (((c4b) do7Var.d.b).h() * 500) + ((c4b) do7Var.d.c).h();
        return do7Var.d() ? iH + 100.0f : iH;
    }

    @Override // defpackage.bn7
    public final zk2 f() {
        boolean z = this.c;
        m14 m14Var = this.a;
        return z ? new zk2(((Number) m14Var.getValue()).intValue(), 1) : new zk2(1, ((Number) m14Var.getValue()).intValue());
    }
}
