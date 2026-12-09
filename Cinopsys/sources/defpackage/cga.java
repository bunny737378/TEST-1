package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cga extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ega y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cga(ega egaVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = egaVar;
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
        return ((cga) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ega egaVar = this.y;
        switch (b) {
            case 0:
                return new cga(egaVar, ja3Var, (byte) 0);
            default:
                return new cga(egaVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        ega egaVar = this.y;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    wv0 wv0Var = egaVar.b;
                    this.x = true;
                    n5g n5gVar = egaVar.g;
                    do {
                        value = n5gVar.getValue();
                        List list = kfa.r;
                    } while (!n5gVar.i(value, zfa.a((zfa) value, null, null, null, false, null, null, v7h.g0(wv0Var), null, false, 895)));
                    if (woiVar == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    c83 c83VarT = egaVar.c.t();
                    oyc oycVar = egaVar.e.j;
                    dga dgaVar = new dga(3, ja3Var, (byte) 0);
                    m7 m7Var = new m7(egaVar, (byte) 11);
                    this.x = true;
                    Object objM = d26.m(this, m7Var, z63.u, new ci5(dgaVar, (ja3) null, (byte) 4), new rg5[]{c83VarT, oycVar});
                    if (objM != jc3Var) {
                        objM = woiVar;
                    }
                    if (objM == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
