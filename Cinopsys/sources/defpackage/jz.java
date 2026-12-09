package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jz extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ long y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jz(byte b, long j, ja3 ja3Var, Object obj) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.y = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((jz) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                ((jz) v((ja3) obj2, (usb) obj)).x(woiVar);
                return jc3.q;
            case 2:
                return ((jz) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((jz) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((jz) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((jz) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((jz) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new jz((byte) 0, this.y, ja3Var, (kz) this.z);
            case 1:
                jz jzVar = new jz(this.y, ja3Var);
                jzVar.z = obj;
                return jzVar;
            case 2:
                return new jz((byte) 2, this.y, ja3Var, (qz8) this.z);
            case 3:
                return new jz((byte) 3, this.y, ja3Var, (qza) this.z);
            case 4:
                return new jz((byte) 4, this.y, ja3Var, (eu0) this.z);
            case 5:
                return new jz((byte) 5, this.y, ja3Var, (j2h) this.z);
            default:
                return new jz((byte) 6, this.y, ja3Var, (fui) this.z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0214  */
    /* JADX WARN: Code duplicated, block: B:62:0x0219  */
    /* JADX WARN: Code duplicated, block: B:65:0x0251  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v11 java.lang.Object, still in use, count: 2, list:
          (r6v11 java.lang.Object) from 0x0210: PHI (r6 I:??) = (r6v8 java.lang.Object), (r6v11 java.lang.Object) binds: [B:58:0x020f, B:136:0x0210] A[DONT_GENERATE, DONT_INLINE]
          (r6v11 java.lang.Object) from 0x0206: CHECK_CAST (qti) (r6v11 java.lang.Object)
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
    public final java.lang.Object x(java.lang.Object r99) {
        /*
            Method dump skipped, instruction units count: 1198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jz.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz(long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.y = j;
    }
}
