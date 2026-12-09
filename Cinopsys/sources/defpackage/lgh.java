package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lgh extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ qgh z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lgh(qgh qghVar, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = qghVar;
        this.A = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        String str = (String) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((lgh) v(ja3Var, str)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                lgh lghVar = new lgh(this.z, this.A, ja3Var, (byte) 0);
                lghVar.y = obj;
                return lghVar;
            default:
                lgh lghVar2 = new lgh(this.z, this.A, ja3Var, (byte) 1);
                lghVar2.y = obj;
                return lghVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                String str = (String) this.y;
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
                String str2 = "movie " + str;
                qgh qghVar = this.z;
                kgh kghVar = new kgh(qghVar, str, this.A, null, (byte) 0);
                this.y = null;
                this.x = true;
                return qghVar.c(str2, kghVar, this) == jc3Var ? jc3Var : woiVar;
            default:
                String str3 = (String) this.y;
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
                String str4 = "show " + str3;
                qgh qghVar2 = this.z;
                kgh kghVar2 = new kgh(qghVar2, str3, this.A, null, (byte) 1);
                this.y = null;
                this.x = true;
                return qghVar2.c(str4, kghVar2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
