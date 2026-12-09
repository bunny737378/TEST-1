package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h24 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ float t;

    public /* synthetic */ h24(float f, byte b) {
        this.q = b;
        this.t = f;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        float f = this.t;
        switch (b) {
            case 0:
                return Float.valueOf(f * 2.0f);
            default:
                return Float.valueOf(f);
        }
    }
}
