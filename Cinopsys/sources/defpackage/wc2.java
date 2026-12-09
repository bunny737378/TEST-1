package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wc2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ m7a t;

    public /* synthetic */ wc2(m7a m7aVar, byte b) {
        this.q = b;
        this.t = m7aVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        m7a m7aVar = this.t;
        switch (b) {
            case 0:
                m7aVar.f(c8d.INSTANCE);
                return woiVar;
            case 1:
                m7aVar.f(o6d.INSTANCE);
                return woiVar;
            case 2:
                m7aVar.f(new s3g(null));
                return woiVar;
            case 3:
                m7aVar.f(new ekg(null, null, 7));
                return woiVar;
            case 4:
                m7aVar.f(new hja(null));
                return woiVar;
            case 5:
                m7aVar.f(f6d.INSTANCE);
                return woiVar;
            case 6:
                m7aVar.f(o7d.INSTANCE);
                return woiVar;
            case 7:
                m7aVar.f(e7d.INSTANCE);
                return woiVar;
            case 8:
                m7aVar.f(d93.INSTANCE);
                return woiVar;
            case 9:
                m7a.h(m7aVar, sm1.u);
                return woiVar;
            case 10:
                m7aVar.e();
                return woiVar;
            case 11:
                m7aVar.f(new ige("TIPS_FEATURES", null));
                return woiVar;
            case 12:
                m7aVar.f(qj1.INSTANCE);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                m7aVar.f(z5.INSTANCE);
                return woiVar;
            default:
                kzf kzfVar = m7aVar.e;
                kzfVar.getClass();
                return tl8.q(kzfVar).c;
        }
    }
}
