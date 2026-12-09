package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kk6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ rk6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kk6(rk6 rk6Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = rk6Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((kk6) v(ja3Var, hc3Var)).x(woiVar);
            case 1:
                return ((kk6) v(ja3Var, hc3Var)).x(woiVar);
            case 2:
                return ((kk6) v(ja3Var, hc3Var)).x(woiVar);
            case 3:
                ((kk6) v(ja3Var, hc3Var)).x(woiVar);
                return jc3Var;
            case 4:
                ((kk6) v(ja3Var, hc3Var)).x(woiVar);
                return jc3Var;
            case 5:
                return ((kk6) v(ja3Var, hc3Var)).x(woiVar);
            case 6:
                ((kk6) v(ja3Var, hc3Var)).x(woiVar);
                return jc3Var;
            case 7:
                ((kk6) v(ja3Var, hc3Var)).x(woiVar);
                return jc3Var;
            case 8:
                return ((kk6) v(ja3Var, hc3Var)).x(woiVar);
            case 9:
                return ((kk6) v(ja3Var, hc3Var)).x(woiVar);
            case 10:
                return ((kk6) v(ja3Var, hc3Var)).x(woiVar);
            case 11:
                ((kk6) v(ja3Var, hc3Var)).x(woiVar);
                return jc3Var;
            default:
                ((kk6) v(ja3Var, hc3Var)).x(woiVar);
                return jc3Var;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rk6 rk6Var = this.y;
        switch (b) {
            case 0:
                return new kk6(rk6Var, ja3Var, (byte) 0);
            case 1:
                return new kk6(rk6Var, ja3Var, (byte) 1);
            case 2:
                return new kk6(rk6Var, ja3Var, (byte) 2);
            case 3:
                return new kk6(rk6Var, ja3Var, (byte) 3);
            case 4:
                return new kk6(rk6Var, ja3Var, (byte) 4);
            case 5:
                return new kk6(rk6Var, ja3Var, (byte) 5);
            case 6:
                return new kk6(rk6Var, ja3Var, (byte) 6);
            case 7:
                return new kk6(rk6Var, ja3Var, (byte) 7);
            case 8:
                return new kk6(rk6Var, ja3Var, (byte) 8);
            case 9:
                return new kk6(rk6Var, ja3Var, (byte) 9);
            case 10:
                return new kk6(rk6Var, ja3Var, (byte) 10);
            case 11:
                return new kk6(rk6Var, ja3Var, (byte) 11);
            default:
                return new kk6(rk6Var, ja3Var, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02af  */
    /* JADX WARN: Code duplicated, block: B:131:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:132:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:142:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:150:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:156:0x0315  */
    /* JADX WARN: Code duplicated, block: B:160:0x033e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0355  */
    /* JADX WARN: Code duplicated, block: B:170:0x0365  */
    /* JADX WARN: Code duplicated, block: B:176:0x037c  */
    /* JADX WARN: Code duplicated, block: B:192:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0310 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0350 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0377 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v22 java.lang.Object, still in use, count: 2, list:
          (r6v22 java.lang.Object) from 0x02a9: PHI (r6 I:??) = (r6v2 java.lang.Object), (r6v22 java.lang.Object) binds: [B:125:0x02a8, B:190:0x02a9] A[DONT_GENERATE, DONT_INLINE]
          (r6v22 java.lang.Object) from 0x029b: CHECK_CAST (na4) (r6v22 java.lang.Object)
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
    public final java.lang.Object x(java.lang.Object r90) {
        /*
            Method dump skipped, instruction units count: 1122
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk6.x(java.lang.Object):java.lang.Object");
    }
}
