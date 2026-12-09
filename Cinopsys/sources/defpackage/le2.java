package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class le2 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ gt5 t;

    public /* synthetic */ le2(gt5 gt5Var, byte b) {
        this.q = b;
        this.t = gt5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        gt5 gt5Var = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                gt5Var.j(new sz7(str, (String) null, (String) null, 6));
                return woi.a;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                gt5Var.j(new jfb(str2, (Integer) null, 2));
                return woi.a;
            case 2:
                return new r47(((long) ((Number) gt5Var.j(Integer.valueOf((int) (((a57) obj).a & 4294967295L)))).intValue()) & 4294967295L);
            case 3:
                return new r47(((long) ((Number) gt5Var.j(Integer.valueOf((int) (((a57) obj).a & 4294967295L)))).intValue()) & 4294967295L);
            case 4:
                return new r47(((long) ((Number) gt5Var.j(Integer.valueOf((int) (((a57) obj).a >> 32)))).intValue()) << 32);
            case 5:
                return new r47(((long) ((Number) gt5Var.j(Integer.valueOf((int) (((a57) obj).a >> 32)))).intValue()) << 32);
            case 6:
                ka4 ka4Var = (ka4) obj;
                ka4Var.getClass();
                gt5Var.j(new sz7((String) null, ka4Var.a, ka4Var.i, 1));
                return woi.a;
            case 7:
                syf syfVar = (syf) gt5Var.j((wyf) obj);
                synchronized (xyf.d) {
                    xyf.e = xyf.e.m(syfVar.g());
                }
                return syfVar;
            default:
                Long l = (Long) obj;
                l.getClass();
                return gt5Var.j(l);
        }
    }
}
