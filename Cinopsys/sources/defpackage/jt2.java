package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class jt2 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ cv2 t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ jt2(cv2 cv2Var, et5 et5Var, gt5 gt5Var, int i, byte b) {
        this.q = b;
        this.t = cv2Var;
        this.u = et5Var;
        this.v = gt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        gt5 gt5Var = this.v;
        et5 et5Var = this.u;
        cv2 cv2Var = this.t;
        uu5 uu5Var = (uu5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                cz1.z(cv2Var, et5Var, gt5Var, uu5Var, nal.K(1));
                break;
            case 1:
                cz1.K(cv2Var, et5Var, gt5Var, uu5Var, nal.K(1));
                break;
            case 2:
                cz1.u(cv2Var, et5Var, gt5Var, uu5Var, nal.K(1));
                break;
            case 3:
                cz1.B(cv2Var, et5Var, gt5Var, uu5Var, nal.K(1));
                break;
            default:
                cz1.H(cv2Var, et5Var, gt5Var, uu5Var, nal.K(1));
                break;
        }
        return woiVar;
    }
}
