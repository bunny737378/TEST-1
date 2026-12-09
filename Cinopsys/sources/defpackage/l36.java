package defpackage;

import com.cinopsys.movieshows.data.worker.SyncWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class l36 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ c46 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l36(c46 c46Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = c46Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((l36) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        c46 c46Var = this.y;
        switch (b) {
            case 0:
                return new l36(c46Var, ja3Var, (byte) 0);
            default:
                return new l36(c46Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        c46 c46Var = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ef8 ef8Var = SyncWorker.i;
                ba0 ba0VarD = uug.d(c46Var.b);
                z61 z61Var = new z61(2, ja3Var, (byte) 5);
                this.x = true;
                Object objW = bf3.w(ba0VarD, z61Var, this);
                return objW == jc3Var ? jc3Var : objW;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    n61 n61Var = c46Var.f;
                    this.x = true;
                    if (n61Var.a(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                c46.n.getClass();
                return woi.a;
        }
    }
}
