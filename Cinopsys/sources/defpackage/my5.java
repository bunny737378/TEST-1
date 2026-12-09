package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class my5 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ my5(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                n81.c();
                return wh3.a();
            case 1:
                return o16.f;
            case 2:
                return new w16(true);
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                return null;
            case 8:
                return new s76();
            case 9:
                p96.a.getClass();
                return n96.b;
            case 10:
                return new ml7(0, 0);
            case 11:
                return new c4b(0);
            case 12:
                return new ml7(0, 0);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new ml7(0, 0);
            case 14:
                return new ml7(0, 0);
            case 15:
                return woiVar;
            case 16:
                throw new IllegalStateException("CompositionLocal LocalHostDefaultProvider not present");
            case 17:
                return new j23();
            case 18:
                return new ArrayList();
            case 19:
                return new ArrayList();
            case 20:
                ay3 ay3Var = xc4.a;
                return ji8.a.x;
            case 21:
                return bwi.a();
            case 22:
                return Boolean.TRUE;
            case 23:
                zk4 zk4Var = pz6.a;
                return pw3.a;
            case 24:
                return null;
            case 25:
                return new cf4(48.0f);
            case 26:
                return new xs4("com.cinopsys.movieshows.ui.navigation.IntroKey", l77.INSTANCE, new Annotation[0]);
            case 27:
            case 28:
                return woiVar;
            default:
                return cc7.b;
        }
    }

    public /* synthetic */ my5(y87 y87Var, byte b) {
        this.q = b;
    }
}
