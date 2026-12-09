package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class az6 extends ojg implements ut5 {
    public byte A;
    public /* synthetic */ Object B;
    public boolean C;
    public final /* synthetic */ boolean D;
    public Object E;
    public Object F;
    public Object G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ byte w = 0;
    public List x;
    public ArrayList y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az6(boolean z, v2j v2jVar, boolean z2, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = z;
        this.H = v2jVar;
        this.D = z2;
    }

    public static final boolean A(ArrayList arrayList, skg skgVar) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                dhc dhcVar = (dhc) obj;
                if (dhcVar.a == skgVar && !dhcVar.b) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0317  */
    /* JADX WARN: Code duplicated, block: B:45:0x0113 A[Catch: Exception -> 0x02ff, CancellationException -> 0x032b, PHI: r3 r13
      0x0113: PHI (r3v7 java.util.List) = (r3v5 java.util.List), (r3v9 java.util.List) binds: [B:44:0x0111, B:34:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x0113: PHI (r13v8 boolean) = (r13v6 boolean), (r13v10 boolean) binds: [B:44:0x0111, B:34:0x00a7] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x02ff, blocks: (B:83:0x02e1, B:67:0x0216, B:70:0x021f, B:58:0x01e3, B:63:0x01f3, B:65:0x01f7, B:25:0x0087, B:53:0x01be, B:55:0x01c4, B:47:0x014b, B:49:0x0151, B:51:0x0194, B:45:0x0113, B:38:0x00b3, B:43:0x00d7, B:41:0x00c3), top: B:107:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x014b A[Catch: Exception -> 0x02ff, CancellationException -> 0x032b, PHI: r3 r4 r13
      0x014b: PHI (r3v10 java.util.List) = (r3v7 java.util.List), (r3v12 java.util.List) binds: [B:46:0x0149, B:29:0x0096] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r4v3 java.lang.Object) = (r4v2 java.lang.Object), (r4v10 java.lang.Object) binds: [B:46:0x0149, B:29:0x0096] A[DONT_GENERATE, DONT_INLINE]
      0x014b: PHI (r13v11 boolean) = (r13v8 boolean), (r13v13 boolean) binds: [B:46:0x0149, B:29:0x0096] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x02ff, blocks: (B:83:0x02e1, B:67:0x0216, B:70:0x021f, B:58:0x01e3, B:63:0x01f3, B:65:0x01f7, B:25:0x0087, B:53:0x01be, B:55:0x01c4, B:47:0x014b, B:49:0x0151, B:51:0x0194, B:45:0x0113, B:38:0x00b3, B:43:0x00d7, B:41:0x00c3), top: B:107:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0151 A[Catch: Exception -> 0x02ff, CancellationException -> 0x032b, TryCatch #0 {Exception -> 0x02ff, blocks: (B:83:0x02e1, B:67:0x0216, B:70:0x021f, B:58:0x01e3, B:63:0x01f3, B:65:0x01f7, B:25:0x0087, B:53:0x01be, B:55:0x01c4, B:47:0x014b, B:49:0x0151, B:51:0x0194, B:45:0x0113, B:38:0x00b3, B:43:0x00d7, B:41:0x00c3), top: B:107:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0194 A[Catch: Exception -> 0x02ff, CancellationException -> 0x032b, TryCatch #0 {Exception -> 0x02ff, blocks: (B:83:0x02e1, B:67:0x0216, B:70:0x021f, B:58:0x01e3, B:63:0x01f3, B:65:0x01f7, B:25:0x0087, B:53:0x01be, B:55:0x01c4, B:47:0x014b, B:49:0x0151, B:51:0x0194, B:45:0x0113, B:38:0x00b3, B:43:0x00d7, B:41:0x00c3), top: B:107:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01be A[Catch: Exception -> 0x02ff, CancellationException -> 0x032b, PHI: r1 r3 r13
      0x01be: PHI (r1v9 java.lang.Object) = (r1v8 java.lang.Object), (r1v13 java.lang.Object) binds: [B:52:0x01bc, B:26:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r3v13 java.util.List) = (r3v10 java.util.List), (r3v14 java.util.List) binds: [B:52:0x01bc, B:26:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r13v14 boolean) = (r13v11 boolean), (r13v15 boolean) binds: [B:52:0x01bc, B:26:0x008a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x02ff, blocks: (B:83:0x02e1, B:67:0x0216, B:70:0x021f, B:58:0x01e3, B:63:0x01f3, B:65:0x01f7, B:25:0x0087, B:53:0x01be, B:55:0x01c4, B:47:0x014b, B:49:0x0151, B:51:0x0194, B:45:0x0113, B:38:0x00b3, B:43:0x00d7, B:41:0x00c3), top: B:107:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01c4 A[Catch: Exception -> 0x02ff, CancellationException -> 0x032b, TryCatch #0 {Exception -> 0x02ff, blocks: (B:83:0x02e1, B:67:0x0216, B:70:0x021f, B:58:0x01e3, B:63:0x01f3, B:65:0x01f7, B:25:0x0087, B:53:0x01be, B:55:0x01c4, B:47:0x014b, B:49:0x0151, B:51:0x0194, B:45:0x0113, B:38:0x00b3, B:43:0x00d7, B:41:0x00c3), top: B:107:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f1 A[PHI: r1 r3 r13
      0x01f1: PHI (r1v15 gng) = (r1v10 gng), (r1v19 gng) binds: [B:54:0x01c2, B:60:0x01ec] A[DONT_GENERATE, DONT_INLINE]
      0x01f1: PHI (r3v16 java.util.List) = (r3v13 java.util.List), (r3v17 java.util.List) binds: [B:54:0x01c2, B:60:0x01ec] A[DONT_GENERATE, DONT_INLINE]
      0x01f1: PHI (r13v17 boolean) = (r13v14 boolean), (r13v18 boolean) binds: [B:54:0x01c2, B:60:0x01ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x01f7 A[Catch: Exception -> 0x02ff, CancellationException -> 0x032b, TryCatch #0 {Exception -> 0x02ff, blocks: (B:83:0x02e1, B:67:0x0216, B:70:0x021f, B:58:0x01e3, B:63:0x01f3, B:65:0x01f7, B:25:0x0087, B:53:0x01be, B:55:0x01c4, B:47:0x014b, B:49:0x0151, B:51:0x0194, B:45:0x0113, B:38:0x00b3, B:43:0x00d7, B:41:0x00c3), top: B:107:0x0018 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x021e A[PHI: r1 r3 r4 r13
      0x021e: PHI (r1v23 boolean) = (r1v14 boolean), (r1v24 boolean) binds: [B:64:0x01f5, B:68:0x021c] A[DONT_GENERATE, DONT_INLINE]
      0x021e: PHI (r3v23 java.util.List) = (r3v15 java.util.List), (r3v24 java.util.List) binds: [B:64:0x01f5, B:68:0x021c] A[DONT_GENERATE, DONT_INLINE]
      0x021e: PHI (r4v27 gng) = (r4v15 gng), (r4v28 gng) binds: [B:64:0x01f5, B:68:0x021c] A[DONT_GENERATE, DONT_INLINE]
      0x021e: PHI (r13v20 boolean) = (r13v16 boolean), (r13v21 boolean) binds: [B:64:0x01f5, B:68:0x021c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0240  */
    /* JADX WARN: Code duplicated, block: B:75:0x024a A[Catch: Exception -> 0x02fd, CancellationException -> 0x032b, TryCatch #2 {Exception -> 0x02fd, blocks: (B:73:0x0242, B:75:0x024a, B:78:0x0266, B:19:0x0069), top: B:110:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0265 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x0266 A[Catch: Exception -> 0x02fd, CancellationException -> 0x032b, TRY_LEAVE, TryCatch #2 {Exception -> 0x02fd, blocks: (B:73:0x0242, B:75:0x024a, B:78:0x0266, B:19:0x0069), top: B:110:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:86:0x02e8  */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0214, code lost:
    
        if (r10 != r12) goto L67;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x0151, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [hc3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object z(java.lang.Object r27) {
        /*
            Method dump skipped, instruction units count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az6.z(java.lang.Object):java.lang.Object");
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
        }
        return ((az6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                az6 az6Var = new az6((fz6) this.H, this.D, ja3Var);
                az6Var.B = obj;
                return az6Var;
            default:
                az6 az6Var2 = new az6(this.C, (v2j) this.H, this.D, ja3Var);
                az6Var2.B = obj;
                return az6Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00c5 A[Catch: Exception -> 0x026c, CancellationException -> 0x0278, PHI: r3 r10
      0x00c5: PHI (r3v9 boolean) = (r3v7 boolean), (r3v10 boolean) binds: [B:36:0x00c3, B:22:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x00c5: PHI (r10v4 java.lang.Object) = (r10v2 java.lang.Object), (r10v6 java.lang.Object) binds: [B:36:0x00c3, B:22:0x0077] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x0278, Exception -> 0x026c, blocks: (B:7:0x0024, B:10:0x0035, B:69:0x01f0, B:71:0x01f6, B:74:0x021b, B:76:0x021f, B:81:0x0246, B:83:0x024d, B:13:0x004a, B:16:0x0064, B:59:0x018a, B:61:0x0190, B:64:0x01c0, B:65:0x01cf, B:67:0x01d5, B:68:0x01e3, B:19:0x006d, B:41:0x00e7, B:44:0x00f6, B:45:0x00ff, B:47:0x0105, B:48:0x012e, B:49:0x0137, B:51:0x013d, B:53:0x0165, B:55:0x0173, B:56:0x0177, B:58:0x017d, B:22:0x0077, B:37:0x00c5, B:39:0x00cd, B:23:0x007d, B:31:0x00a3, B:33:0x00ab, B:35:0x00af, B:26:0x0086, B:28:0x008a, B:29:0x0095), top: B:94:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd A[Catch: Exception -> 0x026c, CancellationException -> 0x0278, TryCatch #2 {CancellationException -> 0x0278, Exception -> 0x026c, blocks: (B:7:0x0024, B:10:0x0035, B:69:0x01f0, B:71:0x01f6, B:74:0x021b, B:76:0x021f, B:81:0x0246, B:83:0x024d, B:13:0x004a, B:16:0x0064, B:59:0x018a, B:61:0x0190, B:64:0x01c0, B:65:0x01cf, B:67:0x01d5, B:68:0x01e3, B:19:0x006d, B:41:0x00e7, B:44:0x00f6, B:45:0x00ff, B:47:0x0105, B:48:0x012e, B:49:0x0137, B:51:0x013d, B:53:0x0165, B:55:0x0173, B:56:0x0177, B:58:0x017d, B:22:0x0077, B:37:0x00c5, B:39:0x00cd, B:23:0x007d, B:31:0x00a3, B:33:0x00ab, B:35:0x00af, B:26:0x0086, B:28:0x008a, B:29:0x0095), top: B:94:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:71:0x01f6 A[Catch: Exception -> 0x026c, CancellationException -> 0x0278, TryCatch #2 {CancellationException -> 0x0278, Exception -> 0x026c, blocks: (B:7:0x0024, B:10:0x0035, B:69:0x01f0, B:71:0x01f6, B:74:0x021b, B:76:0x021f, B:81:0x0246, B:83:0x024d, B:13:0x004a, B:16:0x0064, B:59:0x018a, B:61:0x0190, B:64:0x01c0, B:65:0x01cf, B:67:0x01d5, B:68:0x01e3, B:19:0x006d, B:41:0x00e7, B:44:0x00f6, B:45:0x00ff, B:47:0x0105, B:48:0x012e, B:49:0x0137, B:51:0x013d, B:53:0x0165, B:55:0x0173, B:56:0x0177, B:58:0x017d, B:22:0x0077, B:37:0x00c5, B:39:0x00cd, B:23:0x007d, B:31:0x00a3, B:33:0x00ab, B:35:0x00af, B:26:0x0086, B:28:0x008a, B:29:0x0095), top: B:94:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0216  */
    /* JADX WARN: Code duplicated, block: B:76:0x021f A[Catch: Exception -> 0x026c, CancellationException -> 0x0278, TryCatch #2 {CancellationException -> 0x0278, Exception -> 0x026c, blocks: (B:7:0x0024, B:10:0x0035, B:69:0x01f0, B:71:0x01f6, B:74:0x021b, B:76:0x021f, B:81:0x0246, B:83:0x024d, B:13:0x004a, B:16:0x0064, B:59:0x018a, B:61:0x0190, B:64:0x01c0, B:65:0x01cf, B:67:0x01d5, B:68:0x01e3, B:19:0x006d, B:41:0x00e7, B:44:0x00f6, B:45:0x00ff, B:47:0x0105, B:48:0x012e, B:49:0x0137, B:51:0x013d, B:53:0x0165, B:55:0x0173, B:56:0x0177, B:58:0x017d, B:22:0x0077, B:37:0x00c5, B:39:0x00cd, B:23:0x007d, B:31:0x00a3, B:33:0x00ab, B:35:0x00af, B:26:0x0086, B:28:0x008a, B:29:0x0095), top: B:94:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0239  */
    /* JADX WARN: Code duplicated, block: B:82:0x024b A[DONT_INVERT, PHI: r3
      0x024b: PHI (r3v17 boolean) = (r3v9 boolean), (r3v11 boolean), (r3v24 boolean) binds: [B:38:0x00cb, B:57:0x017b, B:81:0x0246] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x024d A[Catch: Exception -> 0x026c, CancellationException -> 0x0278, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0278, Exception -> 0x026c, blocks: (B:7:0x0024, B:10:0x0035, B:69:0x01f0, B:71:0x01f6, B:74:0x021b, B:76:0x021f, B:81:0x0246, B:83:0x024d, B:13:0x004a, B:16:0x0064, B:59:0x018a, B:61:0x0190, B:64:0x01c0, B:65:0x01cf, B:67:0x01d5, B:68:0x01e3, B:19:0x006d, B:41:0x00e7, B:44:0x00f6, B:45:0x00ff, B:47:0x0105, B:48:0x012e, B:49:0x0137, B:51:0x013d, B:53:0x0165, B:55:0x0173, B:56:0x0177, B:58:0x017d, B:22:0x0077, B:37:0x00c5, B:39:0x00cd, B:23:0x007d, B:31:0x00a3, B:33:0x00ab, B:35:0x00af, B:26:0x0086, B:28:0x008a, B:29:0x0095), top: B:94:0x001a }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x0239 -> B:79:0x023c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0242 -> B:69:0x01f0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.az6.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public az6(fz6 fz6Var, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.H = fz6Var;
        this.D = z;
    }
}
