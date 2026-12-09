package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class n54 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte w;
    public int x;
    public byte y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n54(zd9 zd9Var, o54 o54Var, y9h y9hVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.C = zd9Var;
        this.D = o54Var;
        this.E = y9hVar;
        this.x = i;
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
        return ((n54) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.E;
        Object obj3 = this.D;
        switch (b) {
            case 0:
                n54 n54Var = new n54((zd9) this.C, (o54) obj3, (y9h) obj2, this.x, ja3Var);
                n54Var.B = obj;
                return n54Var;
            case 1:
                return new n54((ArrayList) this.C, (w73) obj3, (zm5) obj2, ja3Var);
            case 2:
                n54 n54Var2 = new n54((ep8) obj3, this.x, (String) obj2, ja3Var, (byte) 2);
                n54Var2.B = obj;
                return n54Var2;
            case 3:
                n54 n54Var3 = new n54((ep8) obj3, this.x, (String) obj2, ja3Var, (byte) 3);
                n54Var3.B = obj;
                return n54Var3;
            default:
                return new n54((xtd) obj3, (jtd) obj2, this.x, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0486 A[PHI: r6 r8 r10
      0x0486: PHI (r6v9 ??) = (r6v38 ??), (r6v39 ??), (r6v40 ??), (r6v41 ??), (r6v10 ??), (r6v42 ??) binds: [B:156:0x04d7, B:151:0x04bc, B:153:0x04d2, B:147:0x04a8, B:140:0x0476, B:131:0x043e] A[DONT_GENERATE, DONT_INLINE]
      0x0486: PHI (r8v4 ??) = (r8v45 ??), (r8v46 ??), (r8v47 ??), (r8v48 ??), (r8v49 ??), (r8v50 ??) binds: [B:156:0x04d7, B:151:0x04bc, B:153:0x04d2, B:147:0x04a8, B:140:0x0476, B:131:0x043e] A[DONT_GENERATE, DONT_INLINE]
      0x0486: PHI (r10v4 ??) = (r10v38 ??), (r10v39 ??), (r10v40 ??), (r10v41 ??), (r10v42 ??), (r10v43 ??) binds: [B:156:0x04d7, B:151:0x04bc, B:153:0x04d2, B:147:0x04a8, B:140:0x0476, B:131:0x043e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:143:0x048c  */
    /* JADX WARN: Code duplicated, block: B:146:0x04a6 A[Catch: Exception -> 0x04d6, CancellationException -> 0x04eb, PHI: r0 r2 r6 r8 r10
      0x04a6: PHI (r0v26 java.lang.Object) = (r0v32 java.lang.Object), (r0v39 java.lang.Object) binds: [B:145:0x04a4, B:139:0x0473] A[DONT_GENERATE, DONT_INLINE]
      0x04a6: PHI (r2v10 int) = (r2v11 int), (r2v12 int) binds: [B:145:0x04a4, B:139:0x0473] A[DONT_GENERATE, DONT_INLINE]
      0x04a6: PHI (r6v8 ??) = (r6v43 ??), (r6v44 ??) binds: [B:145:0x04a4, B:139:0x0473] A[DONT_GENERATE, DONT_INLINE]
      0x04a6: PHI (r8v3 ??) = (r8v51 ??), (r8v52 ??) binds: [B:145:0x04a4, B:139:0x0473] A[DONT_GENERATE, DONT_INLINE]
      0x04a6: PHI (r10v3 ??) = (r10v44 ??), (r10v45 ??) binds: [B:145:0x04a4, B:139:0x0473] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {CancellationException -> 0x04eb, Exception -> 0x04d6, blocks: (B:131:0x043e, B:144:0x0496, B:146:0x04a6, B:148:0x04aa, B:150:0x04ba, B:152:0x04be, B:135:0x0459, B:138:0x0470), top: B:182:0x0425 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x04aa A[Catch: Exception -> 0x04d6, CancellationException -> 0x04eb, TryCatch #4 {CancellationException -> 0x04eb, Exception -> 0x04d6, blocks: (B:131:0x043e, B:144:0x0496, B:146:0x04a6, B:148:0x04aa, B:150:0x04ba, B:152:0x04be, B:135:0x0459, B:138:0x0470), top: B:182:0x0425 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x04ba A[Catch: Exception -> 0x04d6, CancellationException -> 0x04eb, PHI: r0 r2 r6 r8 r10
      0x04ba: PHI (r0v22 java.lang.Object) = (r0v28 java.lang.Object), (r0v43 java.lang.Object) binds: [B:149:0x04b8, B:136:0x045c] A[DONT_GENERATE, DONT_INLINE]
      0x04ba: PHI (r2v9 int) = (r2v10 int), (r2v13 int) binds: [B:149:0x04b8, B:136:0x045c] A[DONT_GENERATE, DONT_INLINE]
      0x04ba: PHI (r6v7 ??) = (r6v45 ??), (r6v46 ??) binds: [B:149:0x04b8, B:136:0x045c] A[DONT_GENERATE, DONT_INLINE]
      0x04ba: PHI (r8v2 ??) = (r8v53 ??), (r8v54 ??) binds: [B:149:0x04b8, B:136:0x045c] A[DONT_GENERATE, DONT_INLINE]
      0x04ba: PHI (r10v2 ??) = (r10v46 ??), (r10v47 ??) binds: [B:149:0x04b8, B:136:0x045c] A[DONT_GENERATE, DONT_INLINE], TryCatch #4 {CancellationException -> 0x04eb, Exception -> 0x04d6, blocks: (B:131:0x043e, B:144:0x0496, B:146:0x04a6, B:148:0x04aa, B:150:0x04ba, B:152:0x04be, B:135:0x0459, B:138:0x0470), top: B:182:0x0425 }] */
    /* JADX WARN: Code duplicated, block: B:152:0x04be A[Catch: Exception -> 0x04d6, CancellationException -> 0x04eb, TRY_LEAVE, TryCatch #4 {CancellationException -> 0x04eb, Exception -> 0x04d6, blocks: (B:131:0x043e, B:144:0x0496, B:146:0x04a6, B:148:0x04aa, B:150:0x04ba, B:152:0x04be, B:135:0x0459, B:138:0x0470), top: B:182:0x0425 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x057c A[LOOP:12: B:172:0x0576->B:174:0x057c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:177:0x059a  */
    /* JADX WARN: Code duplicated, block: B:225:0x05ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0598 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Object, w73] */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object, w73] */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object, java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [zm5] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, zm5] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v49 */
    /* JADX WARN: Type inference failed for: r8v50 */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v52 */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v54 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x04a8 -> B:141:0x0486). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:151:0x04bc -> B:141:0x0486). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:153:0x04d2 -> B:141:0x0486). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:156:0x04d7 -> B:141:0x0486). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r38) {
        /*
            Method dump skipped, instruction units count: 1474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n54.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n54(ep8 ep8Var, int i, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.D = ep8Var;
        this.x = i;
        this.E = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n54(xtd xtdVar, jtd jtdVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 4;
        this.D = xtdVar;
        this.E = jtdVar;
        this.x = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n54(ArrayList arrayList, w73 w73Var, zm5 zm5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.C = arrayList;
        this.D = w73Var;
        this.E = zm5Var;
    }
}
