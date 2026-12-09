package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b92 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rgi t;

    public /* synthetic */ b92(rgi rgiVar, byte b) {
        this.q = b;
        this.t = rgiVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        rgi rgiVar = this.t;
        switch (b) {
            case 0:
                return rgiVar.c.getValue();
            case 1:
                return rgiVar.f();
            case 2:
                return rgiVar.c.getValue();
            case 3:
                return rgiVar.f();
            case 4:
                return rgiVar.c.getValue();
            case 5:
                return rgiVar.f();
            case 6:
                return rgiVar.c.getValue();
            case 7:
                return rgiVar.f();
            case 8:
                return rgiVar.c.getValue();
            case 9:
                return rgiVar.f();
            case 10:
                return rgiVar.c.getValue();
            case 11:
                return rgiVar.f();
            case 12:
                return rgiVar.c.getValue();
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return rgiVar.f();
            case 14:
                return rgiVar.c.getValue();
            default:
                return rgiVar.f();
        }
    }
}
