package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import com.cinopsys.movieshows.feature.widget.WidgetUpdateAlarmReceiver;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uch implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ uch(WidgetUpdateAlarmReceiver widgetUpdateAlarmReceiver, Context context, BroadcastReceiver.PendingResult pendingResult) {
        this.q = (byte) 8;
        this.t = context;
        this.u = pendingResult;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v13 java.lang.Object, still in use, count: 2, list:
          (r2v13 java.lang.Object) from 0x0101: PHI (r2 I:??) = (r2v10 java.lang.Object), (r2v13 java.lang.Object) binds: [B:45:0x0100, B:92:0x0101] A[DONT_GENERATE, DONT_INLINE]
          (r2v13 java.lang.Object) from 0x00f5: CHECK_CAST (xn7) (r2v13 java.lang.Object)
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
    @Override // defpackage.et5
    public final java.lang.Object b() {
        /*
            Method dump skipped, instruction units count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uch.b():java.lang.Object");
    }

    public /* synthetic */ uch(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
