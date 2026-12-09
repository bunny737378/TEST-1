package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yye extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ bze y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yye(boolean z, bze bzeVar, boolean z2, boolean z3, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
        this.y = bzeVar;
        this.z = z2;
        this.A = z3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((yye) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new yye(this.x, this.y, this.z, this.A, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062 A[LOOP:0: B:29:0x0062->B:31:0x015b, LOOP_START, PHI: r0 r8
      0x0062: PHI (r0v6 boolean) = (r0v1 boolean), (r0v9 boolean) binds: [B:28:0x0060, B:31:0x015b] A[DONT_GENERATE, DONT_INLINE]
      0x0062: PHI (r8v1 boolean) = (r8v0 boolean), (r8v4 boolean) binds: [B:28:0x0060, B:31:0x015b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x015b A[LOOP:0: B:29:0x0062->B:31:0x015b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0161  */
    /* JADX WARN: Code duplicated, block: B:34:0x0165  */
    /* JADX WARN: Code duplicated, block: B:36:0x016b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0173  */
    /* JADX WARN: Code duplicated, block: B:39:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0179  */
    /* JADX WARN: Code duplicated, block: B:41:0x017d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0181  */
    /* JADX WARN: Code duplicated, block: B:44:0x018d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0193  */
    /* JADX WARN: Code duplicated, block: B:47:0x0197  */
    /* JADX WARN: Code duplicated, block: B:50:0x019a A[EDGE_INSN: B:50:0x019a->B:48:0x019a BREAK  A[LOOP:0: B:29:0x0062->B:31:0x015b], SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objV;
        ws3 ws3Var;
        cte cteVar;
        boolean z;
        String strB;
        int iOrdinal;
        boolean z2;
        boolean z3;
        String strB2;
        Object value;
        boolean z4;
        boolean z5;
        ea8 ea8Var;
        bze bzeVar = this.y;
        n5g n5gVar = bzeVar.W;
        boolean z6 = this.w;
        if (!z6) {
            d26.N(obj);
            if (this.x) {
                ws3Var = ws3.v;
            } else {
                xrb xrbVar = bzeVar.w.c;
                this.w = true;
                objV = bf3.v(xrbVar, this);
                jc3 jc3Var = jc3.q;
                if (objV == jc3Var) {
                    return jc3Var;
                }
            }
            cteVar = ((nxe) n5gVar.getValue()).d;
            ws3Var.getClass();
            if (ws3Var == ws3.u) {
                z = true;
            } else {
                z = false;
            }
            if (cteVar != null || (ea8Var = cteVar.k) == null) {
                strB = null;
            } else {
                strB = ea8Var.toString();
            }
            iOrdinal = ws3Var.ordinal();
            z2 = this.z;
            z3 = this.A;
            if (iOrdinal != 0) {
                gu3 gu3Var = gu3.a;
                strB2 = gu3.B();
                if (z2) {
                    bzeVar.l(strB2, z);
                } else if (z3) {
                    bzeVar.S(strB2, z);
                } else {
                    bzeVar.g(strB2, z);
                }
            } else if (iOrdinal != 1) {
                if (strB == null) {
                    gu3 gu3Var2 = gu3.a;
                    strB = gu3.B();
                }
                if (z2) {
                    bzeVar.l(strB, z);
                } else if (z3) {
                    bzeVar.S(strB, z);
                } else {
                    bzeVar.g(strB, z);
                }
            } else {
                if (iOrdinal == 2) {
                    qp3.c();
                    return null;
                }
                while (true) {
                    value = n5gVar.getValue();
                    z4 = z2;
                    z5 = z3;
                    if (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, true, false, null, z4, z5, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -29185, 67108863))) {
                        break;
                    }
                    z2 = z4;
                    z3 = z5;
                }
            }
            return woi.a;
        }
        if (!z6) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        objV = obj;
        ws3Var = (ws3) objV;
        cteVar = ((nxe) n5gVar.getValue()).d;
        ws3Var.getClass();
        if (ws3Var == ws3.u) {
            z = true;
        } else {
            z = false;
        }
        if (cteVar != null) {
            strB = null;
        } else {
            strB = null;
        }
        iOrdinal = ws3Var.ordinal();
        z2 = this.z;
        z3 = this.A;
        if (iOrdinal != 0) {
            gu3 gu3Var3 = gu3.a;
            strB2 = gu3.B();
            if (z2) {
                bzeVar.l(strB2, z);
            } else if (z3) {
                bzeVar.S(strB2, z);
            } else {
                bzeVar.g(strB2, z);
            }
        } else if (iOrdinal != 1) {
            if (strB == null) {
                gu3 gu3Var4 = gu3.a;
                strB = gu3.B();
            }
            if (z2) {
                bzeVar.l(strB, z);
            } else if (z3) {
                bzeVar.S(strB, z);
            } else {
                bzeVar.g(strB, z);
            }
        } else {
            if (iOrdinal == 2) {
                qp3.c();
                return null;
            }
            while (true) {
                value = n5gVar.getValue();
                z4 = z2;
                z5 = z3;
                if (!n5gVar.i(value, nxe.a((nxe) value, false, false, null, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, false, null, null, null, false, null, null, false, false, null, false, null, 0, null, false, null, false, false, false, false, false, null, null, false, null, null, false, false, false, false, false, false, 0, 0, null, null, 0, true, false, null, z4, z5, false, false, null, null, false, null, false, false, null, null, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, false, false, null, -1, -1, -29185, 67108863))) {
                    break;
                    break;
                }
                z2 = z4;
                z3 = z5;
            }
        }
        return woi.a;
    }
}
