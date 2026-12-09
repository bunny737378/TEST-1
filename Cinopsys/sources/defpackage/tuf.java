package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tuf extends ybd implements ut5 {
    public float A;
    public float B;
    public int C;
    public long D;
    public byte E;
    public /* synthetic */ Object F;
    public final /* synthetic */ hqc G;
    public final /* synthetic */ w1 H;
    public final /* synthetic */ hc3 I;
    public final /* synthetic */ e4a J;
    public final /* synthetic */ e4a K;
    public Object u;
    public Object v;
    public jmb w;
    public c3a x;
    public c3a y;
    public sg4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tuf(hqc hqcVar, w1 w1Var, hc3 hc3Var, e4a e4aVar, e4a e4aVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.G = hqcVar;
        this.H = w1Var;
        this.I = hc3Var;
        this.J = e4aVar;
        this.K = e4aVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((tuf) v((ja3) obj2, (ujg) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        tuf tufVar = new tuf(this.G, this.H, this.I, this.J, this.K, ja3Var);
        tufVar.F = obj;
        return tufVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0250  */
    /* JADX WARN: Code duplicated, block: B:102:0x0254  */
    /* JADX WARN: Code duplicated, block: B:103:0x0256  */
    /* JADX WARN: Code duplicated, block: B:107:0x025d  */
    /* JADX WARN: Code duplicated, block: B:108:0x0260  */
    /* JADX WARN: Code duplicated, block: B:112:0x0276 A[Catch: all -> 0x0313, TryCatch #8 {all -> 0x0313, blocks: (B:110:0x0267, B:112:0x0276, B:114:0x027f, B:116:0x0287, B:118:0x0291, B:117:0x028d, B:113:0x027b), top: B:212:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x027b A[Catch: all -> 0x0313, TryCatch #8 {all -> 0x0313, blocks: (B:110:0x0267, B:112:0x0276, B:114:0x027f, B:116:0x0287, B:118:0x0291, B:117:0x028d, B:113:0x027b), top: B:212:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x0287 A[Catch: all -> 0x0313, TryCatch #8 {all -> 0x0313, blocks: (B:110:0x0267, B:112:0x0276, B:114:0x027f, B:116:0x0287, B:118:0x0291, B:117:0x028d, B:113:0x027b), top: B:212:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x028d A[Catch: all -> 0x0313, TryCatch #8 {all -> 0x0313, blocks: (B:110:0x0267, B:112:0x0276, B:114:0x027f, B:116:0x0287, B:118:0x0291, B:117:0x028d, B:113:0x027b), top: B:212:0x0267 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:124:0x02e8 A[Catch: all -> 0x030e, TryCatch #6 {all -> 0x030e, blocks: (B:122:0x02db, B:124:0x02e8, B:126:0x02f3, B:128:0x02fb, B:129:0x02fe, B:125:0x02ee), top: B:208:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02ee A[Catch: all -> 0x030e, TryCatch #6 {all -> 0x030e, blocks: (B:122:0x02db, B:124:0x02e8, B:126:0x02f3, B:128:0x02fb, B:129:0x02fe, B:125:0x02ee), top: B:208:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02fb A[Catch: all -> 0x030e, TryCatch #6 {all -> 0x030e, blocks: (B:122:0x02db, B:124:0x02e8, B:126:0x02f3, B:128:0x02fb, B:129:0x02fe, B:125:0x02ee), top: B:208:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0315  */
    /* JADX WARN: Code duplicated, block: B:140:0x031b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x031d A[Catch: all -> 0x037f, TRY_LEAVE, TryCatch #14 {all -> 0x037f, blocks: (B:69:0x01a5, B:71:0x01b3, B:74:0x01cd, B:76:0x01d1, B:66:0x017d, B:80:0x01e6, B:83:0x020a, B:85:0x020f, B:138:0x0317, B:141:0x031d, B:154:0x0355), top: B:224:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x032c A[Catch: all -> 0x034e, TryCatch #5 {all -> 0x034e, blocks: (B:88:0x021f, B:90:0x022d, B:95:0x0240, B:104:0x0257, B:105:0x0259, B:109:0x0262, B:142:0x0328, B:144:0x032c, B:146:0x0335, B:148:0x034a, B:145:0x0331), top: B:207:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0331 A[Catch: all -> 0x034e, TryCatch #5 {all -> 0x034e, blocks: (B:88:0x021f, B:90:0x022d, B:95:0x0240, B:104:0x0257, B:105:0x0259, B:109:0x0262, B:142:0x0328, B:144:0x032c, B:146:0x0335, B:148:0x034a, B:145:0x0331), top: B:207:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x034a A[Catch: all -> 0x034e, TRY_LEAVE, TryCatch #5 {all -> 0x034e, blocks: (B:88:0x021f, B:90:0x022d, B:95:0x0240, B:104:0x0257, B:105:0x0259, B:109:0x0262, B:142:0x0328, B:144:0x032c, B:146:0x0335, B:148:0x034a, B:145:0x0331), top: B:207:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0353 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x0355 A[Catch: all -> 0x037f, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x037f, blocks: (B:69:0x01a5, B:71:0x01b3, B:74:0x01cd, B:76:0x01d1, B:66:0x017d, B:80:0x01e6, B:83:0x020a, B:85:0x020f, B:138:0x0317, B:141:0x031d, B:154:0x0355), top: B:224:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x036c  */
    /* JADX WARN: Code duplicated, block: B:159:0x0374  */
    /* JADX WARN: Code duplicated, block: B:180:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:181:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:183:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:184:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:188:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:191:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:193:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:194:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:48:0x0138  */
    /* JADX WARN: Code duplicated, block: B:68:0x019a  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b3 A[Catch: all -> 0x037f, TryCatch #14 {all -> 0x037f, blocks: (B:69:0x01a5, B:71:0x01b3, B:74:0x01cd, B:76:0x01d1, B:66:0x017d, B:80:0x01e6, B:83:0x020a, B:85:0x020f, B:138:0x0317, B:141:0x031d, B:154:0x0355), top: B:224:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01cd A[Catch: all -> 0x037f, TryCatch #14 {all -> 0x037f, blocks: (B:69:0x01a5, B:71:0x01b3, B:74:0x01cd, B:76:0x01d1, B:66:0x017d, B:80:0x01e6, B:83:0x020a, B:85:0x020f, B:138:0x0317, B:141:0x031d, B:154:0x0355), top: B:224:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01e6 A[Catch: all -> 0x037f, TRY_LEAVE, TryCatch #14 {all -> 0x037f, blocks: (B:69:0x01a5, B:71:0x01b3, B:74:0x01cd, B:76:0x01d1, B:66:0x017d, B:80:0x01e6, B:83:0x020a, B:85:0x020f, B:138:0x0317, B:141:0x031d, B:154:0x0355), top: B:224:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x020a A[Catch: all -> 0x037f, TRY_ENTER, TryCatch #14 {all -> 0x037f, blocks: (B:69:0x01a5, B:71:0x01b3, B:74:0x01cd, B:76:0x01d1, B:66:0x017d, B:80:0x01e6, B:83:0x020a, B:85:0x020f, B:138:0x0317, B:141:0x031d, B:154:0x0355), top: B:224:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x020f A[Catch: all -> 0x037f, TRY_LEAVE, TryCatch #14 {all -> 0x037f, blocks: (B:69:0x01a5, B:71:0x01b3, B:74:0x01cd, B:76:0x01d1, B:66:0x017d, B:80:0x01e6, B:83:0x020a, B:85:0x020f, B:138:0x0317, B:141:0x031d, B:154:0x0355), top: B:224:0x01a5 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x021d  */
    /* JADX WARN: Code duplicated, block: B:90:0x022d A[Catch: all -> 0x034e, TryCatch #5 {all -> 0x034e, blocks: (B:88:0x021f, B:90:0x022d, B:95:0x0240, B:104:0x0257, B:105:0x0259, B:109:0x0262, B:142:0x0328, B:144:0x032c, B:146:0x0335, B:148:0x034a, B:145:0x0331), top: B:207:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x023d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0240 A[Catch: all -> 0x034e, TryCatch #5 {all -> 0x034e, blocks: (B:88:0x021f, B:90:0x022d, B:95:0x0240, B:104:0x0257, B:105:0x0259, B:109:0x0262, B:142:0x0328, B:144:0x032c, B:146:0x0335, B:148:0x034a, B:145:0x0331), top: B:207:0x0208 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x024b  */
    /* JADX WARN: Code duplicated, block: B:99:0x024f  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d7, code lost:
    
        if (r12 != r15) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v66, types: [oqb] */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v81 */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r1v83 */
    /* JADX WARN: Type inference failed for: r2v11, types: [float] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [float] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x019a -> B:17:0x0097). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 997
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tuf.x(java.lang.Object):java.lang.Object");
    }
}
