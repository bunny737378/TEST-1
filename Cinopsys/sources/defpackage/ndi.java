package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class ndi extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ odi y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ndi(odi odiVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = odiVar;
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
        return ((ndi) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        odi odiVar = this.y;
        switch (b) {
            case 0:
                return new ndi(odiVar, ja3Var, (byte) 0);
            default:
                return new ndi(odiVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        String strA;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        odi odiVar = this.y;
        switch (b) {
            case 0:
                ef8 ef8Var = odiVar.i;
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        ydi ydiVar = odiVar.a;
                        this.x = true;
                        bm2 bm2Var = ydiVar.a;
                        byte b2 = 4;
                        obj = bm2Var.e(qo6.b, "sync/last_activities", new n4i(b2), new u9i(bm2Var, b2), this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    pbd pbdVar = (pbd) obj;
                    if (pbdVar.a()) {
                        Object obj2 = pbdVar.d;
                        obj2.getClass();
                        return new m60((ezh) obj2);
                    }
                    v1 v1Var = pbdVar.e;
                    if (v1Var == null || (strA = v1Var.a()) == null) {
                        strA = pbdVar.b;
                    }
                    ef8Var.b("Last activities fetch failed: " + strA);
                    return new l60(strA);
                } catch (Exception e) {
                    leg.g0(ef8Var.a, "Last activities fetch exception", e);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Unknown error";
                    }
                    return new l60(message, e);
                }
            default:
                boolean z2 = this.x;
                try {
                    if (z2) {
                        if (z2) {
                            d26.N(obj);
                        } else {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    d26.N(obj);
                    ydi ydiVar2 = odiVar.a;
                    this.x = true;
                    obj = ydi.i(ydiVar2, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                    pbd pbdVar2 = (pbd) obj;
                    if (pbdVar2.a()) {
                        Integer num = new Integer(ayc.z(pbdVar2).d);
                        if (num.intValue() > 0) {
                            return num;
                        }
                    }
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception e3) {
                    leg.X0(odiVar.i.a, null, bjb.p("Watchlist total unavailable: ", e3.getMessage()), false);
                }
                return null;
        }
    }
}
