package defpackage;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public abstract class ji8 {
    public static final e76 a;

    static {
        Object obj;
        int i = tvg.a;
        try {
            System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
        }
        try {
            Iterator it = d9e.Z(d9e.O(Arrays.asList(new pu()).iterator())).iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    ((pu) next).getClass();
                    do {
                        ((pu) it.next()).getClass();
                    } while (it.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            if (((pu) obj) == null) {
                ds.r("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                a = new e76(f76.a(mainLooper));
            } else {
                ds.r("The main looper is not available");
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
