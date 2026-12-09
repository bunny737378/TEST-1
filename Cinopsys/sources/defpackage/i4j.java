package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i4j extends ojg implements ut5 {
    public String A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public byte G;
    public final /* synthetic */ w6j H;
    public final /* synthetic */ String I;
    public final /* synthetic */ String J;
    public final /* synthetic */ Integer K;
    public final /* synthetic */ Double L;
    public final /* synthetic */ String M;
    public final /* synthetic */ Integer N;
    public final /* synthetic */ String O;
    public final /* synthetic */ Integer P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ String S;
    public final /* synthetic */ k9 T;
    public final /* synthetic */ boolean U;
    public Object w;
    public String x;
    public n0a y;
    public Double z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4j(w6j w6jVar, String str, String str2, Integer num, Double d, String str3, Integer num2, String str4, Integer num3, String str5, boolean z, String str6, k9 k9Var, boolean z2, ja3 ja3Var) {
        super(2, ja3Var);
        this.H = w6jVar;
        this.I = str;
        this.J = str2;
        this.K = num;
        this.L = d;
        this.M = str3;
        this.N = num2;
        this.O = str4;
        this.P = num3;
        this.Q = str5;
        this.R = z;
        this.S = str6;
        this.T = k9Var;
        this.U = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((i4j) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new i4j(this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0422  */
    /* JADX WARN: Code duplicated, block: B:103:0x0429  */
    /* JADX WARN: Code duplicated, block: B:105:0x0439  */
    /* JADX WARN: Code duplicated, block: B:107:0x0441  */
    /* JADX WARN: Code duplicated, block: B:108:0x0444  */
    /* JADX WARN: Code duplicated, block: B:111:0x0484  */
    /* JADX WARN: Code duplicated, block: B:113:0x049a  */
    /* JADX WARN: Code duplicated, block: B:116:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:117:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:120:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:122:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:125:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:126:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:129:0x04f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:131:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:132:0x0501  */
    /* JADX WARN: Code duplicated, block: B:135:0x0509 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x050b  */
    /* JADX WARN: Code duplicated, block: B:137:0x050e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0510  */
    /* JADX WARN: Code duplicated, block: B:140:0x0514  */
    /* JADX WARN: Code duplicated, block: B:141:0x0517  */
    /* JADX WARN: Code duplicated, block: B:143:0x051b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x051d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0522  */
    /* JADX WARN: Code duplicated, block: B:146:0x0525  */
    /* JADX WARN: Code duplicated, block: B:149:0x052b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x052d  */
    /* JADX WARN: Code duplicated, block: B:151:0x052f A[PHI: r6
      0x052f: PHI (r6v12 java.lang.Integer) = (r6v11 java.lang.Integer), (r6v15 java.lang.Integer) binds: [B:148:0x0529, B:150:0x052d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:152:0x0532  */
    /* JADX WARN: Code duplicated, block: B:155:0x057a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0598 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x059a  */
    /* JADX WARN: Code duplicated, block: B:160:0x059d  */
    /* JADX WARN: Code duplicated, block: B:162:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:164:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:167:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:168:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:170:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:171:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:174:0x05cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:176:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:177:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:179:0x05da A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:183:0x05ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:185:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:187:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:189:0x05fb  */
    /* JADX WARN: Code duplicated, block: B:191:0x05ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x0601  */
    /* JADX WARN: Code duplicated, block: B:193:0x0606  */
    /* JADX WARN: Code duplicated, block: B:194:0x0609  */
    /* JADX WARN: Code duplicated, block: B:197:0x060f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:198:0x0611  */
    /* JADX WARN: Code duplicated, block: B:199:0x0616  */
    /* JADX WARN: Code duplicated, block: B:200:0x0619  */
    /* JADX WARN: Code duplicated, block: B:203:0x0623  */
    /* JADX WARN: Code duplicated, block: B:204:0x0626  */
    /* JADX WARN: Code duplicated, block: B:211:0x0678  */
    /* JADX WARN: Code duplicated, block: B:213:0x0697  */
    /* JADX WARN: Code duplicated, block: B:214:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:218:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x021b  */
    /* JADX WARN: Code duplicated, block: B:28:0x021e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0223  */
    /* JADX WARN: Code duplicated, block: B:32:0x0225  */
    /* JADX WARN: Code duplicated, block: B:35:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x022c  */
    /* JADX WARN: Code duplicated, block: B:37:0x022f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0231  */
    /* JADX WARN: Code duplicated, block: B:41:0x0245  */
    /* JADX WARN: Code duplicated, block: B:44:0x0256 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0258  */
    /* JADX WARN: Code duplicated, block: B:46:0x025b  */
    /* JADX WARN: Code duplicated, block: B:47:0x025d  */
    /* JADX WARN: Code duplicated, block: B:50:0x026f  */
    /* JADX WARN: Code duplicated, block: B:51:0x027a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0284  */
    /* JADX WARN: Code duplicated, block: B:57:0x0291  */
    /* JADX WARN: Code duplicated, block: B:58:0x0294  */
    /* JADX WARN: Code duplicated, block: B:60:0x0297  */
    /* JADX WARN: Code duplicated, block: B:62:0x029b  */
    /* JADX WARN: Code duplicated, block: B:65:0x02a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:67:0x02a5 A[PHI: r4
      0x02a5: PHI (r4v2 java.lang.Double) = (r4v1 java.lang.Double), (r4v13 java.lang.Double) binds: [B:64:0x029f, B:66:0x02a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:71:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x032d  */
    /* JADX WARN: Code duplicated, block: B:77:0x034f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0360  */
    /* JADX WARN: Code duplicated, block: B:82:0x0373  */
    /* JADX WARN: Code duplicated, block: B:83:0x0375  */
    /* JADX WARN: Code duplicated, block: B:86:0x037c  */
    /* JADX WARN: Code duplicated, block: B:88:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:91:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:95:0x03df  */
    /* JADX WARN: Code duplicated, block: B:97:0x03ea  */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x03d1, code lost:
    
        if (r0.p(r6, r5) != r8) goto L93;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r54) {
        /*
            Method dump skipped, instruction units count: 1796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i4j.x(java.lang.Object):java.lang.Object");
    }
}
