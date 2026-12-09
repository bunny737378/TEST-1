package defpackage;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class jo implements io {
    public static volatile jo c;
    public final AppMeasurementSdk a;
    public final ConcurrentHashMap b;

    public jo(AppMeasurementSdk appMeasurementSdk) {
        ual.p(appMeasurementSdk);
        this.a = appMeasurementSdk;
        this.b = new ConcurrentHashMap();
    }

    public final void a(String str, String str2, Bundle bundle) {
        if (!huk.c.contains(str) && huk.a(str2, bundle) && huk.b(str, str2, bundle)) {
            if ("clx".equals(str) && "_ae".equals(str2)) {
                bundle.putLong("_r", 1L);
            }
            this.a.logEvent(str, str2, bundle);
        }
    }

    public final akd b(String str, pe8 pe8Var) {
        vfg mxiVar;
        if (!huk.c.contains(str)) {
            boolean zIsEmpty = str.isEmpty();
            ConcurrentHashMap concurrentHashMap = this.b;
            if (zIsEmpty || !concurrentHashMap.containsKey(str) || concurrentHashMap.get(str) == null) {
                boolean zEquals = "fiam".equals(str);
                AppMeasurementSdk appMeasurementSdk = this.a;
                if (zEquals) {
                    mxiVar = new iik(appMeasurementSdk, pe8Var);
                } else {
                    mxiVar = "clx".equals(str) ? new mxi(appMeasurementSdk, pe8Var) : null;
                }
                if (mxiVar != null) {
                    concurrentHashMap.put(str, mxiVar);
                    return new akd((byte) 22);
                }
            }
        }
        return null;
    }
}
