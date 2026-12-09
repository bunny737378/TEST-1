package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f2a {
    public final y3a a;

    public static final void a(y3a y3aVar, Object obj, Object obj2) {
        int iF = y3aVar.f(obj);
        boolean z = iF < 0;
        Object obj3 = z ? null : y3aVar.c[iF];
        if (obj3 != null) {
            if (obj3 instanceof p3a) {
                p3a p3aVar = (p3a) obj3;
                p3aVar.b(obj2);
                obj2 = p3aVar;
            } else {
                Object[] objArr = rka.a;
                p3a p3aVar2 = new p3a(2);
                p3aVar2.b(obj3);
                p3aVar2.b(obj2);
                obj2 = p3aVar2;
            }
        }
        if (!z) {
            y3aVar.c[iF] = obj2;
            return;
        }
        int i = ~iF;
        y3aVar.b[i] = obj;
        y3aVar.c[i] = obj2;
    }

    public static final Object b(y3a y3aVar, st9 st9Var) {
        Object objG = y3aVar.g(st9Var);
        if (objG == null) {
            return null;
        }
        if (!(objG instanceof p3a)) {
            y3aVar.k(st9Var);
            return objG;
        }
        p3a p3aVar = (p3a) objG;
        Object objC0 = cs4.c0(p3aVar);
        objC0.getClass();
        if (p3aVar.j()) {
            y3aVar.k(st9Var);
        }
        if (p3aVar.b == 1) {
            y3aVar.m(st9Var, p3aVar.g());
        }
        return objC0;
    }

    public static final void c(y3a y3aVar, st9 st9Var, gt5 gt5Var) {
        Object objG = y3aVar.g(st9Var);
        if (objG != null) {
            if (!(objG instanceof p3a)) {
                if (((Boolean) gt5Var.j(objG)).booleanValue()) {
                    y3aVar.k(st9Var);
                    return;
                }
                return;
            }
            p3a p3aVar = (p3a) objG;
            int i = p3aVar.b;
            Object[] objArr = p3aVar.a;
            int i2 = 0;
            u47 u47VarB0 = zsk.b0(0, i);
            int i3 = u47VarB0.q;
            int i4 = u47VarB0.t;
            if (i3 <= i4) {
                while (true) {
                    objArr[i3 - i2] = objArr[i3];
                    if (((Boolean) gt5Var.j(objArr[i3])).booleanValue()) {
                        i2++;
                    }
                    if (i3 == i4) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            ze0.H0(i - i2, i, null, objArr);
            p3aVar.b -= i2;
            if (p3aVar.j()) {
                y3aVar.k(st9Var);
            }
            if (p3aVar.b == 1) {
                y3aVar.m(st9Var, p3aVar.g());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e A[LOOP:0: B:9:0x001c->B:22:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[EDGE_INSN: B:25:0x0061->B:23:0x0061 BREAK  A[LOOP:0: B:9:0x001c->B:22:0x005e], SYNTHETIC] */
    public static final p3a d(y3a y3aVar) {
        if (y3aVar.i()) {
            p3a p3aVar = rka.b;
            p3aVar.getClass();
            return p3aVar;
        }
        p3a p3aVar2 = new p3a();
        Object[] objArr = y3aVar.c;
        long[] jArr = y3aVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof p3a) {
                                p3aVar2.c((p3a) obj);
                            } else {
                                obj.getClass();
                                p3aVar2.b(obj);
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return p3aVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f2a) {
            return this.a.equals(((f2a) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.a + ")";
    }
}
