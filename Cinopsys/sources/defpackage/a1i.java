package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a1i extends ojg implements gt5 {
    public final /* synthetic */ hai A;
    public final /* synthetic */ f1i B;
    public final /* synthetic */ String C;
    public final /* synthetic */ List D;
    public final /* synthetic */ long E;
    public final /* synthetic */ long F;
    public Iterator w;
    public boolean x;
    public int y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1i(hai haiVar, f1i f1iVar, String str, List list, long j, long j2, ja3 ja3Var) {
        super(1, ja3Var);
        this.A = haiVar;
        this.B = f1iVar;
        this.C = str;
        this.D = list;
        this.E = j;
        this.F = j2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((a1i) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new a1i(this.A, this.B, this.C, this.D, this.E, this.F, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0064  */
    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af A[PHI: r0 r12
      0x00af: PHI (r0v9 boolean) = (r0v7 boolean), (r0v11 boolean) binds: [B:28:0x00ad, B:9:0x0036] A[DONT_GENERATE, DONT_INLINE]
      0x00af: PHI (r12v15 java.lang.Object) = (r12v10 java.lang.Object), (r12v0 java.lang.Object) binds: [B:28:0x00ad, B:9:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108  */
    /* JADX WARN: Code duplicated, block: B:55:0x010b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:0x012a  */
    /* JADX WARN: Code duplicated, block: B:61:0x012e  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x007d A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v12 java.lang.Object, still in use, count: 2, list:
          (r1v12 java.lang.Object) from 0x0101: PHI (r1 I:??) = (r1v9 java.lang.Object), (r1v12 java.lang.Object) binds: [B:49:0x0100, B:71:0x0101] A[DONT_GENERATE, DONT_INLINE]
          (r1v12 java.lang.Object) from 0x00f9: CHECK_CAST (zwh) (r1v12 java.lang.Object)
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
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a1i.x(java.lang.Object):java.lang.Object");
    }
}
