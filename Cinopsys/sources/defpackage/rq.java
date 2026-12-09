package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class rq extends ojg implements wt5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rq(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(4, ja3Var);
        this.w = b;
        this.B = obj;
        this.C = obj2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj5 = this.C;
        Object obj6 = this.B;
        switch (b) {
            case 0:
                rq rqVar = new rq((byte) 0, (ja3) obj4, (jr) obj6, (id5) obj5);
                rqVar.y = (ir) obj;
                rqVar.z = (qw3) obj2;
                rqVar.A = obj3;
                return rqVar.x(woiVar);
            case 1:
                rq rqVar2 = new rq((byte) 1, (ja3) obj4, (rhj) obj6, (Map) obj5);
                rqVar2.y = (String) obj;
                rqVar2.z = (String) obj2;
                rqVar2.A = (String) obj3;
                return rqVar2.x(woiVar);
            default:
                rq rqVar3 = new rq((byte) 2, (ja3) obj4, (rhj) obj6, (zi8) obj5);
                rqVar3.y = (String) obj;
                rqVar3.z = (String) obj2;
                rqVar3.A = (String) obj3;
                return rqVar3.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                ir irVar = (ir) this.y;
                qw3 qw3Var = (qw3) this.z;
                Object obj4 = this.A;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    jr jrVar = (jr) obj3;
                    this.y = null;
                    this.z = null;
                    this.A = null;
                    this.x = true;
                    if (bn1.d(jrVar, jrVar.k.h(), irVar, qw3Var, obj4, (id5) obj2, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            case 1:
                String str = (String) this.y;
                String str2 = (String) this.z;
                String str3 = (String) this.A;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rcj rcjVar = ((rhj) obj3).a;
                this.y = null;
                this.z = null;
                this.A = null;
                this.x = true;
                bm2 bm2Var = rcjVar.a;
                Object objE = bm2Var.e(qo6.b, "calendar/shows", new gyb((Object) str, (Object) str2, (Object) str3, obj2, (byte) 20), new xdi(bm2Var, (byte) 16), this);
                return objE == jc3Var ? jc3Var : objE;
            default:
                String str4 = (String) this.y;
                String str5 = (String) this.z;
                String str6 = (String) this.A;
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rcj rcjVar2 = ((rhj) obj3).a;
                this.y = null;
                this.z = null;
                this.A = null;
                this.x = true;
                bm2 bm2Var2 = rcjVar2.a;
                Object objE2 = bm2Var2.e(qo6.b, "calendar/movies", new gyb((Object) str4, (Object) str5, (Object) str6, obj2, (byte) 19), new xdi(bm2Var2, (byte) 15), this);
                return objE2 == jc3Var ? jc3Var : objE2;
        }
    }
}
