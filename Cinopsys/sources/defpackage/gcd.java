package defpackage;

import android.util.Log;
import j$.time.Instant;
import java.io.File;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gcd implements Predicate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gcd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return ((ncd) obj).d.equals((String) obj2);
            case 1:
                return ((ncd) obj).d.equals((String) obj2);
            case 2:
                return ((ncd) obj).d.equals((String) obj2);
            default:
                Instant instant = (Instant) obj2;
                File file = (File) obj;
                Instant instantOfEpochMilli = Instant.ofEpochMilli(file.lastModified());
                String str = "Perfetto file [lmt=" + instantOfEpochMilli + ", sst=" + instant + "] " + file.getName();
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str, null);
                }
                return !instantOfEpochMilli.isBefore(instant);
        }
    }
}
