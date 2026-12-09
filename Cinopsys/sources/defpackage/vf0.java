package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vf0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ws4 t;

    public /* synthetic */ vf0(ws4 ws4Var, byte b) {
        this.q = b;
        this.t = ws4Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        ws4 ws4Var = this.t;
        int iIntValue = ((Integer) obj).intValue();
        switch (b) {
            case 0:
                return ((dw6) ws4Var.get(iIntValue)).name();
            case 1:
                return ws4Var.get(iIntValue);
            case 2:
                return ((il5) ws4Var.get(iIntValue)).name();
            case 3:
                return ((lrc) ws4Var.get(iIntValue)).name();
            default:
                return ((i0g) ws4Var.get(iIntValue)).name();
        }
    }
}
