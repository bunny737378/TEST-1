package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ya1 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ float y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya1(float f, nb1 nb1Var, List list, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.y = f;
        this.z = nb1Var;
        this.A = list;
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
        return ((ya1) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                return new ya1(this.y, (nb1) obj3, (List) obj2, ja3Var);
            case 1:
                return new ya1((yz) obj3, this.y, (e4a) obj2, ja3Var, (byte) 1);
            case 2:
                return new ya1((o5e) obj3, this.y, (fsf) obj2, ja3Var, (byte) 2);
            default:
                return new ya1((ex) obj3, this.y, (tji) obj2, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.A;
        float f = this.y;
        Object obj3 = this.z;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ba0 ba0VarW = e77.W(new qa(f, (nb1) obj3, b2));
                xa1 xa1Var = new xa1((List) obj2);
                this.x = true;
                return ba0VarW.a(xa1Var, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    yz yzVar = (yz) obj3;
                    Float f2 = new Float(f);
                    tji tjiVarO0 = ayc.o0(400, 0, nl4.d, 2);
                    this.x = true;
                    if (yz.a(yzVar, f2, tjiVarO0, null, null, this, 12) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((e4a) obj2).setValue(Boolean.TRUE);
                return woiVar;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    return ((o5e) obj3).g0(f, (fsf) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    return yz.a(((ex) obj3).M, new Float(f), (tji) obj2, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ya1(Object obj, float f, Object obj2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.y = f;
        this.A = obj2;
    }
}
