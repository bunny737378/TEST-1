package defpackage;

import android.content.Context;
import android.os.Build;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class bb6 {
    public static final qpb b = new qpb("fire-global");
    public static final qpb c = new qpb("fire-count");
    public static final qpb d = new qpb("last-used-date");
    public final q97 a;

    public bb6(Context context, String str) {
        this.a = new q97(context, "FirebaseHeartBeat".concat(str));
    }

    public static String b(long j) {
        return Build.VERSION.SDK_INT >= 26 ? DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE) : new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public static qpb c(t3a t3aVar, String str) {
        for (Map.Entry entry : t3aVar.a().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        String str2 = ((qpb) entry.getKey()).a;
                        str2.getClass();
                        return new qpb(str2);
                    }
                }
            }
        }
        return null;
    }

    public final synchronized ArrayList a() {
        ArrayList arrayList = new ArrayList();
        String strB = b(System.currentTimeMillis());
        ja3 ja3Var = null;
        for (Map.Entry entry : ((Map) bf3.b0(ip4.q, new l26(this.a, ja3Var, (byte) 6))).entrySet()) {
            if (entry.getValue() instanceof Set) {
                HashSet hashSet = new HashSet((Set) entry.getValue());
                hashSet.remove(strB);
                if (!hashSet.isEmpty()) {
                    arrayList.add(nq0.a(((qpb) entry.getKey()).a, new ArrayList(hashSet)));
                }
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            try {
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
        return arrayList;
    }
}
