package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gzd extends ojg implements ut5 {
    public Object A;
    public Object B;
    public /* synthetic */ Object C;
    public Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ byte w = 0;
    public byte x;
    public final /* synthetic */ int y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gzd(bze bzeVar, nx4 nx4Var, int i, String str, cte cteVar, k9 k9Var, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = bzeVar;
        this.B = nx4Var;
        this.y = i;
        this.C = str;
        this.D = cteVar;
        this.E = k9Var;
        this.z = z;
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
        }
        return ((gzd) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.E;
        switch (b) {
            case 0:
                gzd gzdVar = new gzd(this.y, ja3Var, (wzd) obj2, this.z);
                gzdVar.C = obj;
                return gzdVar;
            case 1:
                boolean z = this.z;
                return new gzd((bze) this.A, (nx4) this.B, this.y, (String) this.C, (cte) this.D, (k9) obj2, z, ja3Var);
            default:
                return new gzd((bze) this.A, (nx4) this.B, (String) this.C, this.z, (qk8) this.D, this.y, (k3b) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x058c A[Catch: Exception -> 0x0784, PHI: r0 r6
      0x058c: PHI (r0v23 java.lang.Object) = (r0v16 java.lang.Object), (r0v55 java.lang.Object) binds: [B:138:0x0588, B:110:0x03a0] A[DONT_GENERATE, DONT_INLINE]
      0x058c: PHI (r6v8 gzd) = (r6v5 gzd), (r6v0 gzd) binds: [B:138:0x0588, B:110:0x03a0] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {Exception -> 0x0784, blocks: (B:104:0x037c, B:147:0x05ec, B:149:0x05f8, B:151:0x05fc, B:153:0x0602, B:155:0x0608, B:157:0x060f, B:161:0x0620, B:162:0x0622, B:166:0x0639, B:170:0x065e, B:172:0x071b, B:174:0x0725, B:176:0x0729, B:108:0x0394, B:143:0x05c7, B:109:0x039d, B:140:0x058c, B:137:0x0577), top: B:212:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:146:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:149:0x05f8 A[Catch: Exception -> 0x0784, TryCatch #7 {Exception -> 0x0784, blocks: (B:104:0x037c, B:147:0x05ec, B:149:0x05f8, B:151:0x05fc, B:153:0x0602, B:155:0x0608, B:157:0x060f, B:161:0x0620, B:162:0x0622, B:166:0x0639, B:170:0x065e, B:172:0x071b, B:174:0x0725, B:176:0x0729, B:108:0x0394, B:143:0x05c7, B:109:0x039d, B:140:0x058c, B:137:0x0577), top: B:212:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x05fc A[Catch: Exception -> 0x0784, TryCatch #7 {Exception -> 0x0784, blocks: (B:104:0x037c, B:147:0x05ec, B:149:0x05f8, B:151:0x05fc, B:153:0x0602, B:155:0x0608, B:157:0x060f, B:161:0x0620, B:162:0x0622, B:166:0x0639, B:170:0x065e, B:172:0x071b, B:174:0x0725, B:176:0x0729, B:108:0x0394, B:143:0x05c7, B:109:0x039d, B:140:0x058c, B:137:0x0577), top: B:212:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0602 A[Catch: Exception -> 0x0784, TryCatch #7 {Exception -> 0x0784, blocks: (B:104:0x037c, B:147:0x05ec, B:149:0x05f8, B:151:0x05fc, B:153:0x0602, B:155:0x0608, B:157:0x060f, B:161:0x0620, B:162:0x0622, B:166:0x0639, B:170:0x065e, B:172:0x071b, B:174:0x0725, B:176:0x0729, B:108:0x0394, B:143:0x05c7, B:109:0x039d, B:140:0x058c, B:137:0x0577), top: B:212:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0608 A[Catch: Exception -> 0x0784, TryCatch #7 {Exception -> 0x0784, blocks: (B:104:0x037c, B:147:0x05ec, B:149:0x05f8, B:151:0x05fc, B:153:0x0602, B:155:0x0608, B:157:0x060f, B:161:0x0620, B:162:0x0622, B:166:0x0639, B:170:0x065e, B:172:0x071b, B:174:0x0725, B:176:0x0729, B:108:0x0394, B:143:0x05c7, B:109:0x039d, B:140:0x058c, B:137:0x0577), top: B:212:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x060f A[Catch: Exception -> 0x0784, TryCatch #7 {Exception -> 0x0784, blocks: (B:104:0x037c, B:147:0x05ec, B:149:0x05f8, B:151:0x05fc, B:153:0x0602, B:155:0x0608, B:157:0x060f, B:161:0x0620, B:162:0x0622, B:166:0x0639, B:170:0x065e, B:172:0x071b, B:174:0x0725, B:176:0x0729, B:108:0x0394, B:143:0x05c7, B:109:0x039d, B:140:0x058c, B:137:0x0577), top: B:212:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x061e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0634  */
    /* JADX WARN: Code duplicated, block: B:165:0x0637  */
    /* JADX WARN: Code duplicated, block: B:168:0x0659  */
    /* JADX WARN: Code duplicated, block: B:169:0x065c  */
    /* JADX WARN: Code duplicated, block: B:174:0x0725 A[Catch: Exception -> 0x0784, TryCatch #7 {Exception -> 0x0784, blocks: (B:104:0x037c, B:147:0x05ec, B:149:0x05f8, B:151:0x05fc, B:153:0x0602, B:155:0x0608, B:157:0x060f, B:161:0x0620, B:162:0x0622, B:166:0x0639, B:170:0x065e, B:172:0x071b, B:174:0x0725, B:176:0x0729, B:108:0x0394, B:143:0x05c7, B:109:0x039d, B:140:0x058c, B:137:0x0577), top: B:212:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0729 A[Catch: Exception -> 0x0784, PHI: r0
      0x0729: PHI (r0v40 java.lang.Integer) = (r0v39 java.lang.Integer), (r0v48 java.lang.Integer) binds: [B:173:0x0723, B:175:0x0727] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #7 {Exception -> 0x0784, blocks: (B:104:0x037c, B:147:0x05ec, B:149:0x05f8, B:151:0x05fc, B:153:0x0602, B:155:0x0608, B:157:0x060f, B:161:0x0620, B:162:0x0622, B:166:0x0639, B:170:0x065e, B:172:0x071b, B:174:0x0725, B:176:0x0729, B:108:0x0394, B:143:0x05c7, B:109:0x039d, B:140:0x058c, B:137:0x0577), top: B:212:0x0365 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0749 A[Catch: Exception -> 0x077c, TryCatch #2 {Exception -> 0x077c, blocks: (B:180:0x0743, B:182:0x0749, B:187:0x076f, B:189:0x0775, B:190:0x0777, B:184:0x0752, B:186:0x075e, B:178:0x0738), top: B:206:0x0738 }] */
    /* JADX WARN: Code duplicated, block: B:184:0x0752 A[Catch: Exception -> 0x077c, TryCatch #2 {Exception -> 0x077c, blocks: (B:180:0x0743, B:182:0x0749, B:187:0x076f, B:189:0x0775, B:190:0x0777, B:184:0x0752, B:186:0x075e, B:178:0x0738), top: B:206:0x0738 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x075e A[Catch: Exception -> 0x077c, TryCatch #2 {Exception -> 0x077c, blocks: (B:180:0x0743, B:182:0x0749, B:187:0x076f, B:189:0x0775, B:190:0x0777, B:184:0x0752, B:186:0x075e, B:178:0x0738), top: B:206:0x0738 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0775 A[Catch: Exception -> 0x077c, TryCatch #2 {Exception -> 0x077c, blocks: (B:180:0x0743, B:182:0x0749, B:187:0x076f, B:189:0x0775, B:190:0x0777, B:184:0x0752, B:186:0x075e, B:178:0x0738), top: B:206:0x0738 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x077e A[LOOP:2: B:162:0x0622->B:194:0x077e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x0792 A[LOOP:3: B:199:0x0792->B:225:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:220:0x061e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x061b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:? A[LOOP:1: B:156:0x060d->B:222:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x071b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d8 A[Catch: all -> 0x01e8, TryCatch #4 {all -> 0x01e8, blocks: (B:33:0x00c3, B:34:0x00cd, B:36:0x00d8, B:38:0x00e8, B:44:0x01e7), top: B:210:0x0030 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x0300  */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x02d3, code lost:
    
        if (r0.b(r6) == r1) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r1v27, types: [int] */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v7 */
    /* JADX WARN: Type inference failed for: r39v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r39v6 */
    /* JADX WARN: Type inference failed for: r39v7 */
    /* JADX WARN: Type inference failed for: r41v4 */
    /* JADX WARN: Type inference failed for: r41v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r41v6 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [ja3, lc3, yb3] */
    /* JADX WARN: Type inference failed for: r9v9 */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r147) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2164
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gzd.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gzd(int i, ja3 ja3Var, wzd wzdVar, boolean z) {
        super(2, ja3Var);
        this.E = wzdVar;
        this.y = i;
        this.z = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gzd(bze bzeVar, nx4 nx4Var, String str, boolean z, qk8 qk8Var, int i, k3b k3bVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = bzeVar;
        this.B = nx4Var;
        this.C = str;
        this.z = z;
        this.D = qk8Var;
        this.y = i;
        this.E = k3bVar;
    }
}
