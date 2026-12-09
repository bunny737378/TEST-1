package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ts3 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ int y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts3(int i, do7 do7Var, boolean z, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.y = i;
        this.A = do7Var;
        this.x = z;
        this.B = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((ts3) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.B;
        Object obj3 = this.A;
        switch (b) {
            case 0:
                byte b2 = this.z;
                return new ts3((do7) obj3, this.y, (sj5) obj2, b2, ja3Var);
            case 1:
                return new ts3((yld) obj3, (mmd) obj2, this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new ts3(this.y, (do7) obj3, this.x, (e4a) obj2, ja3Var);
            case 3:
                return new ts3(this.x, (bze) obj3, (nx4) obj2, this.y, ja3Var);
            default:
                return new ts3((jwf) obj3, (qxf) obj2, this.y, this.z, ja3Var, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:65:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0149  */
    /* JADX WARN: Code duplicated, block: B:74:0x025e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0263  */
    /* JADX WARN: Code duplicated, block: B:77:0x0267  */
    /* JADX WARN: Code duplicated, block: B:78:0x026c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0276  */
    /* JADX WARN: Code duplicated, block: B:99:0x02bf  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r8v6 java.lang.Object, still in use, count: 2, list:
          (r8v6 java.lang.Object) from 0x02b9: PHI (r8 I:??) = (r8v3 java.lang.Object), (r8v6 java.lang.Object) binds: [B:96:0x02b8, B:174:0x02b9] A[DONT_GENERATE, DONT_INLINE]
          (r8v6 java.lang.Object) from 0x02b1: CHECK_CAST (xn7) (r8v6 java.lang.Object)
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
    public final java.lang.Object x(java.lang.Object r129) {
        /*
            Method dump skipped, instruction units count: 1040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts3.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ts3(do7 do7Var, int i, sj5 sj5Var, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.A = do7Var;
        this.y = i;
        this.B = sj5Var;
        this.z = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ts3(Object obj, Object obj2, int i, int i2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
        this.y = i;
        this.z = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts3(boolean z, bze bzeVar, nx4 nx4Var, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.x = z;
        this.A = bzeVar;
        this.B = nx4Var;
        this.y = i;
    }
}
