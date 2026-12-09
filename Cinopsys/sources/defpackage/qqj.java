package defpackage;

import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class qqj extends ojg implements vt5 {
    public final /* synthetic */ m1d A;
    public final /* synthetic */ xqj B;
    public final /* synthetic */ m1d C;
    public final /* synthetic */ HashSet D;
    public m1d w;
    public int x;
    public boolean y;
    public /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qqj(m1d m1dVar, xqj xqjVar, m1d m1dVar2, HashSet hashSet, ja3 ja3Var) {
        super(3, ja3Var);
        this.A = m1dVar;
        this.B = xqjVar;
        this.C = m1dVar2;
        this.D = hashSet;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        m1d m1dVar = this.C;
        HashSet hashSet = this.D;
        qqj qqjVar = new qqj(this.A, this.B, m1dVar, hashSet, (ja3) obj3);
        qqjVar.z = (List) obj;
        return qqjVar.x(woi.a);
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1092)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qqj.x(java.lang.Object):java.lang.Object");
    }
}
