package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r20 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ lib t;

    public /* synthetic */ r20(lib libVar, int i) {
        this.q = (byte) 3;
        this.t = libVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        lib libVar = this.t;
        kib kibVar = (kib) obj;
        switch (b) {
            case 0:
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            case 1:
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            case 2:
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            case 3:
                kibVar.getClass();
                kib.m(kibVar, libVar, 0, 0);
                break;
            case 4:
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            case 5:
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            case 6:
                kib.m(kibVar, libVar, 0, 0);
                break;
            case 7:
                kibVar.getClass();
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            case 8:
                kibVar.getClass();
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            case 9:
                if (kibVar.d() == eh7.q || kibVar.e() == 0) {
                    kibVar.f(libVar);
                    libVar.p0(r47.d(0L, libVar.w), 0.0f, null);
                } else {
                    long jE = ((long) (kibVar.e() - libVar.q)) << 32;
                    kibVar.f(libVar);
                    libVar.p0(r47.d(jE, libVar.w), 0.0f, null);
                }
                break;
            case 10:
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            case 11:
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            case 12:
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            case 14:
                kib.m(kibVar, libVar, 0, 0);
                break;
            case 15:
                kibVar.g(libVar, 0, 0, 0.0f);
                break;
            default:
                kib.m(kibVar, libVar, 0, 0);
                break;
        }
        return woiVar;
    }

    public /* synthetic */ r20(lib libVar, byte b) {
        this.q = b;
        this.t = libVar;
    }
}
