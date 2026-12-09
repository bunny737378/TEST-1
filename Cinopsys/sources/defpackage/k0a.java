package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k0a extends ojg implements ut5 {
    public boolean w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ l0a y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0a(boolean z, l0a l0aVar, boolean z2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
        this.y = l0aVar;
        this.z = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((k0a) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new k0a(this.x, this.y, this.z, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[LOOP:0: B:26:0x0056->B:28:0x0105, LOOP_START, PHI: r0
      0x0056: PHI (r0v6 boolean) = (r0v1 boolean), (r0v9 boolean) binds: [B:25:0x0054, B:28:0x0105] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0105 A[LOOP:0: B:26:0x0056->B:28:0x0105, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0109  */
    /* JADX WARN: Code duplicated, block: B:31:0x010d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0111  */
    /* JADX WARN: Code duplicated, block: B:35:0x0119  */
    /* JADX WARN: Code duplicated, block: B:36:0x011d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0121  */
    /* JADX WARN: Code duplicated, block: B:39:0x012b  */
    /* JADX WARN: Code duplicated, block: B:40:0x012f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0132 A[EDGE_INSN: B:43:0x0132->B:41:0x0132 BREAK  A[LOOP:0: B:26:0x0056->B:28:0x0105], SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objV;
        ws3 ws3Var;
        nv9 nv9Var;
        String strB;
        int iOrdinal;
        boolean z;
        String strB2;
        Object value;
        boolean z2;
        ea8 ea8Var;
        l0a l0aVar = this.y;
        n5g n5gVar = l0aVar.K;
        boolean z3 = this.w;
        if (!z3) {
            d26.N(obj);
            if (this.x) {
                ws3Var = ws3.v;
            } else {
                xrb xrbVar = l0aVar.p.c;
                this.w = true;
                objV = bf3.v(xrbVar, this);
                jc3 jc3Var = jc3.q;
                if (objV == jc3Var) {
                    return jc3Var;
                }
            }
            nv9Var = ((nz9) n5gVar.getValue()).d;
            if (nv9Var != null || (ea8Var = nv9Var.j) == null) {
                strB = null;
            } else {
                strB = ea8Var.toString();
            }
            iOrdinal = ws3Var.ordinal();
            z = this.z;
            if (iOrdinal != 0) {
                gu3 gu3Var = gu3.a;
                strB2 = gu3.B();
                if (z) {
                    l0aVar.i(strB2);
                } else {
                    l0aVar.f(strB2);
                }
            } else if (iOrdinal != 1) {
                if (strB == null) {
                    gu3 gu3Var2 = gu3.a;
                    strB = gu3.B();
                }
                if (z) {
                    l0aVar.i(strB);
                } else {
                    l0aVar.f(strB);
                }
            } else {
                if (iOrdinal == 2) {
                    qp3.c();
                    return null;
                }
                while (true) {
                    value = n5gVar.getValue();
                    z2 = z;
                    if (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, true, false, z2, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -106497, 4194303))) {
                        break;
                    }
                    z = z2;
                }
            }
            return woi.a;
        }
        if (!z3) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        objV = obj;
        ws3Var = (ws3) objV;
        nv9Var = ((nz9) n5gVar.getValue()).d;
        if (nv9Var != null) {
            strB = null;
        } else {
            strB = null;
        }
        iOrdinal = ws3Var.ordinal();
        z = this.z;
        if (iOrdinal != 0) {
            gu3 gu3Var3 = gu3.a;
            strB2 = gu3.B();
            if (z) {
                l0aVar.i(strB2);
            } else {
                l0aVar.f(strB2);
            }
        } else if (iOrdinal != 1) {
            if (strB == null) {
                gu3 gu3Var4 = gu3.a;
                strB = gu3.B();
            }
            if (z) {
                l0aVar.i(strB);
            } else {
                l0aVar.f(strB);
            }
        } else {
            if (iOrdinal == 2) {
                qp3.c();
                return null;
            }
            while (true) {
                value = n5gVar.getValue();
                z2 = z;
                if (!n5gVar.i(value, nz9.a((nz9) value, false, false, null, null, null, null, null, null, null, null, null, false, false, 0, false, null, false, null, null, null, false, null, false, null, false, null, null, null, null, false, null, null, false, false, false, false, null, 0, true, false, z2, false, false, false, false, null, false, false, false, false, false, false, null, null, false, false, false, null, false, false, false, false, false, false, false, false, null, false, false, false, false, false, false, 0, false, false, false, false, null, -1, -106497, 4194303))) {
                    break;
                    break;
                }
                z = z2;
            }
        }
        return woi.a;
    }
}
