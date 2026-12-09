package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class tdk extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ vdk y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tdk(vdk vdkVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = vdkVar;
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
        return ((tdk) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        vdk vdkVar = this.y;
        switch (b) {
            case 0:
                return new tdk(vdkVar, ja3Var, (byte) 0);
            default:
                return new tdk(vdkVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        Object rdkVar;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        vdk vdkVar = this.y;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    Object objE = vdkVar.e(this);
                    return objE == jc3Var ? jc3Var : objE;
                }
                if (z) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z2 = this.x;
                byte b2 = 0;
                try {
                    if (!z2) {
                        d26.N(obj);
                        w97 w97Var = vdkVar.l;
                        tdk tdkVar = new tdk(vdkVar, ja3Var, b2);
                        this.x = true;
                        obj = i53.T(w97Var, tdkVar, this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    rdkVar = (sdk) obj;
                    break;
                } catch (ldk e) {
                    rdkVar = new qdk(e.q);
                } catch (CancellationException e2) {
                    rdkVar = new odk(e2);
                } catch (Throwable th) {
                    df8.e().d(wdk.a, "Unexpected error in WorkerWrapper", th);
                    rdkVar = new rdk(false);
                }
                j1d j1dVar = new j1d();
                vdkVar.g.o(new dy1(rdkVar, j1dVar, vdkVar, (byte) 10));
                return Boolean.valueOf(j1dVar.q);
        }
    }
}
