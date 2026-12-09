package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class enc extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ Integer C;
    public final /* synthetic */ String D;
    public final /* synthetic */ String E;
    public final /* synthetic */ Integer F;
    public boolean w;
    public final /* synthetic */ qnc x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enc(qnc qncVar, String str, int i, String str2, Integer num, Integer num2, String str3, String str4, Integer num3, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = qncVar;
        this.y = str;
        this.z = i;
        this.A = str2;
        this.B = num;
        this.C = num2;
        this.D = str3;
        this.E = str4;
        this.F = num3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((enc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new enc(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        qnc qncVar = this.x;
        try {
            if (!z) {
                d26.N(obj);
                vd6 vd6Var = qncVar.k;
                String str = this.y;
                int i = this.z;
                String str2 = this.A;
                Integer num = this.B;
                Integer num2 = this.C;
                String str3 = this.D;
                String str4 = this.E;
                Integer num3 = this.F;
                this.w = true;
                Object objH = vd6Var.h(str, i, str2, num, num2, str3, str4, num3, this);
                jc3 jc3Var = jc3.q;
                if (objH == jc3Var) {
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
            qncVar.A(ini.a);
        }
        return woi.a;
    }
}
