package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a9c extends ojg implements ut5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ List y;
    public final /* synthetic */ qx3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a9c(List list, qx3 qx3Var, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = list;
        this.z = qx3Var;
        this.A = e4aVar;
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
        return ((a9c) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new a9c(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new a9c(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        e4a e4aVar = this.A;
        List list = this.y;
        jc3 jc3Var = jc3.q;
        qx3 qx3Var = this.z;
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
                float f = h9c.a;
                int iIndexOf = list.indexOf(((lcc) e4aVar.getValue()).b0);
                if (iIndexOf < 0 || iIndexOf == ((c4b) qx3Var.e.u).h()) {
                    return woiVar;
                }
                this.x = true;
                return u2b.u(qx3Var, iIndexOf, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                int iIndexOf2 = list.indexOf(((jtd) e4aVar.getValue()).j);
                if (iIndexOf2 < 0 || ((c4b) qx3Var.e.u).h() == iIndexOf2) {
                    return woiVar;
                }
                this.x = true;
                return qx3Var.f(iIndexOf2, ayc.e0(0.0f, 0.0f, null, 7), this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
