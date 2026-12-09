package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class sfl {
    public static final HashMap n = new HashMap();
    public final Context a;
    public final mu5 b;
    public boolean g;
    public final Intent h;
    public ofl l;
    public czk m;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final z6l j = new z6l(this, (byte) 1);
    public final AtomicInteger k = new AtomicInteger(0);
    public final String c = "AppUpdateService";
    public final WeakReference i = new WeakReference(null);

    public sfl(Context context, mu5 mu5Var, Intent intent) {
        this.a = context;
        this.b = mu5Var;
        this.h = intent;
    }

    public static void b(sfl sflVar, jal jalVar) {
        czk czkVar = sflVar.m;
        mu5 mu5Var = sflVar.b;
        ArrayList arrayList = sflVar.d;
        int i = 0;
        if (czkVar != null || sflVar.g) {
            if (!sflVar.g) {
                jalVar.run();
                return;
            } else {
                mu5Var.f("Waiting to bind to the service.", new Object[0]);
                arrayList.add(jalVar);
                return;
            }
        }
        mu5Var.f("Initiate binding to the service.", new Object[0]);
        arrayList.add(jalVar);
        ofl oflVar = new ofl(sflVar);
        sflVar.l = oflVar;
        sflVar.g = true;
        if (sflVar.a.bindService(sflVar.h, oflVar, 1)) {
            return;
        }
        mu5Var.f("Failed to bind to the service.", new Object[0]);
        sflVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wv2 wv2Var = new wv2("Failed to bind to the service.");
            jyg jygVar = ((jal) obj).q;
            if (jygVar != null) {
                jygVar.a(wv2Var);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap map = n;
        synchronized (map) {
            if (!map.containsKey(this.c)) {
                HandlerThread handlerThread = new HandlerThread(this.c, 10);
                handlerThread.start();
                map.put(this.c, new Handler(handlerThread.getLooper()));
            }
            handler = (Handler) map.get(this.c);
        }
        return handler;
    }

    public final void c(jyg jygVar) {
        synchronized (this.f) {
            this.e.remove(jygVar);
        }
        a().post(new tdl(this, (byte) 0));
    }

    public final void d() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((jyg) it.next()).a(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
