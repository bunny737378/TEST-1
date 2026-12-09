package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class wgk implements qgk {
    public final f9j a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final LinkedHashSet d = new LinkedHashSet();

    public wgk(f9j f9jVar, vgk vgkVar) {
        this.a = f9jVar;
    }

    public final boolean a(b4 b4Var) {
        boolean zAdd;
        synchronized (this.c) {
            zAdd = this.d.add(b4Var);
        }
        return zAdd;
    }

    public final void b(f9j f9jVar, String str, Object... objArr) {
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(obj instanceof String ? tb2.p(new StringBuilder("'"), (String) obj, '\'') : obj.toString());
        }
        this.b.post(new ey(f9jVar, str, arrayList, (byte) 8));
    }

    public final void c(float f, String str) {
        str.getClass();
        b(this.a, "loadVideo", str, Float.valueOf(f));
    }
}
