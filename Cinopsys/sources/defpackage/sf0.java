package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sf0 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ float t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ sf0(ea6 ea6Var, ml7 ml7Var, boolean z, cz2 cz2Var, float f, et5 et5Var, String str, mg0 mg0Var, dw6 dw6Var, e4a e4aVar) {
        this.v = ea6Var;
        this.w = ml7Var;
        this.u = z;
        this.x = cz2Var;
        this.t = f;
        this.y = et5Var;
        this.z = str;
        this.A = mg0Var;
        this.B = dw6Var;
        this.C = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.C;
        Object obj4 = this.B;
        Object obj5 = this.A;
        Object obj6 = this.z;
        Object obj7 = this.y;
        Object obj8 = this.x;
        Object obj9 = this.w;
        Object obj10 = this.v;
        switch (b) {
            case 0:
                ea6 ea6Var = (ea6) obj10;
                ml7 ml7Var = (ml7) obj9;
                cz2 cz2Var = (cz2) obj8;
                et5 et5Var = (et5) obj7;
                String str = (String) obj6;
                mg0 mg0Var = (mg0) obj5;
                dw6 dw6Var = (dw6) obj4;
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    m26.e(ea6Var, ml7Var, ul8.N(-1393681816, new of0(this.u, cz2Var, this.t, et5Var, str, mg0Var, dw6Var, e4aVar), uu5Var), uu5Var, 384);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                uh7.g((n4g) obj10, (sr9) obj9, (fp7) obj8, (s1b) obj7, this.t, (ee0) obj6, (vw3) obj5, this.u, (vu) obj4, (gt5) obj3, (uu5) obj, nal.K(1769521));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ sf0(n4g n4gVar, sr9 sr9Var, fp7 fp7Var, s1b s1bVar, float f, ee0 ee0Var, vw3 vw3Var, boolean z, vu vuVar, gt5 gt5Var, int i) {
        this.v = n4gVar;
        this.w = sr9Var;
        this.x = fp7Var;
        this.y = s1bVar;
        this.t = f;
        this.z = ee0Var;
        this.A = vw3Var;
        this.u = z;
        this.B = vuVar;
        this.C = gt5Var;
    }
}
