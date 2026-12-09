package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class tz extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ w20 B;
    public final /* synthetic */ long C;
    public final /* synthetic */ gt5 D;
    public c30 w;
    public j1d x;
    public boolean y;
    public final /* synthetic */ yz z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz(yz yzVar, Object obj, w20 w20Var, long j, gt5 gt5Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = yzVar;
        this.A = obj;
        this.B = w20Var;
        this.C = j;
        this.D = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((tz) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new tz(this.z, this.A, this.B, this.C, this.D, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        yz yzVar;
        c30 c30Var;
        j1d j1dVar;
        CancellationException cancellationException;
        w20 w20Var = this.B;
        yz yzVar2 = this.z;
        c30 c30Var2 = yzVar2.d;
        boolean z = this.y;
        if (!z) {
            d26.N(obj);
            try {
                c30Var2.u = (j30) yzVar2.a.a.j(this.A);
                yzVar2.f.setValue(w20Var.h());
                yzVar2.e.setValue(Boolean.TRUE);
                c30 c30VarY = leg.Y(c30Var2, null, 23);
                j1d j1dVar2 = new j1d();
                long j = this.C;
                sz szVar = new sz((Object) yzVar2, (Object) c30VarY, (Object) this.D, (Object) j1dVar2, (byte) 0);
                yzVar = yzVar2;
                try {
                    this.w = c30VarY;
                    this.x = j1dVar2;
                    this.y = true;
                    Object objQ = v76.q(c30VarY, w20Var, j, szVar, this);
                    jc3 jc3Var = jc3.q;
                    if (objQ == jc3Var) {
                        return jc3Var;
                    }
                    c30Var = c30VarY;
                    j1dVar = j1dVar2;
                } catch (CancellationException e) {
                    e = e;
                    cancellationException = e;
                    yzVar.c();
                    throw cancellationException;
                }
            } catch (CancellationException e2) {
                e = e2;
                yzVar = yzVar2;
                cancellationException = e;
                yzVar.c();
                throw cancellationException;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j1dVar = this.x;
            c30Var = this.w;
            try {
                d26.N(obj);
                yzVar = yzVar2;
            } catch (CancellationException e3) {
                cancellationException = e3;
                yzVar = yzVar2;
                yzVar.c();
                throw cancellationException;
            }
        }
        x20 x20Var = j1dVar.q ? x20.q : x20.t;
        yzVar.c();
        return new z20(c30Var, x20Var);
    }
}
