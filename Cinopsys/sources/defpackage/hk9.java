package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hk9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qgi t;

    public /* synthetic */ hk9(qgi qgiVar, byte b) {
        this.q = b;
        this.t = qgiVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        qgi qgiVar = this.t;
        switch (b) {
            case 0:
                return qgiVar.c.getValue();
            case 1:
                return qgiVar.f();
            case 2:
                return qgiVar.c.getValue();
            case 3:
                return qgiVar.f();
            case 4:
                return qgiVar.c.getValue();
            case 5:
                return qgiVar.f();
            case 6:
                return qgiVar.c.getValue();
            default:
                return qgiVar.f();
        }
    }
}
