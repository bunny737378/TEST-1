package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class w75 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public Object C;
    public Object D;
    public Object E;
    public Object F;
    public Object G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ byte w;
    public Object x;
    public byte y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w75(rc0 rc0Var, p0d p0dVar, n1d n1dVar, n5g n5gVar, Context context, c5d c5dVar, rbh rbhVar, pbh pbhVar, hc3 hc3Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.z = rc0Var;
        this.A = p0dVar;
        this.B = n1dVar;
        this.C = n5gVar;
        this.D = context;
        this.E = c5dVar;
        this.F = rbhVar;
        this.G = pbhVar;
        this.H = hc3Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((w75) v((ja3) obj2, (j75) obj)).x(woiVar);
            case 1:
                return ((w75) v((ja3) obj2, (ea0) obj)).x(woiVar);
            case 2:
                return ((w75) v((ja3) obj2, (j0d) obj)).x(woiVar);
            case 3:
                return ((w75) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((w75) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.H;
        switch (b) {
            case 0:
                w75 w75Var = new w75((x75) obj2, ja3Var);
                w75Var.x = obj;
                return w75Var;
            case 1:
                w75 w75Var2 = new w75((dp9) this.C, (tn9) this.D, (ip9) this.E, (String) this.F, (wv0) this.G, (String) obj2, ja3Var);
                w75Var2.B = obj;
                return w75Var2;
            case 2:
                w75 w75Var3 = new w75((rc0) this.z, (p0d) this.A, (n1d) this.B, (n5g) this.C, (Context) this.D, (c5d) this.E, (rbh) this.F, (pbh) this.G, (hc3) obj2, ja3Var);
                w75Var3.x = obj;
                return w75Var3;
            case 3:
                return new w75((q8e) this.E, (lpf) this.F, (ih0) this.G, this.x, (String) obj2, ja3Var, (byte) 3);
            default:
                return new w75((q8e) this.E, (lpf) this.F, (ih0) this.G, this.x, (String) obj2, ja3Var, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x043c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0471  */
    /* JADX WARN: Code duplicated, block: B:139:0x047c  */
    /* JADX WARN: Code duplicated, block: B:142:0x0488  */
    /* JADX WARN: Code duplicated, block: B:143:0x048d  */
    /* JADX WARN: Code duplicated, block: B:148:0x0498  */
    /* JADX WARN: Code duplicated, block: B:150:0x049c  */
    /* JADX WARN: Code duplicated, block: B:151:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:156:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:158:0x0520  */
    /* JADX WARN: Code duplicated, block: B:159:0x052b  */
    /* JADX WARN: Code duplicated, block: B:162:0x0537  */
    /* JADX WARN: Code duplicated, block: B:163:0x053c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0547  */
    /* JADX WARN: Code duplicated, block: B:170:0x054b  */
    /* JADX WARN: Code duplicated, block: B:171:0x055a  */
    /* JADX WARN: Code duplicated, block: B:176:0x059e  */
    /* JADX WARN: Code duplicated, block: B:178:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:179:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:184:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:186:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:187:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:192:0x0604  */
    /* JADX WARN: Code duplicated, block: B:194:0x060e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0620  */
    /* JADX WARN: Code duplicated, block: B:203:0x065e  */
    /* JADX WARN: Code duplicated, block: B:210:0x0685 A[LOOP:7: B:209:0x0683->B:210:0x0685, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:213:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:220:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:222:0x06da  */
    /* JADX WARN: Code duplicated, block: B:228:0x06f4  */
    /* JADX WARN: Code duplicated, block: B:249:0x0623 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x05fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x06dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x02b8  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a1, code lost:
    
        if (r13.a(r16, r0, r12, r46) == r8) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x070e, code lost:
    
        if (r7.f(r2, r0, r46) == r8) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x013c, code lost:
    
        if (r13.a(r16, r0, r12, r46) == r8) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01ca, code lost:
    
        if (r1 == r8) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v43, types: [p8e] */
    /* JADX WARN: Type inference failed for: r2v47, types: [p8e] */
    /* JADX WARN: Type inference failed for: r2v53, types: [p8e] */
    /* JADX WARN: Type inference failed for: r2v57, types: [p8e] */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r47) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w75.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w75(x75 x75Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.H = x75Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w75(dp9 dp9Var, tn9 tn9Var, ip9 ip9Var, String str, wv0 wv0Var, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.C = dp9Var;
        this.D = tn9Var;
        this.E = ip9Var;
        this.F = str;
        this.G = wv0Var;
        this.H = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w75(q8e q8eVar, lpf lpfVar, ih0 ih0Var, Object obj, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.E = q8eVar;
        this.F = lpfVar;
        this.G = ih0Var;
        this.x = obj;
        this.H = str;
    }
}
