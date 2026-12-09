package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nsj extends ojg implements gt5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ Double B;
    public final /* synthetic */ long C;
    public boolean w;
    public final /* synthetic */ etj x;
    public final /* synthetic */ n0a y;
    public final /* synthetic */ vjh z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nsj(etj etjVar, n0a n0aVar, vjh vjhVar, Integer num, Double d, long j, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = etjVar;
        this.y = n0aVar;
        this.z = vjhVar;
        this.A = num;
        this.B = d;
        this.C = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((nsj) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new nsj(this.x, this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002d  */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Integer num;
        String str;
        String str2;
        String str3;
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            String str4 = this.y.b;
            vjh vjhVar = this.z;
            if (vjhVar != null) {
                Integer num2 = new Integer(vjhVar.a);
                if (num2.intValue() > 0) {
                    num = num2;
                } else {
                    num = null;
                }
            } else {
                num = null;
            }
            String str5 = (vjhVar == null || (str3 = vjhVar.b) == null || xcg.X0(str3)) ? null : str3;
            String str6 = (vjhVar == null || (str2 = vjhVar.g) == null || xcg.X0(str2)) ? null : str2;
            String str7 = (vjhVar == null || (str = vjhVar.c) == null || xcg.X0(str)) ? null : str;
            this.w = true;
            Object objU = this.x.u(str4, num, str5, this.A, this.B, str6, str7, this.C, this);
            jc3 jc3Var = jc3.q;
            if (objU == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return Boolean.TRUE;
    }
}
