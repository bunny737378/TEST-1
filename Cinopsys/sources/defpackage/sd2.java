package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sd2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ m7a t;

    public /* synthetic */ sd2(m7a m7aVar, byte b) {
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
                m7aVar.f(x4a.INSTANCE);
                break;
            case 1:
                m7aVar.f(sfa.INSTANCE);
                break;
            case 2:
                m7aVar.f(cs5.INSTANCE);
                break;
            default:
                int i = MainActivity.M0;
                m7aVar.f(new dgg("icon_lapsed"));
                break;
        }
        return woiVar;
    }
}
