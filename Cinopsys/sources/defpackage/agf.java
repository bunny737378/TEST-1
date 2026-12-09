package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class agf extends ojg implements ut5 {
    public final /* synthetic */ lff A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ kgf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ agf(kgf kgfVar, lff lffVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = kgfVar;
        this.A = lffVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((agf) v((ja3) obj2, (n0a) obj)).x(woiVar);
            default:
                return ((agf) v((ja3) obj2, (cze) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                agf agfVar = new agf(this.z, this.A, ja3Var, (byte) 0);
                agfVar.y = obj;
                return agfVar;
            default:
                agf agfVar2 = new agf(this.z, this.A, ja3Var, (byte) 1);
                agfVar2.y = obj;
                return agfVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        lff lffVar = this.A;
        kgf kgfVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                n0a n0aVar = (n0a) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                this.y = null;
                this.x = true;
                Set set = kgf.s;
                Object objK = kgfVar.k(n0aVar, lffVar, this);
                return objK == jc3Var ? jc3Var : objK;
            default:
                cze czeVar = (cze) this.y;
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
                this.y = null;
                this.x = true;
                Set set2 = kgf.s;
                Object objL = kgfVar.l(czeVar, lffVar, this);
                return objL == jc3Var ? jc3Var : objL;
        }
    }
}
