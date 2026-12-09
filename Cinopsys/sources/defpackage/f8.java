package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f8 extends ojg implements gt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w = 0;
    public boolean x;
    public final /* synthetic */ int y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(wt5 wt5Var, int i, String str, String str2, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = wt5Var;
        this.y = i;
        this.A = str;
        this.B = str2;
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
        return ((f8) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        Object obj = this.B;
        Object obj2 = this.A;
        switch (b) {
            case 0:
                return new f8((t8) obj2, (z8) obj, this.y, ja3Var);
            default:
                return new f8((wt5) this.z, this.y, (String) obj2, (String) obj, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        t8 t8Var;
        byte b = this.w;
        Object obj2 = this.B;
        Object obj3 = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    t8 t8Var2 = (t8) obj3;
                    k7 k7Var = t8Var2.e;
                    y8 y8Var = (y8) ((z8) obj2);
                    String str = y8Var.a;
                    boolean z2 = y8Var.b;
                    this.z = t8Var2;
                    this.x = true;
                    Object objM0 = leg.M0(this, new e7((byte) 3, this.y, null, str, z2), k7Var.a, true, false);
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                    obj = objM0;
                    t8Var = t8Var2;
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    t8Var = (t8) this.z;
                    d26.N(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                x7 x7Var = t8.h;
                t8Var.getClass();
                return new Integer(zBooleanValue ? 1 : 0);
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    Object objN = ((wt5) this.z).n(new Integer(this.y), (String) obj3, (String) obj2, this);
                    return objN == jc3Var ? jc3Var : objN;
                }
                if (z3) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(t8 t8Var, z8 z8Var, int i, ja3 ja3Var) {
        super(1, ja3Var);
        this.A = t8Var;
        this.B = z8Var;
        this.y = i;
    }
}
