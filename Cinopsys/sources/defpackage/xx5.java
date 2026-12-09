package defpackage;

import android.widget.RemoteViews;
import android.widget.RemoteViewsService;
import androidx.glance.appwidget.GlanceRemoteViewsService;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class xx5 implements RemoteViewsService.RemoteViewsFactory {
    public final GlanceRemoteViewsService a;
    public final int b;
    public final int c;
    public final String d;

    public xx5(GlanceRemoteViewsService glanceRemoteViewsService, int i, int i2, String str) {
        this.a = glanceRemoteViewsService;
        this.b = i;
        this.c = i2;
        this.d = str;
    }

    public final d3d a() {
        d3d d3dVar;
        qb7 qb7Var = GlanceRemoteViewsService.q;
        int i = this.b;
        int i2 = this.c;
        String str = this.d;
        qb7 qb7Var2 = GlanceRemoteViewsService.q;
        synchronized (qb7Var2) {
            d3dVar = (d3d) qb7Var2.a.get(qb7.b(i, i2, str));
            if (d3dVar == null) {
                d3dVar = d3d.e;
            }
        }
        return d3dVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        if (r14 != r11) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.hc0 r13, defpackage.la3 r14) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
        /*
            r12 = this;
            boolean r0 = r14 instanceof defpackage.wx5
            if (r0 == 0) goto L14
            r0 = r14
            wx5 r0 = (defpackage.wx5) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.x = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            wx5 r0 = new wx5
            r0.<init>(r12, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.v
            int r0 = r6.x
            woi r7 = defpackage.woi.a
            int r8 = r12.b
            r9 = 3
            r1 = 1
            r10 = 0
            jc3 r11 = defpackage.jc3.q
            if (r0 == 0) goto L45
            if (r0 == r1) goto L41
            r12 = 2
            if (r0 == r12) goto L3a
            if (r0 != r9) goto L34
            defpackage.d26.N(r14)
            return r7
        L34:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r12)
            return r10
        L3a:
            defpackage.d26.N(r14)
            r10 = r14
            u97 r10 = (defpackage.u97) r10
            goto L91
        L41:
            defpackage.d26.N(r14)
            goto L86
        L45:
            defpackage.d26.N(r14)
            androidx.glance.appwidget.GlanceRemoteViewsService r2 = r12.a
            android.appwidget.AppWidgetManager r12 = android.appwidget.AppWidgetManager.getInstance(r2)
            android.appwidget.AppWidgetProviderInfo r12 = r12.getAppWidgetInfo(r8)
            if (r12 == 0) goto L72
            android.content.ComponentName r12 = r12.provider
            if (r12 == 0) goto L72
            java.lang.String r12 = r12.getClassName()
            if (r12 == 0) goto L72
            java.lang.Class r12 = java.lang.Class.forName(r12)
            java.lang.reflect.Constructor r12 = r12.getDeclaredConstructor(r10)
            java.lang.Object r12 = r12.newInstance(r10)
            r12.getClass()
            ag2 r12 = (defpackage.ag2) r12
            p4 r12 = r12.b
            goto L73
        L72:
            r12 = r10
        L73:
            if (r12 == 0) goto L8c
            lx5 r5 = new lx5
            r14 = 4
            r5.<init>(r14, r10, r1)
            r6.x = r1
            r4 = 0
            r1 = r12
            r3 = r13
            java.lang.Object r14 = r1.i(r2, r3, r4, r5, r6)
            if (r14 == r11) goto L9b
        L86:
            u97 r14 = (defpackage.u97) r14
            if (r14 == 0) goto L8c
            r10 = r14
            goto L91
        L8c:
            okb r12 = androidx.glance.appwidget.UnmanagedSessionReceiver.a
            defpackage.okb.n(r8)
        L91:
            if (r10 == 0) goto L9c
            r6.x = r9
            java.lang.Object r12 = r10.v(r6)
            if (r12 != r11) goto L9c
        L9b:
            return r11
        L9c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xx5.b(hc0, la3):java.lang.Object");
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getCount() {
        return a().a.length;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final long getItemId(int i) {
        try {
            return a().a[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            return -1L;
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final RemoteViews getLoadingView() {
        return null;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final RemoteViews getViewAt(int i) {
        try {
            return a().b[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            return new RemoteViews(this.a.getPackageName(), R.layout.glance_invalid_list_item);
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final int getViewTypeCount() {
        return a().d;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final boolean hasStableIds() {
        return a().c;
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDataSetChanged() {
        bn1.X(new k6((Object) this, (ja3) null, (byte) 29));
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onDestroy() {
        qb7 qb7Var = GlanceRemoteViewsService.q;
        int i = this.b;
        int i2 = this.c;
        String str = this.d;
        qb7 qb7Var2 = GlanceRemoteViewsService.q;
        synchronized (qb7Var2) {
            qb7Var2.a.remove(qb7.b(i, i2, str));
        }
    }

    @Override // android.widget.RemoteViewsService.RemoteViewsFactory
    public final void onCreate() {
    }
}
