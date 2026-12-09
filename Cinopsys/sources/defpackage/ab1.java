package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class ab1 extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ nb1 B;
    public final /* synthetic */ jb1 C;
    public final /* synthetic */ ck5 D;
    public final /* synthetic */ ck5 E;
    public boolean w;
    public final /* synthetic */ qb1 x;
    public final /* synthetic */ float y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab1(qb1 qb1Var, float f, float f2, boolean z, nb1 nb1Var, jb1 jb1Var, ck5 ck5Var, ck5 ck5Var2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = qb1Var;
        this.y = f;
        this.z = f2;
        this.A = z;
        this.B = nb1Var;
        this.C = jb1Var;
        this.D = ck5Var;
        this.E = ck5Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ab1) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new ab1(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        da1 da1Var = da1.t;
        jc3 jc3Var = jc3.q;
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            if (((Build.VERSION.SDK_INT < 33 || !k2g.h) ? da1Var : da1.q) == da1Var) {
                s81 s81Var = t81.a;
                w81 w81VarB = x71.b(w81.q, this.x);
                int iF = z6.f(this.y, this.z);
                boolean z2 = this.A;
                float f = this.z;
                this.w = true;
                if (t81.b(w81VarB, iF, z2, f, this) == jc3Var) {
                    return jc3Var;
                }
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        this.B.j.setValue(Boolean.TRUE);
        jb1 jb1Var = this.C;
        ck5.b((jb1Var.j && jb1Var.i == 0.0f) ? this.D : this.E);
        return woi.a;
    }
}
