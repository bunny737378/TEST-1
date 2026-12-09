package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f6e implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ s8h t;
    public final /* synthetic */ mzf u;

    public /* synthetic */ f6e(s8h s8hVar, mzf mzfVar, byte b) {
        this.q = b;
        this.t = s8hVar;
        this.u = mzfVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        mzf mzfVar = this.u;
        s8h s8hVar = this.t;
        w04 w04Var = (w04) obj;
        switch (b) {
            case 0:
                w04Var.getClass();
                return s8hVar.a(mzfVar, 0.0f);
            default:
                w04Var.getClass();
                float fY0 = w04Var.y0(8.0f);
                float fFloatValue = ((Number) s8hVar.c.d()).floatValue();
                return s8hVar.a(mzfVar, fY0 * (fFloatValue >= 0.0f ? fFloatValue : 0.0f));
        }
    }
}
