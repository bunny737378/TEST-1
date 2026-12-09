package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class pzi {
    public final qzi a = new qzi();

    public final void a(String str, AutoCloseable autoCloseable) {
        AutoCloseable autoCloseable2;
        qzi qziVar = this.a;
        if (qziVar.d) {
            qzi.a(autoCloseable);
            return;
        }
        synchronized (qziVar.a) {
            autoCloseable2 = (AutoCloseable) qziVar.b.put(str, autoCloseable);
        }
        qzi.a(autoCloseable2);
    }

    public final void b() {
        qzi qziVar = this.a;
        if (!qziVar.d) {
            qziVar.d = true;
            synchronized (qziVar.a) {
                Iterator it = qziVar.b.values().iterator();
                while (it.hasNext()) {
                    qzi.a((AutoCloseable) it.next());
                }
                Iterator it2 = qziVar.c.iterator();
                while (it2.hasNext()) {
                    qzi.a((AutoCloseable) it2.next());
                }
                qziVar.c.clear();
            }
        }
        d();
    }

    public final AutoCloseable c(String str) {
        AutoCloseable autoCloseable;
        qzi qziVar = this.a;
        synchronized (qziVar.a) {
            autoCloseable = (AutoCloseable) qziVar.b.get(str);
        }
        return autoCloseable;
    }

    public void d() {
    }
}
