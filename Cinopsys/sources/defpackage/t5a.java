package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t5a implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qgi t;

    public /* synthetic */ t5a(qgi qgiVar, byte b) {
        this.q = b;
        this.t = qgiVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        qgi qgiVar = this.t;
        switch (b) {
            case 0:
                return Boolean.valueOf(qgiVar.g());
            case 1:
                return Long.valueOf(qgiVar.b());
            default:
                return Boolean.valueOf(!e77.i(qgiVar.c.getValue(), qgiVar.a.q()) || qgiVar.g() || ((Boolean) qgiVar.h.getValue()).booleanValue());
        }
    }
}
