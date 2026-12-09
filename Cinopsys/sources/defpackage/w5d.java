package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class w5d extends ojg implements ut5 {
    public final /* synthetic */ p86 A;
    public final /* synthetic */ w04 B;
    public final /* synthetic */ int C;
    public final /* synthetic */ v5d D;
    public final /* synthetic */ long E;
    public boolean w;
    public final /* synthetic */ y5d x;
    public final /* synthetic */ j56 y;
    public final /* synthetic */ l1d z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5d(y5d y5dVar, j56 j56Var, l1d l1dVar, p86 p86Var, w04 w04Var, int i, v5d v5dVar, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = y5dVar;
        this.y = j56Var;
        this.z = l1dVar;
        this.A = p86Var;
        this.B = w04Var;
        this.C = i;
        this.D = v5dVar;
        this.E = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((w5d) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new w5d(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        w5d w5dVar;
        y5d y5dVar = this.x;
        ok1 ok1Var = y5dVar.m;
        boolean z = this.w;
        p86 p86Var = this.A;
        int i = this.C;
        try {
            if (!z) {
                d26.N(obj);
                j56 j56Var = this.y;
                float f = this.z.q;
                w04 w04Var = this.B;
                int i2 = this.C;
                this.w = true;
                boolean z2 = y5d.t;
                w5dVar = this;
                obj = y5dVar.o(j56Var, f, p86Var, w04Var, i2, w5dVar);
                jc3 jc3Var = jc3.q;
                if (obj == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w5dVar = this;
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (ok1Var.a == i) {
                ok1Var.c = false;
            }
            if (!zBooleanValue) {
                if (y5dVar.j) {
                }
                return woi.a;
            }
            y5dVar.k = w5dVar.D;
            y5dVar.l = new ynd(w5dVar.E);
            p86Var.t.I1();
            return woi.a;
        } catch (Throwable th) {
            if (ok1Var.a != i) {
                throw th;
            }
            ok1Var.c = false;
            throw th;
        }
    }
}
