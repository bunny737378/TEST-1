package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bnc extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ boolean B;
    public boolean w;
    public final /* synthetic */ qnc x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bnc(qnc qncVar, String str, int i, int i2, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = qncVar;
        this.y = str;
        this.z = i;
        this.A = i2;
        this.B = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((bnc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new bnc(this.x, this.y, this.z, this.A, this.B, ja3Var);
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
                int i2 = this.A;
                boolean z2 = this.B;
                this.w = true;
                List list = kfa.r;
                Object objD = kfaVar.d(str, i, i2, z2, true, this);
                jc3 jc3Var = jc3.q;
                if (objD == jc3Var) {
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
