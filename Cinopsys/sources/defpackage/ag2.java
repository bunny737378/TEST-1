package defpackage;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ag2 extends AppWidgetProvider {
    public final ay3 a;
    public final p4 b;
    public final boolean c;

    public ag2(p4 p4Var, boolean z) {
        p4Var.getClass();
        this.a = xc4.a;
        this.b = p4Var;
        this.c = z;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x005a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0058 -> B:19:0x005b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.hc3 r6, android.content.Context r7, int[] r8, defpackage.la3 r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof defpackage.rx5
            if (r0 == 0) goto L13
            r0 = r9
            rx5 r0 = (defpackage.rx5) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            rx5 r0 = new rx5
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.z
            int r1 = r0.B
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2f
            int r6 = r0.y
            int r7 = r0.x
            int[] r8 = r0.w
            android.content.Context r1 = r0.v
            defpackage.d26.N(r9)
            r9 = r8
            r8 = r1
            goto L5b
        L2f:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L36:
            defpackage.d26.N(r9)
            r5.g(r6, r7)
            int r6 = r8.length
            r9 = 0
            r4 = r8
            r8 = r7
            r7 = r9
            r9 = r4
        L42:
            if (r7 >= r6) goto L5d
            r1 = r9[r7]
            r0.v = r8
            r0.w = r9
            r0.x = r7
            r0.y = r6
            r0.B = r2
            p4 r3 = r5.b
            java.lang.Object r1 = r3.f(r8, r1, r0)
            jc3 r3 = defpackage.jc3.q
            if (r1 != r3) goto L5b
            return r3
        L5b:
            int r7 = r7 + r2
            goto L42
        L5d:
            woi r5 = defpackage.woi.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag2.a(hc3, android.content.Context, int[], la3):java.lang.Object");
    }

    public final Object b(hc3 hc3Var, Context context, int i, String str, ojg ojgVar) {
        g(hc3Var, context);
        p4 p4Var = this.b;
        p4Var.getClass();
        Object objI = p4Var.i(context, new hc0(i), null, new kx5((Object) str, (ja3) null, (byte) 1), ojgVar);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objI != jc3Var) {
            objI = woiVar;
        }
        return objI == jc3Var ? objI : woiVar;
    }

    public final Object c(hc3 hc3Var, Context context, int i, Bundle bundle, ojg ojgVar) {
        Object objI;
        g(hc3Var, context);
        p4 p4Var = this.b;
        boolean z = p4Var.k() instanceof vtf;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        if (z || (objI = p4Var.i(context, new hc0(i), bundle, new kx5((Object) bundle, (ja3) null, (byte) 0), ojgVar)) != jc3Var) {
            objI = woiVar;
        }
        return objI == jc3Var ? objI : woiVar;
    }

    public final Object d(hc3 hc3Var, Context context, int[] iArr, ojg ojgVar) {
        g(hc3Var, context);
        ArrayList arrayList = new ArrayList(iArr.length);
        int length = iArr.length;
        int i = 0;
        while (i < length) {
            ag2 ag2Var = this;
            arrayList.add(i53.c(hc3Var, null, new p12((Object) ag2Var, (Object) context, iArr[i], (ja3) null, (byte) 6), 3));
            i++;
            this = ag2Var;
        }
        Object objT = jn4.t(arrayList, ojgVar);
        return objT == jc3.q ? objT : woi.a;
    }

    public final void e(Context context, AppWidgetManager appWidgetManager, int i, Bundle bundle) {
        if (as4.U(context, new i32((Object) this, i, (Object) bundle, (byte) 2))) {
            return;
        }
        ez1.E(this, this.a, new vf2(this, context, i, (Object) bundle, (ja3) null, (byte) 3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0072, code lost:
    
        if (r1.equals("android.intent.action.LOCALE_CHANGED") != false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(android.content.Context r9, android.content.Intent r10) {
        /*
            r8 = this;
            java.lang.String r0 = "appWidgetIds"
            java.lang.String r1 = r10.getAction()     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            if (r1 == 0) goto La9
            int r2 = r1.hashCode()     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            r3 = -19011148(0xfffffffffedde9b4, float:-1.4748642E38)
            if (r2 == r3) goto L6a
            r3 = 649033583(0x26af776f, float:1.2175437E-15)
            if (r2 == r3) goto L5f
            r0 = 1989767543(0x76997177, float:1.5560991E33)
            if (r2 != r0) goto La9
            java.lang.String r0 = "ACTION_TRIGGER_LAMBDA"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            if (r0 == 0) goto La9
            java.lang.String r0 = "EXTRA_ACTION_KEY"
            java.lang.String r5 = r10.getStringExtra(r0)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            if (r5 == 0) goto L57
            java.lang.String r0 = "EXTRA_APPWIDGET_ID"
            r1 = -1
            int r4 = r10.getIntExtra(r0, r1)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            if (r4 == r1) goto L4f
            i32 r10 = new i32     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            r0 = 1
            r10.<init>(r8, r4, r5, r0)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            boolean r10 = defpackage.as4.U(r9, r10)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            if (r10 != 0) goto Lb8
            ay3 r10 = r8.a     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            vf2 r1 = new vf2     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            r6 = 0
            r7 = 4
            r2 = r8
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            defpackage.ez1.E(r2, r10, r1)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            return
        L4f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            java.lang.String r9 = "Intent is missing AppWidgetId extra"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            throw r8     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
        L57:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            java.lang.String r9 = "Intent is missing ActionKey extra"
            r8.<init>(r9)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            throw r8     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
        L5f:
            r2 = r8
            r3 = r9
            java.lang.String r8 = "androidx.glance.appwidget.action.DEBUG_UPDATE"
            boolean r8 = r1.equals(r8)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            if (r8 != 0) goto L74
            goto Lab
        L6a:
            r2 = r8
            r3 = r9
            java.lang.String r8 = "android.intent.action.LOCALE_CHANGED"
            boolean r8 = r1.equals(r8)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            if (r8 == 0) goto Lab
        L74:
            android.appwidget.AppWidgetManager r8 = android.appwidget.AppWidgetManager.getInstance(r3)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            java.lang.String r9 = r3.getPackageName()     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            java.lang.Class r1 = r2.getClass()     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            java.lang.String r1 = r1.getCanonicalName()     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            if (r1 == 0) goto La1
            android.content.ComponentName r4 = new android.content.ComponentName     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            r4.<init>(r9, r1)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            boolean r9 = r10.hasExtra(r0)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            if (r9 == 0) goto L99
            int[] r9 = r10.getIntArrayExtra(r0)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            r9.getClass()     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            goto L9d
        L99:
            int[] r9 = r8.getAppWidgetIds(r4)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
        L9d:
            r2.onUpdate(r3, r8, r9)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            return
        La1:
            java.lang.String r8 = "no canonical name"
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            r9.<init>(r8)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            throw r9     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
        La9:
            r2 = r8
            r3 = r9
        Lab:
            super.onReceive(r3, r10)     // Catch: java.lang.Throwable -> Laf java.util.concurrent.CancellationException -> Lb8
            return
        Laf:
            r0 = move-exception
            r8 = r0
            java.lang.String r9 = "GlanceAppWidget"
            java.lang.String r10 = "Error in Glance App Widget"
            android.util.Log.e(r9, r10, r8)
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag2.f(android.content.Context, android.content.Intent):void");
    }

    public final void g(hc3 hc3Var, Context context) {
        i53.A(hc3Var, null, null, new n93((byte) 22, null, context, this), 3);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onAppWidgetOptionsChanged(Context context, AppWidgetManager appWidgetManager, int i, Bundle bundle) {
        context.getClass();
        appWidgetManager.getClass();
        bundle.getClass();
        e(context, appWidgetManager, i, bundle);
        if (this.c) {
            t8k.e(new yf2(context.getApplicationContext(), i, (byte) 0));
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDeleted(Context context, int[] iArr) {
        if (as4.U(context, new qx5(this, iArr, (byte) 0))) {
            return;
        }
        ez1.E(this, this.a, new sx5(this, context, iArr, null, (byte) 0));
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onDisabled(Context context) {
        context.getClass();
        t8k.e(new zf2(context.getApplicationContext(), (byte) 0));
        super.onDisabled(context);
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Object value;
        context.getClass();
        intent.getClass();
        if (e77.i(intent.getAction(), "android.appwidget.action.APPWIDGET_UPDATE")) {
            n5g n5gVar = (n5g) this.b.a;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, Integer.valueOf(((Number) value).intValue() + 1)));
            if (this.c) {
                ef8 ef8Var = t8k.a;
                t8k.f(t8k.i, new zf2(context.getApplicationContext(), (byte) 15));
            }
        }
        f(context, intent);
    }

    @Override // android.appwidget.AppWidgetProvider
    public final void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        if (as4.U(context, new qx5(this, iArr, (byte) 1))) {
            return;
        }
        ez1.E(this, this.a, new sx5(this, context, iArr, null, (byte) 1));
    }

    public /* synthetic */ ag2(p4 p4Var) {
        this(p4Var, true);
    }
}
