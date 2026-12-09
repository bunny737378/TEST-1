package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class h8i extends ojg implements ut5 {
    public final /* synthetic */ itd A;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ j8i y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8i(j8i j8iVar, itd itdVar, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = j8iVar;
        this.A = itdVar;
        this.z = str;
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
        return ((h8i) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        itd itdVar = this.A;
        String str = this.z;
        j8i j8iVar = this.y;
        switch (b) {
            case 0:
                return new h8i(j8iVar, itdVar, str, ja3Var);
            default:
                return new h8i(j8iVar, str, itdVar, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        itd itdVar = this.A;
        String str = this.z;
        j8i j8iVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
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
                x9i x9iVar = j8iVar.a;
                String str2 = itdVar.q;
                this.x = true;
                Object objH = x9i.H(1, this, x9iVar, str2, str);
                return objH == jc3Var ? jc3Var : objH;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    Serializable serializableC = j8iVar.c(str, itdVar, this);
                    return serializableC == jc3Var ? jc3Var : serializableC;
                }
                if (z2) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h8i(j8i j8iVar, String str, itd itdVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = j8iVar;
        this.z = str;
        this.A = itdVar;
    }
}
