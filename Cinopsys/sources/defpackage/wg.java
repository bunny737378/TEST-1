package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import java.lang.annotation.Annotation;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wg implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ wg(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        Choreographer choreographer;
        byte b = this.q;
        woi woiVar = woi.a;
        byte b2 = 0;
        switch (b) {
            case 0:
                return Integer.valueOf(eqc.t.c(2147418112) + 65536);
            case 1:
                return UUID.randomUUID().toString();
            case 2:
                return Boolean.valueOf(dtk.m());
            case 3:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    ay3 ay3Var = xc4.a;
                    choreographer = (Choreographer) bf3.b0(ji8.a, new sy(b2));
                }
                vy vyVar = new vy(choreographer, bn1.v(Looper.getMainLooper()));
                return i53.G(vyVar, vyVar.D);
            case 4:
                wv0[] wv0VarArrValues = wv0.values();
                wv0VarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.core.common.Backend", (Enum[]) wv0VarArrValues);
            case 5:
                return new vrd("com.revenuecat.purchases.common.events.BackendEvent", r1d.a(fy0.class), new kg2[]{r1d.a(cx0.class), r1d.a(fx0.class), r1d.a(jx0.class), r1d.a(px0.class), r1d.a(sx0.class), r1d.a(ey0.class)}, new id7[]{ax0.a, dx0.a, hx0.a, nx0.a, qx0.a, wx0.a}, new Annotation[0]);
            case 6:
                return p92.Companion.serializer();
            case 7:
                return f92.Companion.serializer();
            case 8:
                return ml3.Companion.serializer();
            case 9:
                return kl3.Companion.serializer();
            case 10:
                return il3.Companion.serializer();
            case 11:
                return new vrd("com.revenuecat.purchases.common.events.BackendStoredEvent", r1d.a(h01.class), new kg2[]{r1d.a(qz0.class), r1d.a(tz0.class), r1d.a(xz0.class), r1d.a(a01.class), r1d.a(d01.class), r1d.a(g01.class)}, new id7[]{oz0.a, rz0.a, vz0.a, yz0.a, b01.a, e01.a}, new Annotation[0]);
            case 12:
                return new sb1();
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ocg ocgVar = ocg.a;
                return new aw7(ocgVar, ocgVar);
            case 14:
                ocg ocgVar2 = ocg.a;
                return new aw7(ocgVar2, ocgVar2);
            case 15:
                return null;
            case 16:
            case 17:
                return woiVar;
            case 18:
                return null;
            case 19:
                return u92.Companion.serializer();
            case 20:
                return bf3.n("com.revenuecat.purchases.models.Checksum.Algorithm", u92.values(), new String[]{"sha256", "sha384", "sha512", "md5"}, new Annotation[][]{null, null, null, null});
            case 21:
                return tl8.B(Boolean.FALSE);
            case 22:
                return Boolean.FALSE;
            case 23:
            case 24:
                return null;
            case 25:
            case 26:
                return woiVar;
            case 27:
                return mp2.q;
            case 28:
                return new mzf();
            default:
                return new v52((byte) 11);
        }
    }
}
