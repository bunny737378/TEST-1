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
public final class yel {
    public static final HashMap n = new HashMap();
    public final Context a;
    public final m37 b;
    public boolean g;
    public final Intent h;
    public fwk l;
    public wyk m;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final z6l j = new z6l(this, 0);
    public final AtomicInteger k = new AtomicInteger(0);
    public final String c = "com.google.android.finsky.inappreviewservice.InAppReviewService";
    public final WeakReference i = new WeakReference(null);

    public yel(Context context, m37 m37Var, Intent intent) {
        this.a = context;
        this.b = m37Var;
        this.h = intent;
    }

    public static /* bridge */ /* synthetic */ void b(yel yelVar, vyk vykVar) {
        wyk wykVar = yelVar.m;
        m37 m37Var = yelVar.b;
        ArrayList arrayList = yelVar.d;
        int i = 0;
        if (wykVar != null || yelVar.g) {
            if (!yelVar.g) {
                vykVar.run();
                return;
            } else {
                m37Var.a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(vykVar);
                return;
            }
        }
        m37Var.a("Initiate binding to the service.", new Object[0]);
        arrayList.add(vykVar);
        fwk fwkVar = new fwk(yelVar, (byte) 1);
        yelVar.l = fwkVar;
        yelVar.g = true;
        if (yelVar.a.bindService(yelVar.h, fwkVar, 1)) {
            return;
        }
        m37Var.a("Failed to bind to the service.", new Object[0]);
        yelVar.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((d5l) obj).c(new at3((byte) 11));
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

    public final void c() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((jyg) it.next()).a(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
