package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class th3 {
    public static final th3 a = new th3();
    public static final ArrayList b = new ArrayList();

    public final synchronized void a(Activity activity) {
        ArrayList arrayList = b;
        vl2.z0(new d2(activity, (byte) 11), arrayList);
        arrayList.add(new WeakReference(activity));
    }

    public final synchronized void b(Activity activity) {
        vl2.z0(new j0((Object) activity, (byte) 23), b);
    }
}
