package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class ip9 {
    public static final er4 g = new er4(22);
    public static final ef8 h = new ef8("MirrorWorker");
    public final ew0 a;
    public final p41 b;
    public final zsg c;
    public final hn9 d;
    public final uqi e;
    public final nck f;

    public ip9(ew0 ew0Var, p41 p41Var, zsg zsgVar, hn9 hn9Var, uqi uqiVar, nck nckVar) {
        this.a = ew0Var;
        this.b = p41Var;
        this.c = zsgVar;
        this.d = hn9Var;
        this.e = uqiVar;
        this.f = nckVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ea0 ea0Var, wv0 wv0Var, la3 la3Var) {
        ep9 ep9Var;
        Exception e;
        wv0 wv0Var2;
        if (la3Var instanceof ep9) {
            ep9Var = (ep9) la3Var;
            int i = ep9Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                ep9Var.z = i - Integer.MIN_VALUE;
            } else {
                ep9Var = new ep9(this, la3Var);
            }
        } else {
            ep9Var = new ep9(this, la3Var);
        }
        Object objV = ep9Var.x;
        int i2 = ep9Var.z;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(objV);
                jog jogVarF = this.c.F(wv0Var);
                ep9Var.v = ea0Var;
                ep9Var.w = wv0Var;
                ep9Var.z = 1;
                objV = bf3.v(jogVarF, ep9Var);
                if (objV != jc3Var) {
                }
                return jc3Var;
            }
            if (i2 == 1) {
                wv0Var = ep9Var.w;
                ea0Var = ep9Var.v;
                d26.N(objV);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                wv0Var2 = ep9Var.w;
                try {
                    d26.N(objV);
                    return woiVar;
                } catch (Exception e2) {
                    e = e2;
                }
            }
            leg.X0(h.a, null, "Push after a copy into " + wv0Var2 + " failed: " + e.getMessage(), false);
            return woiVar;
            if (((Boolean) objV).booleanValue()) {
                try {
                    e31 e31Var = (e31) ea0Var.I1.getValue();
                    try {
                        ep9Var.v = null;
                        ep9Var.w = wv0Var;
                        ep9Var.z = 2;
                        if (e31Var.a(ep9Var) == jc3Var) {
                            return jc3Var;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        wv0Var2 = wv0Var;
                        leg.X0(h.a, null, "Push after a copy into " + wv0Var2 + " failed: " + e.getMessage(), false);
                        return woiVar;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
            }
            return woiVar;
        } catch (CancellationException e5) {
            throw e5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0443  */
    /* JADX WARN: Code duplicated, block: B:104:0x044d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0489  */
    /* JADX WARN: Code duplicated, block: B:122:0x04e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:123:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:126:0x04fd  */
    /* JADX WARN: Code duplicated, block: B:140:0x0530  */
    /* JADX WARN: Code duplicated, block: B:143:0x053a  */
    /* JADX WARN: Code duplicated, block: B:146:0x055c  */
    /* JADX WARN: Code duplicated, block: B:148:0x0562  */
    /* JADX WARN: Code duplicated, block: B:150:0x0588  */
    /* JADX WARN: Code duplicated, block: B:151:0x0594  */
    /* JADX WARN: Code duplicated, block: B:154:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:162:0x05e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:163:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:165:0x061f  */
    /* JADX WARN: Code duplicated, block: B:168:0x0629 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x064c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0654  */
    /* JADX WARN: Code duplicated, block: B:177:0x0657  */
    /* JADX WARN: Code duplicated, block: B:187:0x0458 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x023d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0247  */
    /* JADX WARN: Code duplicated, block: B:43:0x024a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0264  */
    /* JADX WARN: Code duplicated, block: B:48:0x0284  */
    /* JADX WARN: Code duplicated, block: B:51:0x029d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x02be  */
    /* JADX WARN: Code duplicated, block: B:59:0x02d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:65:0x0303  */
    /* JADX WARN: Code duplicated, block: B:66:0x0309  */
    /* JADX WARN: Code duplicated, block: B:70:0x031d  */
    /* JADX WARN: Code duplicated, block: B:71:0x031f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code duplicated, block: B:91:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:93:0x0415  */
    /* JADX WARN: Code duplicated, block: B:96:0x041e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x041f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0425  */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0558, code lost:
    
        if (r30.a(r3, r6, r7) == r12) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0646, code lost:
    
        if (r9.a(r5, r6, r7) == r12) goto L171;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:148:0x0562, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x03b5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53, types: [dp9, er4, java.lang.String, nq6, wv0] */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r8v17, types: [dp9, er4, ja3, nq6, wv0] */
    /* JADX WARN: Type inference failed for: r8v18, types: [dp9, er4, ja3, nq6, wv0] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27, types: [dp9, er4, java.lang.String, nq6, wv0] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5, types: [dp9, java.lang.String, nq6, wv0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum b(java.lang.String r34, java.lang.String r35, int r36, defpackage.nq6 r37, defpackage.la3 r38) {
        /*
            Method dump skipped, instruction units count: 1666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip9.b(java.lang.String, java.lang.String, int, nq6, la3):java.lang.Enum");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Enum c(String str, String str2, int i, nq6 nq6Var, la3 la3Var) {
        hp9 hp9Var;
        if (la3Var instanceof hp9) {
            hp9Var = (hp9) la3Var;
            int i2 = hp9Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hp9Var.y = i2 - Integer.MIN_VALUE;
            } else {
                hp9Var = new hp9(this, la3Var);
            }
        } else {
            hp9Var = new hp9(this, la3Var);
        }
        hp9 hp9Var2 = hp9Var;
        Object objB = hp9Var2.w;
        int i3 = hp9Var2.y;
        try {
            if (i3 == 0) {
                d26.N(objB);
                hp9Var2.v = i;
                hp9Var2.y = 1;
                objB = b(str, str2, i, nq6Var, hp9Var2);
                jc3 jc3Var = jc3.q;
                if (objB == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = hp9Var2.v;
                d26.N(objB);
            }
            return (jp9) objB;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(h.a, null, bjb.p("Mirror work failed: ", e2.getMessage()), false);
            return i < 10 ? jp9.t : jp9.q;
        }
    }
}
