package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r1h implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ qt5 C;
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Object z;

    public /* synthetic */ r1h(ngi ngiVar, s0h s0hVar, boolean z, boolean z2, boolean z3, boolean z4, rgi rgiVar, t5h t5hVar, t5h t5hVar2, cz2 cz2Var) {
        this.q = (byte) 1;
        this.t = ngiVar;
        this.u = s0hVar;
        this.v = z;
        this.w = z2;
        this.x = z3;
        this.y = z4;
        this.z = rgiVar;
        this.A = t5hVar;
        this.B = t5hVar2;
        this.C = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        qt5 qt5Var = this.C;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.z;
        Object obj6 = this.u;
        Object obj7 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                h7e.d((ngi) obj7, (s0h) obj6, this.v, this.w, this.x, this.y, (rgi) obj5, (t5h) obj4, (t5h) obj3, (cz2) qt5Var, (uu5) obj, nal.K(1));
                break;
            case 1:
                ngi ngiVar = (ngi) obj7;
                s0h s0hVar = (s0h) obj6;
                rgi rgiVar = (rgi) obj5;
                t5h t5hVar = (t5h) obj4;
                t5h t5hVar2 = (t5h) obj3;
                cz2 cz2Var = (cz2) qt5Var;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    h7e.d(ngiVar, s0hVar, this.v, this.w, this.x, this.y, rgiVar, t5hVar, t5hVar2, cz2Var, uu5Var, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                jn4.a((s58) obj7, (t58) obj6, this.v, this.w, this.x, this.y, (gt5) obj5, (gt5) obj4, (gt5) obj3, (gt5) qt5Var, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ r1h(Object obj, Object obj2, boolean z, boolean z2, boolean z3, boolean z4, Object obj3, Object obj4, Object obj5, qt5 qt5Var, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = z;
        this.w = z2;
        this.x = z3;
        this.y = z4;
        this.z = obj3;
        this.A = obj4;
        this.B = obj5;
        this.C = qt5Var;
    }
}
