package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bp7 implements bn7 {
    public final /* synthetic */ fp7 a;

    public bp7(fp7 fp7Var) {
        this.a = fp7Var;
    }

    @Override // defpackage.bn7
    public final int a() {
        fp7 fp7Var = this.a;
        return (int) (fp7Var.h().v == dsa.q ? fp7Var.h().o & 4294967295L : fp7Var.h().o >> 32);
    }

    @Override // defpackage.bn7
    public final Object b(int i, fl0 fl0Var) {
        pq6 pq6Var = fp7.w;
        fp7 fp7Var = this.a;
        fp7Var.getClass();
        Object objB = fp7Var.b(k4a.q, new cl(fp7Var, i, null, (byte) 2), fl0Var);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objB != jc3Var) {
            objB = woiVar;
        }
        return objB == jc3Var ? objB : woiVar;
    }

    @Override // defpackage.bn7
    public final float c() {
        fp7 fp7Var = this.a;
        return (((c4b) fp7Var.c.d).h() * 500) + ((c4b) fp7Var.c.f).h();
    }

    @Override // defpackage.bn7
    public final int d() {
        fp7 fp7Var = this.a;
        return fp7Var.h().r + fp7Var.h().s;
    }

    @Override // defpackage.bn7
    public final float e() {
        fp7 fp7Var = this.a;
        int iH = (((c4b) fp7Var.c.d).h() * 500) + ((c4b) fp7Var.c.f).h();
        return fp7Var.d() ? iH + 100.0f : iH;
    }

    @Override // defpackage.bn7
    public final zk2 f() {
        return new zk2(-1, -1);
    }
}
