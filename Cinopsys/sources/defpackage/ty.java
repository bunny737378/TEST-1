package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ty extends ThreadLocal {
    public final /* synthetic */ byte a;

    public /* synthetic */ ty(byte b) {
        this.a = b;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    vy vyVar = new vy(choreographer, bn1.v(looperMyLooper));
                    return i53.G(vyVar, vyVar.D);
                }
                ds.r("no Looper on this thread");
                return null;
            case 1:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(ohk.a);
                return simpleDateFormat;
            case 2:
                zmk zmkVar = new zmk();
                zmkVar.q = 0;
                return zmkVar;
            case 3:
                return 0L;
            default:
                tl8.X(Thread.currentThread());
                mgl mglVar = new mgl();
                mglVar.a = false;
                mglVar.b = null;
                Thread threadCurrentThread = Thread.currentThread();
                WeakHashMap weakHashMap = agl.c;
                synchronized (weakHashMap) {
                    weakHashMap.put(threadCurrentThread, mglVar);
                    break;
                }
                return mglVar;
        }
    }
}
