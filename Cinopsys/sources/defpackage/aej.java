package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class aej extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aej(oej oejVar, yth ythVar, String str, boolean z, ja3 ja3Var) {
        super(1, ja3Var);
        this.A = oejVar;
        this.B = ythVar;
        this.z = str;
        this.y = z;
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
        return ((aej) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.B;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                return new aej((oej) obj2, (yth) obj, this.z, this.y, ja3Var);
            default:
                return new aej(this.y, (qyj) obj2, this.z, (ArrayList) obj, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.B;
        Object obj3 = this.A;
        jc3 jc3Var = jc3.q;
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
                pti ptiVarS = ((oej) obj3).v.S();
                long j = ((yth) obj2).a;
                gu3 gu3Var = gu3.a;
                String strB = gu3.B();
                this.x = true;
                Object objM0 = leg.M0(this, new av2(this.z, this.y, strB, j, (ja3) null), ptiVarS.a, false, true);
                if (objM0 != jc3Var) {
                    objM0 = woiVar;
                }
                return objM0 == jc3Var ? jc3Var : woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    String str = this.y ? "movie" : "show";
                    this.x = true;
                    return ((qyj) obj3).a.k(this.z, str, (ArrayList) obj2, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aej(boolean z, qyj qyjVar, String str, ArrayList arrayList, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = z;
        this.A = qyjVar;
        this.z = str;
        this.B = arrayList;
    }
}
