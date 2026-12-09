package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zsa implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ do7 t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;
    public final /* synthetic */ float w;

    public /* synthetic */ zsa(do7 do7Var, float f, float f2, float f3, byte b) {
        this.q = b;
        this.t = do7Var;
        this.u = f;
        this.v = f2;
        this.w = f3;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        float fT = 1.0f;
        float f = this.w;
        float f2 = this.v;
        float f3 = this.u;
        do7 do7Var = this.t;
        switch (b) {
            case 0:
                if (((c4b) do7Var.d.b).h() <= 0) {
                    fT = zsk.t((((c4b) do7Var.d.c).h() - (f3 - f2)) / f, 0.0f, 1.0f);
                }
                break;
            default:
                zn7 zn7Var = do7Var.d;
                if (((c4b) zn7Var.b).h() <= 0) {
                    fT = zsk.t((((c4b) zn7Var.c).h() - (f3 - f2)) / f, 0.0f, 1.0f);
                }
                break;
        }
        return Float.valueOf(fT);
    }
}
