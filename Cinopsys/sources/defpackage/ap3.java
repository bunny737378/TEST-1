package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ap3 extends ojg implements ut5 {
    public boolean w;
    public /* synthetic */ boolean x;
    public final /* synthetic */ mp3 y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap3(mp3 mp3Var, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = mp3Var;
        this.z = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((ap3) v((ja3) obj2, bool)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        ap3 ap3Var = new ap3(this.y, this.z, ja3Var);
        ap3Var.x = ((Boolean) obj).booleanValue();
        return ap3Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        int iIntValue;
        boolean z = this.x;
        boolean z2 = this.w;
        if (!z2) {
            d26.N(obj);
            if (z) {
                r57 r57VarD = this.y.d();
                this.x = z;
                this.w = true;
                obj = r57VarD.b(this);
                jc3 jc3Var = jc3.q;
                if (obj == jc3Var) {
                    return jc3Var;
                }
            } else {
                iIntValue = this.z;
            }
            return new Integer(iIntValue);
        }
        if (!z2) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        iIntValue = ((Number) obj).intValue();
        return new Integer(iIntValue);
    }
}
