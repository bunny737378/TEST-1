package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nnc extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public /* synthetic */ int y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nnc(qnc qncVar, String str, int i, int i2, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = qncVar;
        this.z = str;
        this.y = i;
        this.A = i2;
        this.C = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((nnc) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((nnc) v((ja3) obj2, Integer.valueOf(((Number) obj).intValue()))).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        switch (b) {
            case 0:
                return new nnc((qnc) obj3, this.z, this.y, this.A, (String) obj2, ja3Var);
            default:
                nnc nncVar = new nnc((f7i) obj3, (de6) obj2, this.z, this.A, ja3Var);
                nncVar.y = ((Number) obj).intValue();
                return nncVar;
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
                qnc qncVar = (qnc) obj3;
                boolean z = this.x;
                try {
                    if (!z) {
                        d26.N(obj);
                        kfa kfaVar = qncVar.m;
                        String str = this.z;
                        this.x = true;
                        List list = kfa.r;
                        if (kfaVar.x(this.y, this.A, this, str, (String) obj2, true) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    break;
                } catch (Exception unused) {
                    qncVar.A(uni.a);
                }
                return woi.a;
            default:
                int i = this.y;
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
                ydi ydiVar = ((f7i) obj3).b;
                String str2 = ((de6) obj2).q;
                this.y = i;
                this.x = true;
                Object objC = ydi.c(ydiVar, str2, this.z, i, this.A, this);
                return objC == jc3Var ? jc3Var : objC;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nnc(f7i f7iVar, de6 de6Var, String str, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = f7iVar;
        this.C = de6Var;
        this.z = str;
        this.A = i;
    }
}
