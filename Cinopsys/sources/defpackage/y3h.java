package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class y3h {
    public final oj8 a;
    public q0h b;
    public final f4b c;
    public final f4b d;
    public final f4b e;
    public final f4b f;
    public final z8a g;
    public final h4a h;

    public y3h(String str, long j, oj8 oj8Var, b4h b4hVar) {
        this.a = oj8Var;
        this.b = new q0h(new r0h(str, ual.s(str.length(), j), null, null, null, null, b4hVar, 60), null, null, null, 14);
        Boolean bool = Boolean.FALSE;
        this.c = tl8.B(bool);
        this.d = tl8.B(new r0h(str, j, null, null, null, null, b4hVar, 60));
        this.e = tl8.B(bool);
        this.f = tl8.B(bool);
        this.g = new z8a(this, (byte) 12);
        this.h = new h4a(0, new x3h[16]);
    }

    public final void a(q0h q0hVar) {
        boolean z = ((h4a) q0hVar.a().t).u > 0;
        boolean z2 = !h5h.c(q0hVar.y, this.b.y);
        boolean z3 = !e77.i(q0hVar.v, this.b.v);
        if (z) {
            d(c(), q0h.h(q0hVar, 0L, null, 15), q0hVar.a(), l1h.t);
        }
        g(q0hVar, z, z2, z3);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0157 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0159  */
    /* JADX WARN: Code duplicated, block: B:49:0x0167  */
    /* JADX WARN: Code duplicated, block: B:52:0x0180  */
    /* JADX WARN: Code duplicated, block: B:53:0x0191  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x01af  */
    public final void b(uq3 uq3Var, boolean z, l1h l1hVar) {
        b4h b4hVar;
        u5h u5hVar;
        l47 l47Var;
        l47 l47Var2;
        p3a p3aVar;
        e3a e3aVar;
        r0h r0hVarC = c();
        if (((h4a) this.b.a().t).u == 0 && h5h.c(r0hVarC.v, this.b.y)) {
            if (e77.i(r0hVarC.w, this.b.z) && e77.i(r0hVarC.x, this.b.B) && e77.i(r0hVarC.q, this.b.A)) {
                return;
            }
            r0h r0hVarC2 = c();
            String string = this.b.u.toString();
            q0h q0hVar = this.b;
            long j = q0hVar.y;
            h5h h5hVar = q0hVar.z;
            h(r0hVarC2, new r0h(string, j, h5hVar, q0hVar.B, a7e.M0(h5hVar, q0hVar.A), null, r0hVarC.t, 32), z);
            return;
        }
        boolean z2 = false;
        boolean z3 = ((h4a) this.b.a().t).u != 0;
        String string2 = this.b.u.toString();
        q0h q0hVar2 = this.b;
        long j2 = q0hVar2.y;
        h5h h5hVar2 = q0hVar2.z;
        r0h r0hVar = new r0h(string2, j2, h5hVar2, q0hVar2.B, a7e.M0(h5hVar2, q0hVar2.A), null, a7e.U0(this.b), 32);
        if (uq3Var == null) {
            if (z3 && z) {
                z2 = true;
            }
            h(r0hVarC, r0hVar, z2);
            d(r0hVarC, r0hVar, this.b.a(), l1hVar);
            return;
        }
        q0h q0hVar3 = new q0h(r0hVar, this.b.a(), r0hVarC, null, 8);
        Locale locale = uq3Var.d;
        gt5 gt5Var = uq3Var.e;
        l42 l42Var = q0hVar3.u;
        int length = l42Var.length();
        String str = uq3Var.a.c;
        if (length <= str.length()) {
            int i = 0;
            while (true) {
                if (i >= l42Var.length()) {
                    CharSequence charSequenceY1 = xcg.y1(l42Var);
                    if (charSequenceY1.length() < str.length()) {
                        gt5Var.j(null);
                    } else {
                        dv1 dv1VarJ = uq3Var.b.j(charSequenceY1.toString(), str, locale);
                        gt5Var.j((uq3Var.c.a(dv1VarJ, locale).length() != 0 || dv1VarJ == null) ? null : Long.valueOf(dv1VarJ.v));
                    }
                } else if (Character.isDigit(l42Var.charAt(i))) {
                    i++;
                } else {
                    int length2 = l42Var.length();
                    r0h r0hVar2 = q0hVar3.q;
                    CharSequence charSequence = r0hVar2.u;
                    b4hVar = r0hVar2.t;
                    q0hVar3.c(0, length2, charSequence.toString());
                    q0hVar3.g(r0hVar2.v);
                    q0hVar3.a().r();
                    u5hVar = q0hVar3.v;
                    if (b4hVar != null) {
                        if (u5hVar == null) {
                            u5hVar = new u5h((u5h) null, 3);
                            q0hVar3.v = u5hVar;
                        }
                        u5h u5hVar2 = b4hVar.a;
                        if (!u5hVar.d) {
                            m17.c("This buffer is immutable");
                        }
                        u5hVar.b = u5hVar2.b;
                        u5hVar.c = u5hVar2.c;
                        l47Var = u5hVar.a;
                        l47Var2 = u5hVar2.a;
                        p3aVar = l47Var.a;
                        e3aVar = l47Var.b;
                        if (l47Var2.c == 0) {
                            l47Var.c = 0;
                            e3aVar.f(4, e3aVar.b);
                            p3a p3aVar2 = l47Var.a;
                            p3aVar2.n(1, p3aVar2.b);
                            l47Var.e = 0;
                        } else {
                            e3aVar.b = 0;
                            e3aVar.b(0, l47Var2.b);
                            p3aVar.e();
                            p3aVar.c(l47Var2.a);
                            l47Var.c = l47Var2.c;
                            l47Var.e = l47Var2.e;
                            l47Var.d = l47Var2.d;
                        }
                    } else if (u5hVar != null) {
                        l47 l47Var3 = u5hVar.a;
                        l47Var3.c = 0;
                        e3a e3aVar2 = l47Var3.b;
                        e3aVar2.f(4, e3aVar2.b);
                        p3a p3aVar3 = l47Var3.a;
                        p3aVar3.n(1, p3aVar3.b);
                        l47Var3.e = 0;
                    }
                }
            }
        } else {
            int length3 = l42Var.length();
            r0h r0hVar3 = q0hVar3.q;
            CharSequence charSequence2 = r0hVar3.u;
            b4hVar = r0hVar3.t;
            q0hVar3.c(0, length3, charSequence2.toString());
            q0hVar3.g(r0hVar3.v);
            q0hVar3.a().r();
            u5hVar = q0hVar3.v;
            if (b4hVar != null) {
                if (u5hVar == null) {
                    u5hVar = new u5h((u5h) null, 3);
                    q0hVar3.v = u5hVar;
                }
                u5h u5hVar3 = b4hVar.a;
                if (!u5hVar.d) {
                    m17.c("This buffer is immutable");
                }
                u5hVar.b = u5hVar3.b;
                u5hVar.c = u5hVar3.c;
                l47Var = u5hVar.a;
                l47Var2 = u5hVar3.a;
                p3aVar = l47Var.a;
                e3aVar = l47Var.b;
                if (l47Var2.c == 0) {
                    l47Var.c = 0;
                    e3aVar.f(4, e3aVar.b);
                    p3a p3aVar4 = l47Var.a;
                    p3aVar4.n(1, p3aVar4.b);
                    l47Var.e = 0;
                } else {
                    e3aVar.b = 0;
                    e3aVar.b(0, l47Var2.b);
                    p3aVar.e();
                    p3aVar.c(l47Var2.a);
                    l47Var.c = l47Var2.c;
                    l47Var.e = l47Var2.e;
                    l47Var.d = l47Var2.d;
                }
            } else if (u5hVar != null) {
                l47 l47Var4 = u5hVar.a;
                l47Var4.c = 0;
                e3a e3aVar3 = l47Var4.b;
                e3aVar3.f(4, e3aVar3.b);
                p3a p3aVar5 = l47Var4.a;
                p3aVar5.n(1, p3aVar5.b);
                l47Var4.e = 0;
            }
        }
        boolean zS0 = edg.s0(l42Var, r0hVar);
        boolean z4 = !zS0;
        boolean zC = h5h.c(q0hVar3.y, r0hVar.v);
        boolean z5 = !zC;
        u5h u5hVar4 = q0hVar3.v;
        b4h b4hVar2 = r0hVar.t;
        boolean zI = e77.i(u5hVar4, b4hVar2 != null ? b4hVar2.a : null);
        boolean z6 = !zI;
        if (zS0 && zC && zI) {
            h(r0hVarC, q0h.h(q0hVar3, 0L, r0hVar.w, 13), z);
        } else {
            g(q0hVar3, z4, z5, z6);
        }
        d(r0hVarC, c(), q0hVar3.a(), l1hVar);
    }

    public final r0h c() {
        return (r0h) this.d.getValue();
    }

    public final void d(r0h r0hVar, r0h r0hVar2, j27 j27Var, l1h l1hVar) {
        int iOrdinal = l1hVar.ordinal();
        oj8 oj8Var = this.a;
        if (iOrdinal == 0) {
            h6e.z0(oj8Var, r0hVar, r0hVar2, j27Var, true);
            return;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                h6e.z0(oj8Var, r0hVar, r0hVar2, j27Var, false);
                return;
            } else {
                qp3.c();
                return;
            }
        }
        ((f4b) oj8Var.u).setValue(null);
        joi joiVar = (joi) oj8Var.t;
        joiVar.b.clear();
        joiVar.c.clear();
    }

    public final void e(boolean z) {
        this.f.setValue(Boolean.valueOf(z));
    }

    public final void f(boolean z) {
        this.e.setValue(Boolean.valueOf(z));
    }

    public final void g(q0h q0hVar, boolean z, boolean z2, boolean z3) {
        r0h r0hVarH = q0h.h(this.b, 0L, null, 15);
        if (z || z3) {
            this.b = new q0h(new r0h(q0hVar.u.toString(), q0hVar.y, null, null, null, null, a7e.U0(q0hVar), 60), null, null, null, 14);
        } else if (z2) {
            q0h q0hVar2 = this.b;
            long j = q0hVar.y;
            int i = h5h.c;
            q0hVar2.g(ual.c((int) (j >> 32), (int) (j & 4294967295L)));
        }
        if (z || z2 || !e77.i(r0hVarH.w, q0hVar.z)) {
            this.b.f(null);
        }
        h(r0hVarH, q0h.h(this.b, 0L, null, 15), true);
    }

    public final void h(r0h r0hVar, r0h r0hVar2, boolean z) {
        this.d.setValue(r0hVar2);
        h4a h4aVar = this.h;
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            ((x3h) objArr[i2]).a(r0hVar, r0hVar2, (!z || edg.s0(r0hVar.u, r0hVar2) || r0hVar.w == null) ? false : true);
        }
        f(false);
    }

    public final String toString() {
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            return "TextFieldState(selection=" + h5h.i(c().v) + ", text=\"" + ((Object) c().u) + "\")";
        } finally {
            xw2.x(syfVarR, syfVarU, gt5VarE);
        }
    }
}
