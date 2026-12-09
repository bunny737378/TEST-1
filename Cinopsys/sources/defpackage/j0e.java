package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j0e extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ q0e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0e(q0e q0eVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = q0eVar;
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
        return ((j0e) v(ja3Var, str)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        q0e q0eVar = this.z;
        switch (b) {
            case 0:
                j0e j0eVar = new j0e(q0eVar, ja3Var, (byte) 0);
                j0eVar.y = obj;
                return j0eVar;
            default:
                j0e j0eVar2 = new j0e(q0eVar, ja3Var, (byte) 1);
                j0eVar2.y = obj;
                return j0eVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0054  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objA;
        byte b = this.w;
        q0e q0eVar = this.z;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                String str = (String) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    w59 w59Var = (w59) q0eVar.h.getValue();
                    this.y = null;
                    this.x = true;
                    if (w59Var.g(str, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                String str2 = (String) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    h1k h1kVar = (h1k) q0eVar.i.getValue();
                    this.y = null;
                    this.x = true;
                    Long l = (Long) h1kVar.h.c(str2);
                    if (l != null) {
                        gu3 gu3Var = gu3.a;
                        if (gu3.A() - l.longValue() >= 300000) {
                            objA = h1kVar.a(str2, this);
                            if (objA != jc3Var) {
                                objA = woiVar;
                            }
                        } else {
                            objA = woiVar;
                        }
                    } else {
                        objA = h1kVar.a(str2, this);
                        if (objA != jc3Var) {
                            objA = woiVar;
                        }
                    }
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
