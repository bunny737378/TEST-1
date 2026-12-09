package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class u53 {
    public final pck a;
    public final Context b;
    public final Object c;
    public final LinkedHashSet d;
    public Object e;

    public u53(Context context, pck pckVar) {
        this.a = pckVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = applicationContext;
        this.c = new Object();
        this.d = new LinkedHashSet();
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.c) {
            Object obj2 = this.e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.e = obj;
                this.a.e.execute(new yt(ql2.y1(this.d), this, (byte) 5));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
