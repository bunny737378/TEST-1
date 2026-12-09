package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qm5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ int u;

    public /* synthetic */ qm5(int i, int i2, byte b) {
        this.q = b;
        this.t = i;
        this.u = i2;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        float fFloatValue = 0.0f;
        int i = this.u;
        int i2 = this.t;
        switch (b) {
            case 0:
                if (i2 != 0) {
                    fFloatValue = i / i2;
                }
                break;
            default:
                Float fW0 = a7e.w0(i2, i);
                if (fW0 != null) {
                    fFloatValue = fW0.floatValue();
                }
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
