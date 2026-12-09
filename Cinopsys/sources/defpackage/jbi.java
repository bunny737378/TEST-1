package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class jbi extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ obi y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jbi(obi obiVar, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obiVar;
        this.z = i;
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
        }
        return ((jbi) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        int i = this.z;
        obi obiVar = this.y;
        switch (b) {
            case 0:
                return new jbi(obiVar, i, ja3Var, (byte) 0);
            case 1:
                return new jbi(obiVar, i, ja3Var, (byte) 1);
            default:
                return new jbi(obiVar, i, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        int i = this.z;
        obi obiVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                try {
                    if (z) {
                        if (z) {
                            d26.N(obj);
                        } else {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                        }
                        return null;
                    }
                    d26.N(obj);
                    zmh zmhVar = obiVar.b;
                    this.x = true;
                    obj = zmhVar.k(i, this, null);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                    pbd pbdVar = (pbd) obj;
                    if (pbdVar.a()) {
                        return (ijh) pbdVar.d;
                    }
                } catch (Exception unused) {
                }
                return null;
            case 1:
                int i2 = this.z;
                obi obiVar2 = this.y;
                boolean z2 = this.x;
                ja3 ja3Var = null;
                try {
                    if (!z2) {
                        d26.N(obj);
                        String strK = obiVar2.c.k();
                        rji rjiVar = obi.i;
                        k3b k3bVar = new k3b(new Integer(i2), strK);
                        h54 h54Var = new h54(obiVar2, i2, strK, ja3Var, (byte) 3);
                        this.x = true;
                        obj = rjiVar.b(k3bVar, false, h54Var, this);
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
                    return (cnh) obj;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused2) {
                    return null;
                }
            default:
                boolean z3 = this.x;
                try {
                    if (!z3) {
                        d26.N(obj);
                        zmh zmhVar2 = obiVar.b;
                        String strL = obiVar.c.l();
                        this.x = true;
                        obj = zmhVar2.l(i, this, strL);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    pbd pbdVar2 = (pbd) obj;
                    if (pbdVar2.a()) {
                        vnh vnhVar = (vnh) pbdVar2.d;
                        List list = vnhVar != null ? vnhVar.b : null;
                        if (list != null) {
                            return list;
                        }
                    }
                } catch (CancellationException e2) {
                    throw e2;
                } catch (Exception unused3) {
                }
                return mp4.q;
        }
    }
}
