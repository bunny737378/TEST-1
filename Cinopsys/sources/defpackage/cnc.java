package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cnc extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public boolean w;
    public final /* synthetic */ qnc x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cnc(qnc qncVar, String str, int i, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = qncVar;
        this.y = str;
        this.z = i;
        this.A = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((cnc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new cnc(this.x, this.y, this.z, this.A, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        qnc qncVar = this.x;
        try {
            if (!z) {
                d26.N(obj);
                kfa kfaVar = qncVar.m;
                String str = this.y;
                int i = this.z;
                boolean z2 = this.A;
                this.w = true;
                List list = kfa.r;
                Object objK = kfaVar.k(str, i, z2, true, this);
                jc3 jc3Var = jc3.q;
                if (objK == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        } catch (Exception unused) {
            qncVar.A(gni.a);
        }
        return woi.a;
    }
}
