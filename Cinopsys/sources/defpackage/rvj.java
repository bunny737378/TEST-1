package defpackage;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class rvj extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ wvj y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rvj(wvj wvjVar, long j, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = wvjVar;
        this.z = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((rvj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new rvj(this.y, this.z, ja3Var, (byte) 0);
            default:
                return new rvj(this.y, this.z, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws IOException, svb {
        Object objE;
        Object objE2;
        byte b = this.w;
        long j = this.z;
        jc3 jc3Var = jc3.q;
        wvj wvjVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        objE = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                tzj tzjVar = wvjVar.b;
                this.x = true;
                bm2 bm2Var = tzjVar.a;
                objE = bm2Var.e(qo6.b, tb2.m("users/", j), d60.t, new drj(bm2Var, (byte) 16), this);
                if (objE == jc3Var) {
                    return jc3Var;
                }
                pbd pbdVar = (pbd) objE;
                boolean zA = pbdVar.a();
                int i = pbdVar.a;
                if (zA) {
                    t4k t4kVar = (t4k) pbdVar.d;
                    if (t4kVar == null) {
                        throw new svb();
                    }
                    return t4kVar;
                }
                if (wvj.i.contains(new Integer(i))) {
                    throw new svb();
                }
                w46.k(bjb.C(i, "HTTP "));
                return null;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    tzj tzjVar2 = wvjVar.b;
                    this.x = true;
                    bm2 bm2Var2 = tzjVar2.a;
                    objE2 = bm2Var2.e(qo6.b, bjb.k(j, "users/", "/ratings/counters"), d60.t, new drj(bm2Var2, (byte) 22), this);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objE2 = obj;
                }
                pbd pbdVar2 = (pbd) objE2;
                if (!pbdVar2.a()) {
                    wvj.B(pbdVar2);
                    throw null;
                }
                yxj yxjVar = (yxj) pbdVar2.d;
                Map map = yxjVar != null ? yxjVar.b : null;
                return map == null ? np4.q : map;
        }
    }
}
