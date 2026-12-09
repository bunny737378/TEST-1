package defpackage;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ntd extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ xtd y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ntd(xtd xtdVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = xtdVar;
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
            case 1:
                break;
            case 2:
                break;
        }
        return ((ntd) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        xtd xtdVar = this.y;
        switch (b) {
            case 0:
                return new ntd(xtdVar, ja3Var, (byte) 0);
            case 1:
                return new ntd(xtdVar, ja3Var, (byte) 1);
            case 2:
                return new ntd(xtdVar, ja3Var, (byte) 2);
            default:
                return new ntd(xtdVar, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objT;
        Object value;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        xtd xtdVar = this.y;
        woi woiVar = woi.a;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    rsd rsdVar = xtdVar.f;
                    this.x = true;
                    if (rsdVar.b(this) == jc3Var) {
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
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    yj yjVar = xtdVar.f.b;
                    otd otdVar = new otd(xtdVar, (byte) 0);
                    this.x = true;
                    if (yjVar.a(otdVar, this) == jc3Var) {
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
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    lei leiVar = xtdVar.j;
                    this.x = true;
                    objT = i53.T(leiVar.c, new d0(leiVar, null), this);
                    if (objT == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objT = obj;
                }
                List list = (List) objT;
                n5g n5gVar = xtdVar.k;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, jtd.a((jtd) value, null, null, null, null, null, false, false, null, null, null, null, ayc.k0(list), null, null, null, false, null, false, null, 522239)));
                return woiVar;
            default:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    wv0 wv0Var = xtdVar.b;
                    otd otdVar2 = new otd(xtdVar, b2);
                    this.x = true;
                    Object objM = new b83((Serializable) new m1d(), (sg5) otdVar2, (byte) 2).m(wv0Var, this);
                    if (objM != jc3Var) {
                        objM = woiVar;
                    }
                    if (objM != jc3Var) {
                        objM = woiVar;
                    }
                    if (objM == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
