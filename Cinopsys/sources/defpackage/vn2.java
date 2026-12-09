package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vn2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ omb t;
    public final /* synthetic */ int u;
    public final /* synthetic */ eh7 v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ e4a x;

    public /* synthetic */ vn2(omb ombVar, int i, eh7 eh7Var, e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = ombVar;
        this.u = i;
        this.v = eh7Var;
        this.w = e4aVar;
        this.x = e4aVar2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        gt5 gt5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.x;
        e4a e4aVar2 = this.w;
        eh7 eh7Var = this.v;
        int i = this.u;
        omb ombVar = this.t;
        switch (b) {
            case 0:
                int iQ = yy1.Q(Float.intBitsToFloat((int) (((rma) obj).a >> 32)), (int) (((vjg) ombVar).Q >> 32), i, eh7Var);
                gt5 gt5Var2 = (gt5) e4aVar2.getValue();
                if (gt5Var2 != null) {
                    Integer num = (Integer) e4aVar.getValue();
                    gt5Var2.j((num == null || iQ != num.intValue()) ? Integer.valueOf(iQ) : null);
                }
                break;
            default:
                int iQ2 = yy1.Q(((Float) obj).floatValue(), (int) (((vjg) ombVar).Q >> 32), i, eh7Var);
                Integer num2 = (Integer) e4aVar2.getValue();
                if ((num2 == null || iQ2 != num2.intValue()) && (gt5Var = (gt5) e4aVar.getValue()) != null) {
                    gt5Var.j(Integer.valueOf(iQ2));
                }
                break;
        }
        return woiVar;
    }
}
