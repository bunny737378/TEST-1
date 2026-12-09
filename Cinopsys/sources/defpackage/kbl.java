package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class kbl {
    public static final lwk a;
    public static final lwk b;
    public static volatile nmk c;
    public static final Object d;
    public static Context e;

    static {
        new lwk(i5l.g("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"), (byte) 0);
        new lwk(i5l.g("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"), (byte) 1);
        new lwk(i5l.g("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"), (byte) 2);
        new lwk(i5l.g("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"), (byte) 3);
        a = new lwk(i5l.g("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"), (byte) 4);
        b = new lwk(i5l.g("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), (byte) 5);
        d = new Object();
    }

    public static void a() {
        if (c != null) {
            return;
        }
        ual.p(e);
        synchronized (d) {
            if (c == null) {
                c = rlk.f(hl4.c(e, hl4.d, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl"));
            }
        }
    }

    public static xfl b(String str, a7l a7lVar, boolean z, boolean z2) {
        try {
            a();
            ual.p(e);
            try {
                return ((elk) c).J(new zel(str, a7lVar, z, z2), new uka(e.getPackageManager())) ? xfl.e : new tfl(new k8l(z, str, a7lVar));
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
                return xfl.r(e2, "module call");
            }
        } catch (dl4 e3) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            return xfl.r(e3, "module init: ".concat(String.valueOf(e3.getMessage())));
        }
    }
}
