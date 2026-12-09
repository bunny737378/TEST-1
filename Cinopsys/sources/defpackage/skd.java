package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class skd extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public /* synthetic */ Object y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public skd(p0d p0dVar, rc0 rc0Var, n5g n5gVar, Context context, c5d c5dVar, rbh rbhVar, pbh pbhVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = p0dVar;
        this.A = rc0Var;
        this.B = n5gVar;
        this.C = context;
        this.D = c5dVar;
        this.E = rbhVar;
        this.F = pbhVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((skd) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((skd) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.F;
        Object obj3 = this.E;
        Object obj4 = this.D;
        Object obj5 = this.C;
        Object obj6 = this.B;
        Object obj7 = this.A;
        switch (b) {
            case 0:
                skd skdVar = new skd((String) obj7, (String) obj6, (String) obj5, (String) obj4, (String) obj3, (String) obj2, ja3Var);
                skdVar.y = obj;
                return skdVar;
            default:
                skd skdVar2 = new skd((p0d) this.z, (rc0) obj7, (n5g) obj6, (Context) obj5, (c5d) obj4, (rbh) obj3, (pbh) obj2, ja3Var);
                skdVar2.y = obj;
                return skdVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        jjd jjdVar;
        Object objQ;
        byte b = this.w;
        Object obj2 = this.F;
        Object obj3 = this.E;
        Object obj4 = this.D;
        Object obj5 = this.C;
        Object obj6 = this.B;
        Object obj7 = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    jjd jjdVarF0 = bjdVar.f0("\n        UPDATE saved_filters SET name = ?, section = ?, path = ?,\n        `query` = ?, updated_at = ?\n        WHERE local_id = ?\n        ");
                    try {
                        jjdVarF0.A(1, (String) obj7);
                        jjdVarF0.A(2, (String) obj6);
                        jjdVarF0.A(3, (String) obj5);
                        jjdVarF0.A(4, (String) obj4);
                        jjdVarF0.A(5, (String) obj3);
                        jjdVarF0.A(6, (String) obj2);
                        jjdVarF0.Z();
                        this.y = null;
                        this.z = jjdVarF0;
                        this.x = true;
                        objQ = e9e.q(bjdVar);
                        if (objQ == jc3Var) {
                            return jc3Var;
                        }
                        jjdVar = jjdVarF0;
                    } catch (Throwable th) {
                        th = th;
                        jjdVar = jjdVarF0;
                        jjdVar.close();
                        throw th;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jjdVar = (jjd) this.z;
                    try {
                        d26.N(obj);
                        objQ = obj;
                    } catch (Throwable th2) {
                        th = th2;
                        jjdVar.close();
                        throw th;
                    }
                }
                return lra.l(jjdVar, ((Number) objQ).intValue());
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    hc3 hc3Var = (hc3) this.y;
                    n1d n1dVar = new n1d();
                    p0d p0dVar = (p0d) this.z;
                    n1dVar.q = p0dVar.a;
                    n5g n5gVar = p0dVar.v;
                    w75 w75Var = new w75((rc0) obj7, p0dVar, n1dVar, (n5g) obj6, (Context) obj5, (c5d) obj4, (rbh) obj3, (pbh) obj2, hc3Var, null);
                    this.x = true;
                    if (ual.u(n5gVar, w75Var, this) == jc3Var) {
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
    public skd(String str, String str2, String str3, String str4, String str5, String str6, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = str;
        this.B = str2;
        this.C = str3;
        this.D = str4;
        this.E = str5;
        this.F = str6;
    }
}
