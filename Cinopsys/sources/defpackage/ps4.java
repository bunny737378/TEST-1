package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ps4 extends ybd implements ut5 {
    public long A;
    public boolean B;
    public /* synthetic */ ja3 C;
    public Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte u;
    public long[] v;
    public int w;
    public int x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ps4(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.u = b;
        this.E = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.u;
        woi woiVar = woi.a;
        c9e c9eVar = (c9e) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((ps4) v(ja3Var, c9eVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.u;
        Object obj2 = this.E;
        switch (b) {
            case 0:
                ps4 ps4Var = new ps4((qs4) obj2, ja3Var, (byte) 0);
                ps4Var.C = (ja3) obj;
                return ps4Var;
            case 1:
                ps4 ps4Var2 = new ps4((qs4) obj2, ja3Var, (byte) 1);
                ps4Var2.C = (ja3) obj;
                return ps4Var2;
            case 2:
                ps4 ps4Var3 = new ps4((fod) obj2, ja3Var, (byte) 2);
                ps4Var3.C = (ja3) obj;
                return ps4Var3;
            default:
                ps4 ps4Var4 = new ps4((rwi) obj2, ja3Var, (byte) 3);
                ps4Var4.C = (ja3) obj;
                return ps4Var4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0222  */
    /* JADX WARN: Code duplicated, block: B:85:0x0272 A[DONT_INVERT, PHI: r1 r4 r5 r6 r8
      0x0272: PHI (r1v6 c9e) = (r1v4 c9e), (r1v8 c9e) binds: [B:76:0x0220, B:84:0x026d] A[DONT_GENERATE, DONT_INLINE]
      0x0272: PHI (r4v5 long[]) = (r4v3 long[]), (r4v7 long[]) binds: [B:76:0x0220, B:84:0x026d] A[DONT_GENERATE, DONT_INLINE]
      0x0272: PHI (r5v4 int) = (r5v2 int), (r5v6 int) binds: [B:76:0x0220, B:84:0x026d] A[DONT_GENERATE, DONT_INLINE]
      0x0272: PHI (r6v2 int) = (r6v1 int), (r6v4 int) binds: [B:76:0x0220, B:84:0x026d] A[DONT_GENERATE, DONT_INLINE]
      0x0272: PHI (r8v4 qs4) = (r8v2 qs4), (r8v6 qs4) binds: [B:76:0x0220, B:84:0x026d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0274  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x006c -> B:22:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x006e -> B:15:0x007d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0083 -> B:19:0x00a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00f9 -> B:43:0x0139). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00fb -> B:36:0x010c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0112 -> B:40:0x0130). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x018d -> B:64:0x01cd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x018f -> B:57:0x01a0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01a6 -> B:61:0x01c4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0220 -> B:85:0x0272). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0222 -> B:78:0x0234). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x023a -> B:82:0x0268). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps4.x(java.lang.Object):java.lang.Object");
    }
}
