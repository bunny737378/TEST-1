package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cp3 extends ojg implements ut5 {
    public final /* synthetic */ mp3 A;
    public final /* synthetic */ ut5 B;
    public Object w;
    public int x;
    public byte y;
    public /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp3(mp3 mp3Var, ut5 ut5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = mp3Var;
        this.B = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((cp3) v((ja3) obj2, bool)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        cp3 cp3Var = new cp3(this.A, this.B, ja3Var);
        cp3Var.z = ((Boolean) obj).booleanValue();
        return cp3Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object obj2;
        int i;
        boolean z = this.z;
        byte b = this.y;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            this.z = z;
            this.y = (byte) 1;
            obj = dtk.H(this, new wo3(this.A, null, (byte) 1));
            if (obj != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.x;
            obj2 = this.w;
            d26.N(obj);
        }
        return new nn3(i, ((Number) obj).intValue(), obj2);
        int iHashCode = obj != null ? obj.hashCode() : 0;
        Boolean boolValueOf = Boolean.valueOf(z);
        this.w = obj;
        this.z = z;
        this.x = iHashCode;
        this.y = (byte) 2;
        Object objP = this.B.p(boolValueOf, this);
        if (objP != jc3Var) {
            Object obj3 = obj;
            obj = objP;
            obj2 = obj3;
            i = iHashCode;
            return new nn3(i, ((Number) obj).intValue(), obj2);
        }
        return jc3Var;
    }
}
