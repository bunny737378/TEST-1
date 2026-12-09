package defpackage;

import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class uw3 extends ojg implements ut5 {
    public Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ float y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw3(do7 do7Var, float f, List list, e4a e4aVar, e4a e4aVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = do7Var;
        this.y = f;
        this.A = list;
        this.B = e4aVar;
        this.C = e4aVar2;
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
        return ((uw3) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        switch (b) {
            case 0:
                return new uw3(this.y, (vw3) obj3, (hqd) obj2, ja3Var);
            default:
                return new uw3((do7) this.z, this.y, (List) this.A, (e4a) obj3, (e4a) obj2, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        l1d l1dVar;
        c30 c30Var;
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        float f = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    c30Var = (c30) this.A;
                    l1dVar = (l1d) this.z;
                    try {
                        d26.N(obj);
                    } catch (CancellationException unused) {
                        l1dVar.q = ((Number) c30Var.b()).floatValue();
                    }
                    f = l1dVar.q;
                    break;
                } else {
                    d26.N(obj);
                    if (Math.abs(f) > 1.0f) {
                        l1d l1dVar2 = new l1d();
                        l1dVar2.q = f;
                        l1d l1dVar3 = new l1d();
                        c30 c30VarG = leg.G(0.0f, f, 28);
                        try {
                            vw3 vw3Var = (vw3) obj3;
                            ev3 ev3Var = vw3Var.a;
                            f5 f5Var = new f5(l1dVar3, (hqd) obj2, l1dVar2, vw3Var);
                            this.z = l1dVar2;
                            this.A = c30VarG;
                            this.x = true;
                            if (v76.s(c30VarG, ev3Var, false, f5Var, this) == jc3Var) {
                                return jc3Var;
                            }
                            l1dVar = l1dVar2;
                            f = l1dVar.q;
                        } catch (CancellationException unused2) {
                            l1dVar = l1dVar2;
                            c30Var = c30VarG;
                            l1dVar.q = ((Number) c30Var.b()).floatValue();
                        }
                    }
                }
                return new Float(f);
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    rg5 rg5VarA0 = leg.a0(e77.W(new kd9((do7) this.z, f, (byte) 2)));
                    xq xqVar = new xq((List) this.A, (e4a) obj3, (e4a) obj2, (byte) 6);
                    this.x = true;
                    if (rg5VarA0.a(xqVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw3(float f, vw3 vw3Var, hqd hqdVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = f;
        this.B = vw3Var;
        this.C = hqdVar;
    }
}
