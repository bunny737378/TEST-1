package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ubg extends leg implements tmb {
    public final ha7 i;
    public final rq7 j;
    public final b2 k;
    public final bm2 l;
    public int m;
    public m37 n;
    public final ya7 o;

    public ubg(ha7 ha7Var, rq7 rq7Var, b2 b2Var, i9e i9eVar, m37 m37Var) {
        i9eVar.getClass();
        this.i = ha7Var;
        this.j = rq7Var;
        this.k = b2Var;
        this.l = ha7Var.b;
        this.m = -1;
        this.n = m37Var;
        this.o = ha7Var.a.c ? null : new ya7(i9eVar);
    }

    @Override // defpackage.leg, defpackage.jv3
    public final byte A() {
        b2 b2Var = this.k;
        long jM = b2Var.m();
        byte b = (byte) jM;
        if (jM == b) {
            return b;
        }
        b2.t(b2Var, "Failed to parse byte for input '" + jM + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.leg, defpackage.jv3
    public final short C() {
        b2 b2Var = this.k;
        long jM = b2Var.m();
        short s = (short) jM;
        if (jM == s) {
            return s;
        }
        b2.t(b2Var, "Failed to parse short for input '" + jM + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.leg, defpackage.jv3
    public final float D() {
        b2 b2Var = this.k;
        String strP = b2Var.p();
        try {
            float f = Float.parseFloat(strP);
            if (Math.abs(f) <= Float.MAX_VALUE) {
                return f;
            }
            b2.t(b2Var, zsk.O(Float.valueOf(f), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            b2.t(b2Var, bjb.h('\'', "Failed to parse type 'float' for input '", strP), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.leg, defpackage.jv3
    public final double F() {
        b2 b2Var = this.k;
        String strP = b2Var.p();
        try {
            double d = Double.parseDouble(strP);
            if (Math.abs(d) <= Double.MAX_VALUE) {
                return d;
            }
            b2.t(b2Var, zsk.O(Double.valueOf(d), null), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            b2.t(b2Var, bjb.h('\'', "Failed to parse type 'double' for input '", strP), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.leg, defpackage.h13
    public final void a(i9e i9eVar) {
        i9eVar.getClass();
        if (i9eVar.f() == 0 && ual.L(this.i, i9eVar)) {
            while (k(i9eVar) != -1) {
            }
        }
        b2 b2Var = this.k;
        if (b2Var.D()) {
            zsk.L(b2Var, "");
            throw null;
        }
        b2Var.l(this.j.t);
        vb7 vb7Var = (vb7) b2Var.v;
        int i = vb7Var.e;
        int[] iArr = vb7Var.d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            i--;
            vb7Var.e = i;
        }
        if (i != -1) {
            vb7Var.e = i - 1;
        }
    }

    @Override // defpackage.h13
    public final bm2 b() {
        return this.l;
    }

    @Override // defpackage.leg, defpackage.jv3
    public final h13 c(i9e i9eVar) {
        i9eVar.getClass();
        ha7 ha7Var = this.i;
        rq7 rq7VarA = nal.A(ha7Var, i9eVar);
        b2 b2Var = this.k;
        vb7 vb7Var = (vb7) b2Var.v;
        int i = vb7Var.e + 1;
        vb7Var.e = i;
        short s = vb7Var.a;
        if (i >= s) {
            gq4.e0(s);
            throw null;
        }
        if (i == vb7Var.c.length) {
            vb7Var.b();
        }
        vb7Var.c[i] = i9eVar;
        b2Var.l(rq7VarA.q);
        if (b2Var.y() == 4) {
            b2.t(b2Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        int iOrdinal = rq7VarA.ordinal();
        if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
            return new ubg(ha7Var, rq7VarA, b2Var, i9eVar, this.n);
        }
        return (this.j == rq7VarA && ha7Var.a.c) ? this : new ubg(ha7Var, rq7VarA, b2Var, i9eVar, this.n);
    }

    @Override // defpackage.tmb
    public final ha7 d() {
        return this.i;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x012b  */
    /* JADX WARN: Code duplicated, block: B:42:0x012c  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x012c, please report this as an issue */
    @Override // defpackage.jv3
    public final Object e(id7 id7Var) {
        String message;
        ha7 ha7Var = this.i;
        b2 b2Var = this.k;
        vb7 vb7Var = (vb7) b2Var.v;
        id7Var.getClass();
        try {
            if (!(id7Var instanceof y2)) {
                return id7Var.c(this);
            }
            String strT = n7b.T(ha7Var, ((y2) id7Var).e());
            String strX = b2Var.x(strT);
            if (strX != null) {
                try {
                    id7 id7VarN = p7b.N((y2) id7Var, this, strX);
                    m37 m37Var = new m37();
                    m37Var.a = strT;
                    this.n = m37Var;
                    return id7VarN.c(this);
                } catch (o9e e) {
                    String message2 = e.getMessage();
                    message2.getClass();
                    String strH1 = xcg.h1(xcg.t1(message2, '\n'), ".");
                    String message3 = e.getMessage();
                    message3.getClass();
                    b2.t(b2Var, strH1, 0, xcg.q1('\n', message3, ""), 2);
                    throw null;
                }
            }
            String strT2 = n7b.T(ha7Var, ((y2) id7Var).e());
            wa7 wa7VarM = m();
            String strA = ((y2) id7Var).e().a();
            if (wa7VarM instanceof pb7) {
                pb7 pb7Var = (pb7) wa7VarM;
                wa7 wa7Var = (wa7) pb7Var.get(strT2);
                try {
                    return e9e.B(ha7Var, strT2, pb7Var, p7b.N((y2) id7Var, this, wa7Var != null ? xa7.e(xa7.h(wa7Var)) : null));
                } catch (o9e e2) {
                    String message4 = e2.getMessage();
                    message4.getClass();
                    throw new ua7(zsk.G(message4, -1, null, null, ha7Var.a.h ? zsk.N(pb7Var.toString(), -1).toString() : null));
                }
            }
            throw new ua7(zsk.G("Expected " + r1d.a(pb7.class).d() + ", but had " + r1d.a(wa7VarM.getClass()).d() + " as the serialized body of " + strA, -1, vb7Var.a(), null, ha7Var.a.h ? zsk.N(wa7VarM.toString(), -1).toString() : null));
            message = e.getMessage();
            message.getClass();
            if (xcg.K0(message, "at path", false)) {
                throw e;
            }
            throw new aq9(e.getMessage() + " at path: " + vb7Var.a(), e, e.q, e.t);
        } catch (aq9 e3) {
            message = e3.getMessage();
            message.getClass();
            if (xcg.K0(message, "at path", false)) {
                throw e3;
            }
            throw new aq9(e3.getMessage() + " at path: " + vb7Var.a(), e3, e3.q, e3.t);
        }
    }

    @Override // defpackage.tmb
    public final String g() {
        m37 m37Var = this.n;
        if (m37Var != null) {
            return m37Var.a;
        }
        return null;
    }

    @Override // defpackage.leg, defpackage.jv3
    public final boolean h() {
        boolean z;
        boolean z2;
        b2 b2Var = this.k;
        int iB = b2Var.B();
        if (iB == b2Var.v().length()) {
            b2.t(b2Var, "EOF", 0, null, 6);
            throw null;
        }
        if (b2Var.v().charAt(iB) == '\"') {
            iB++;
            z = true;
        } else {
            z = false;
        }
        int iA = b2Var.A(iB);
        if (iA >= b2Var.v().length() || iA == -1) {
            b2.t(b2Var, "EOF", 0, null, 6);
            throw null;
        }
        int i = iA + 1;
        int iCharAt = b2Var.v().charAt(iA) | ' ';
        if (iCharAt == 102) {
            b2Var.f(i, "alse");
            z2 = false;
        } else {
            if (iCharAt != 116) {
                b2.t(b2Var, "Expected valid boolean literal prefix, but had '" + b2Var.p() + '\'', 0, null, 6);
                throw null;
            }
            b2Var.f(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (b2Var.t == b2Var.v().length()) {
            b2.t(b2Var, "EOF", 0, null, 6);
            throw null;
        }
        if (b2Var.v().charAt(b2Var.t) == '\"') {
            b2Var.t++;
            return z2;
        }
        b2.t(b2Var, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // defpackage.leg, defpackage.jv3
    public final char i() {
        b2 b2Var = this.k;
        String strP = b2Var.p();
        if (strP.length() == 1) {
            return strP.charAt(0);
        }
        b2.t(b2Var, bjb.h('\'', "Expected single char, but got '", strP), 0, null, 6);
        throw null;
    }

    @Override // defpackage.h13
    public final int k(i9e i9eVar) {
        b2 b2Var = this.k;
        vb7 vb7Var = (vb7) b2Var.v;
        i9eVar.getClass();
        rq7 rq7Var = this.j;
        int iOrdinal = rq7Var.ordinal();
        char c = ':';
        boolean zD = false;
        int iB = -1;
        if (iOrdinal == 0) {
            boolean zD2 = b2Var.D();
            while (true) {
                boolean zD3 = b2Var.d();
                ya7 ya7Var = this.o;
                if (!zD3) {
                    if (!zD2) {
                        if (ya7Var == null) {
                            break;
                        }
                        iB = ya7Var.b();
                        break;
                    }
                    zsk.L(b2Var, "object");
                    throw null;
                }
                String strG = b2Var.g();
                b2Var.l(c);
                ha7 ha7Var = this.i;
                int I = ual.I(i9eVar, ha7Var, strG);
                if (I != -3) {
                    if (ya7Var != null) {
                        ya7Var.a(I);
                    }
                    iB = I;
                    break;
                }
                if (!ual.L(ha7Var, i9eVar)) {
                    m37 m37Var = this.n;
                    if (m37Var == null || !e77.i(m37Var.a, strG)) {
                        int i = vb7Var.e;
                        int[] iArr = vb7Var.d;
                        if (iArr[i] == -2) {
                            iArr[i] = -1;
                            i--;
                            vb7Var.e = i;
                        }
                        if (i != -1) {
                            vb7Var.e = i - 1;
                        }
                        b2Var.s(xcg.a1(b2Var.C(0, b2Var.t), strG, 0, 6), bjb.h('\'', "Encountered an unknown key '", strG), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.");
                        throw null;
                    }
                    m37Var.a = null;
                }
                ArrayList arrayList = new ArrayList();
                byte bY = b2Var.y();
                if (bY == 8 || bY == 6) {
                    while (true) {
                        byte bY2 = b2Var.y();
                        if (bY2 == 1) {
                            b2Var.g();
                        } else {
                            if (bY2 == 8 || bY2 == 6) {
                                arrayList.add(Byte.valueOf(bY2));
                            } else if (bY2 == 9) {
                                if (((Number) ql2.S0(arrayList)).byteValue() != 8) {
                                    b2.t(b2Var, "found ] instead of }", 0, null, 6);
                                    throw null;
                                }
                                vl2.A0(arrayList);
                            } else if (bY2 == 7) {
                                if (((Number) ql2.S0(arrayList)).byteValue() != 6) {
                                    b2.t(b2Var, "found } instead of ]", 0, null, 6);
                                    throw null;
                                }
                                vl2.A0(arrayList);
                            } else if (bY2 == 10) {
                                b2.t(b2Var, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                throw null;
                            }
                            b2Var.h();
                            if (arrayList.size() == 0) {
                                break;
                            }
                        }
                    }
                } else {
                    b2Var.p();
                }
                zD2 = b2Var.D();
                c = ':';
            }
        } else if (iOrdinal != 2) {
            boolean zD4 = b2Var.D();
            if (b2Var.d()) {
                int i2 = this.m;
                if (i2 != -1 && !zD4) {
                    b2.t(b2Var, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                iB = i2 + 1;
                this.m = iB;
            } else if (zD4) {
                zsk.L(b2Var, "array");
                throw null;
            }
        } else {
            int i3 = this.m;
            boolean z = i3 % 2 != 0;
            if (!z) {
                b2Var.l(':');
            } else if (i3 != -1) {
                zD = b2Var.D();
            }
            if (b2Var.d()) {
                if (z) {
                    int i4 = this.m;
                    int i5 = b2Var.t;
                    if (i4 == -1) {
                        if (zD) {
                            b2.t(b2Var, "Unexpected leading comma", i5, null, 4);
                            throw null;
                        }
                    } else if (!zD) {
                        b2.t(b2Var, "Expected comma after the key-value pair", i5, null, 4);
                        throw null;
                    }
                }
                iB = this.m + 1;
                this.m = iB;
            } else if (zD) {
                zsk.L(b2Var, "object");
                throw null;
            }
        }
        if (rq7Var != rq7.MAP) {
            vb7Var.d[vb7Var.e] = iB;
        }
        return iB;
    }

    @Override // defpackage.tmb
    public final wa7 m() {
        return new qc7(this.i.a, this.k).a();
    }

    @Override // defpackage.leg, defpackage.jv3
    public final int p() {
        b2 b2Var = this.k;
        long jM = b2Var.m();
        int i = (int) jM;
        if (jM == i) {
            return i;
        }
        b2.t(b2Var, "Failed to parse int for input '" + jM + '\'', 0, null, 6);
        throw null;
    }

    @Override // defpackage.leg, defpackage.jv3
    public final jv3 r(i9e i9eVar) {
        i9eVar.getClass();
        return wbg.a(i9eVar) ? new ta7(this.k, this.i) : this;
    }

    @Override // defpackage.leg, defpackage.h13
    public final Object s(i9e i9eVar, int i, id7 id7Var, Object obj) {
        vb7 vb7Var = (vb7) this.k.v;
        i9eVar.getClass();
        id7Var.getClass();
        boolean z = this.j == rq7.MAP && (i & 1) == 0;
        if (z) {
            int[] iArr = vb7Var.d;
            int i2 = vb7Var.e;
            if (iArr[i2] == -2) {
                vb7Var.c[i2] = ya6.C;
            }
        }
        Object objE = e(id7Var);
        if (z) {
            int[] iArr2 = vb7Var.d;
            int i3 = vb7Var.e;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                vb7Var.e = i4;
                if (i4 == vb7Var.c.length) {
                    vb7Var.b();
                }
            }
            Object[] objArr = vb7Var.c;
            int i5 = vb7Var.e;
            objArr[i5] = vb7Var.b ? objE : g.K;
            vb7Var.d[i5] = -2;
        }
        return objE;
    }

    @Override // defpackage.leg, defpackage.jv3
    public final String u() {
        return this.k.n();
    }

    @Override // defpackage.leg, defpackage.jv3
    public final int v(i9e i9eVar) {
        i9eVar.getClass();
        b2 b2Var = this.k;
        return ual.J(i9eVar, this.i, b2Var.n(), " at path ".concat(((vb7) b2Var.v).a()));
    }

    @Override // defpackage.leg, defpackage.jv3
    public final long w() {
        return this.k.m();
    }

    @Override // defpackage.leg, defpackage.jv3
    public final boolean x() {
        boolean z;
        ya7 ya7Var = this.o;
        if (!(ya7Var != null ? ya7Var.b : false)) {
            b2 b2Var = this.k;
            int iA = b2Var.A(b2Var.B());
            int length = b2Var.v().length() - iA;
            if (length >= 4 && iA != -1) {
                int i = 0;
                while (true) {
                    if (i >= 4) {
                        if (length <= 4 || ick.C(b2Var.v().charAt(iA + 4)) != 0) {
                            b2Var.t = iA + 4;
                            z = true;
                            break;
                        }
                    } else if ("null".charAt(i) == b2Var.v().charAt(iA + i)) {
                        i++;
                    }
                    z = false;
                    break;
                }
            } else {
                z = false;
                break;
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }
}
