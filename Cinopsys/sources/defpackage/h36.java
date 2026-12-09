package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class h36 implements Handler.Callback {
    public static final Status G = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status H = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object I = new Object();
    public static h36 J;
    public final AtomicInteger A;
    public final ConcurrentHashMap B;
    public final xe0 C;
    public final xe0 D;
    public final cjk E;
    public volatile boolean F;
    public int q;
    public boolean t;
    public syg u;
    public yik v;
    public final Context w;
    public final d36 x;
    public final ehd y;
    public final AtomicInteger z;

    public h36(Context context, Looper looper) {
        d36 d36Var = d36.d;
        this.q = 10000;
        this.t = false;
        this.z = new AtomicInteger(1);
        this.A = new AtomicInteger(0);
        this.B = new ConcurrentHashMap(5, 0.75f, 1);
        this.C = new xe0(0);
        this.D = new xe0(0);
        this.F = true;
        this.w = context;
        cjk cjkVar = new cjk(looper, this);
        Looper.getMainLooper();
        this.E = cjkVar;
        this.x = d36Var;
        this.y = new ehd((byte) 28);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = d26.k;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(e9e.t() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
            d26.k = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            this.F = false;
        }
        cjkVar.sendMessage(cjkVar.obtainMessage(6));
    }

    public static Status c(i60 i60Var, x43 x43Var) {
        return new Status(17, cg5.n("API: ", (String) i60Var.b.t, " is not available on this device. Connection failed with: ", String.valueOf(x43Var)), x43Var.u, x43Var);
    }

    public static h36 e(Context context) {
        h36 h36Var;
        HandlerThread handlerThread;
        synchronized (I) {
            h36Var = J;
            if (h36Var == null) {
                synchronized (bdl.g) {
                    try {
                        handlerThread = bdl.i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            bdl.i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = bdl.i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = d36.c;
                h36 h36Var2 = new h36(applicationContext, looper);
                J = h36Var2;
                h36Var = h36Var2;
            }
        }
        return h36Var;
    }

    public final boolean a() {
        if (this.t) {
            return false;
        }
        fhd fhdVar = (fhd) ehd.w().q;
        if (fhdVar != null && !fhdVar.t) {
            return false;
        }
        int i = ((SparseIntArray) this.y.q).get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean b(x43 x43Var, int i) {
        d36 d36Var = this.x;
        d36Var.getClass();
        Context context = this.w;
        if (!p37.j(context)) {
            int i2 = x43Var.t;
            PendingIntent pendingIntentA = x43Var.u;
            if (!((i2 == 0 || pendingIntentA == null) ? false : true)) {
                pendingIntentA = null;
                Intent intentA = d36Var.a(i2, context, null);
                if (intentA != null) {
                    pendingIntentA = dbb.A(context, intentA);
                }
            }
            if (pendingIntentA != null) {
                d36Var.d(context, i2, PendingIntent.getActivity(context, 0, GoogleApiActivity.a(context, pendingIntentA, i, true), ajk.a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final xhk d(b36 b36Var) {
        i60 i60Var = b36Var.e;
        ConcurrentHashMap concurrentHashMap = this.B;
        xhk xhkVar = (xhk) concurrentHashMap.get(i60Var);
        if (xhkVar == null) {
            xhkVar = new xhk(this, b36Var);
            concurrentHashMap.put(i60Var, xhkVar);
        }
        if (xhkVar.g.l()) {
            this.D.add(i60Var);
        }
        xhkVar.n();
        return xhkVar;
    }

    public final void f(x43 x43Var, int i) {
        if (b(x43Var, i)) {
            return;
        }
        cjk cjkVar = this.E;
        cjkVar.sendMessage(cjkVar.obtainMessage(5, i, 0, x43Var));
    }

    /* JADX WARN: Code duplicated, block: B:151:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:153:0x0302  */
    /* JADX WARN: Code duplicated, block: B:155:0x0320  */
    /* JADX WARN: Code duplicated, block: B:157:0x032a  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v9 xhk, still in use, count: 2, list:
          (r2v9 xhk) from 0x02f4: IGET (r2v9 xhk) A[WRAPPED] (LINE:757) xhk.l int
          (r2v9 xhk) from 0x02fa: PHI (r2 I:??) = (r2v6 xhk), (r2v9 xhk) binds: [B:149:0x02f9, B:201:0x02fa] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r15) {
        /*
            Method dump skipped, instruction units count: 1020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h36.handleMessage(android.os.Message):boolean");
    }
}
