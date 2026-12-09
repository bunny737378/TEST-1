package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iye extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ cte B;
    public boolean w;
    public final /* synthetic */ bze x;
    public final /* synthetic */ int y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iye(bze bzeVar, int i, String str, boolean z, cte cteVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = bzeVar;
        this.y = i;
        this.z = str;
        this.A = z;
        this.B = cteVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((iye) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new iye(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object objN;
        Object value2;
        Object value3;
        bze bzeVar = this.x;
        n5g n5gVar = bzeVar.W;
        boolean z = this.w;
        try {
            if (!z) {
                d26.N(obj);
                w6j w6jVar = bzeVar.l;
                String str = bzeVar.F;
                int i = this.y;
                String str2 = this.z;
                boolean z2 = this.A;
                cte cteVar = this.B;
                String strX0 = cteVar != null ? bzeVar.x0(cteVar) : null;
                Integer num = cteVar != null ? cteVar.c : null;
                Integer numW = cteVar != null ? h7e.W(cteVar) : null;
                String strP = cteVar != null ? h7e.P(cteVar) : null;
                Integer numX = cteVar != null ? h7e.X(cteVar) : null;
                Double d = cteVar != null ? cteVar.h : null;
                Boolean boolValueOf = bzeVar.G;
                if (boolValueOf == null) {
                    boolValueOf = cteVar != null ? Boolean.valueOf(cteVar.q) : null;
                }
                this.w = true;
                String str3 = strX0;
                objN = w6j.n(w6jVar, str, i, str2, z2, str3, num, numW, strP, numX, d, boolValueOf, this, 8);
                jc3 jc3Var = jc3.q;
                if (objN == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                objN = obj;
            }
            wk8 wk8Var = (wk8) objN;
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, nxe.a((nxe) value2, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -131073, 67108863)));
            if (wk8Var instanceof uk8) {
                do {
                    value3 = n5gVar.getValue();
                } while (!n5gVar.i(value3, nxe.a((nxe) value3, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, ((uk8) wk8Var).a, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -524289, 67108863)));
            } else {
                bzeVar.D.d(g85.u);
                bzeVar.p(this.y);
            }
        } catch (Exception e) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, false, false, null, false, false, false, false, null, null, false, e.getMessage(), false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -655361, 67108863)));
        }
        return woi.a;
    }
}
