package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class egi {
    public final y3h a;
    public uq3 b;
    public final bgd c;
    public final xq3 d;
    public final m14 e;
    public final m14 f;
    public final f4b g;

    public egi(y3h y3hVar, uq3 uq3Var, bgd bgdVar, xq3 xq3Var) {
        this.a = y3hVar;
        this.b = uq3Var;
        this.c = bgdVar;
        this.d = xq3Var;
        this.e = xq3Var != null ? gzf.a(new uch((Object) this, (Object) xq3Var, (byte) 1)) : null;
        this.f = bgdVar != null ? gzf.a(new uch((Object) this, (Object) bgdVar, (byte) 2)) : null;
        g9j g9jVar = g9j.q;
        this.g = tl8.B(new q7e(g9jVar, g9jVar));
    }

    public static void k(egi egiVar, CharSequence charSequence, boolean z, boolean z2, int i) {
        boolean z3 = (i & 2) == 0;
        l1h l1hVar = (i & 4) != 0 ? l1h.q : l1h.t;
        boolean z4 = (i & 8) != 0 ? true : z;
        boolean z5 = (i & 16) != 0 ? false : z2;
        y3h y3hVar = egiVar.a;
        uq3 uq3Var = egiVar.b;
        y3hVar.b.a().r();
        q0h q0hVar = y3hVar.b;
        if (z3) {
            q0hVar.f(null);
        }
        long j = q0hVar.y;
        q0h.d(q0hVar, h5h.g(j), h5h.f(j), charSequence, 0, z5, 24);
        int length = charSequence.length() + h5h.g(j);
        q6e.S(q0hVar, length, length);
        egiVar.o(q0hVar);
        y3hVar.b(uq3Var, z4, l1hVar);
        y3hVar.f(true);
        y3hVar.e(y3hVar.b.w);
    }

    public static void l(egi egiVar, String str, long j, boolean z, boolean z2, int i) {
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        boolean z3 = z2;
        y3h y3hVar = egiVar.a;
        uq3 uq3Var = egiVar.b;
        y3hVar.b.a().r();
        q0h q0hVar = y3hVar.b;
        long jH = egiVar.h(j);
        q0h.d(q0hVar, h5h.g(jH), h5h.f(jH), str, 0, z3, 24);
        int length = str.length() + h5h.g(jH);
        q6e.S(q0hVar, length, length);
        egiVar.o(q0hVar);
        y3hVar.b(uq3Var, z, l1h.q);
        y3hVar.f(true);
        y3hVar.e(y3hVar.b.w);
    }

    public final void a() {
        uq3 uq3Var = this.b;
        y3h y3hVar = this.a;
        y3hVar.b.a().r();
        q0h q0hVar = y3hVar.b;
        int iF = h5h.f(q0hVar.y);
        q6e.S(q0hVar, iF, iF);
        y3hVar.b(uq3Var, true, l1h.q);
        y3hVar.f(true);
        y3hVar.e(y3hVar.b.w);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b(final ly lyVar, la3 la3Var) {
        dgi dgiVar;
        if (la3Var instanceof dgi) {
            dgiVar = (dgi) la3Var;
            int i = dgiVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                dgiVar.x = i - Integer.MIN_VALUE;
            } else {
                dgiVar = new dgi(this, la3Var);
            }
        } else {
            dgiVar = new dgi(this, la3Var);
        }
        Object obj = dgiVar.v;
        int i2 = dgiVar.x;
        if (i2 == 0) {
            d26.N(obj);
            x3h x3hVar = lyVar;
            if (this.d != null) {
                x3hVar = new x3h() { // from class: bgi
                    @Override // defpackage.x3h
                    public final void a(r0h r0hVar, r0h r0hVar2, boolean z) {
                        egi egiVar = this;
                        cgi cgiVarC = sqh.c(r0hVar, egiVar.d, egiVar.e());
                        if (cgiVarC != null) {
                            r0hVar = cgiVarC.a;
                        }
                        lyVar.a(r0hVar, egiVar.f(), z);
                    }
                };
            }
            dgiVar.x = 1;
            fy1 fy1Var = new fy1(1, ayc.J(dgiVar));
            fy1Var.w();
            this.a.h.b(x3hVar);
            fy1Var.y(new pyd(this, x3hVar, (byte) 22));
            if (fy1Var.t() == jc3.q) {
                return;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            d26.N(obj);
        }
        qp3.j();
    }

    public final void c(boolean z) {
        uq3 uq3Var = this.b;
        y3h y3hVar = this.a;
        y3hVar.b.a().r();
        q0h q0hVar = y3hVar.b;
        q0h.d(q0hVar, h5h.g(q0hVar.y), h5h.f(q0hVar.y), "", 0, z, 24);
        int iG = h5h.g(q0hVar.y);
        q6e.S(q0hVar, iG, iG);
        o(q0hVar);
        y3hVar.b(uq3Var, true, l1h.t);
        y3hVar.f(true);
        y3hVar.e(y3hVar.b.w);
    }

    public final r0h d() {
        cgi cgiVar;
        m14 m14Var = this.e;
        return (m14Var == null || (cgiVar = (cgi) m14Var.getValue()) == null) ? this.a.c() : cgiVar.a;
    }

    public final q7e e() {
        return (q7e) this.g.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof egi) {
            egi egiVar = (egi) obj;
            if (this.a == egiVar.a && e77.i(this.c, egiVar.c)) {
                return e77.i(this.d, egiVar.d);
            }
        }
        return false;
    }

    public final r0h f() {
        cgi cgiVar;
        m14 m14Var = this.f;
        return (m14Var == null || (cgiVar = (cgi) m14Var.getValue()) == null) ? d() : cgiVar.a;
    }

    public final long g(int i) {
        cgi cgiVar;
        cgi cgiVar2;
        ni1 ni1Var = null;
        m14 m14Var = this.e;
        ni1 ni1Var2 = (m14Var == null || (cgiVar2 = (cgi) m14Var.getValue()) == null) ? null : cgiVar2.b;
        m14 m14Var2 = this.f;
        if (m14Var2 != null && (cgiVar = (cgi) m14Var2.getValue()) != null) {
            ni1Var = cgiVar.b;
        }
        long jA = ni1Var != null ? ni1Var.a(i, false) : ual.c(i, i);
        return ni1Var2 != null ? sqh.z(jA, ni1Var2) : jA;
    }

    public final long h(long j) {
        cgi cgiVar;
        cgi cgiVar2;
        ni1 ni1Var = null;
        m14 m14Var = this.e;
        ni1 ni1Var2 = (m14Var == null || (cgiVar2 = (cgi) m14Var.getValue()) == null) ? null : cgiVar2.b;
        m14 m14Var2 = this.f;
        if (m14Var2 != null && (cgiVar = (cgi) m14Var2.getValue()) != null) {
            ni1Var = cgiVar.b;
        }
        if (ni1Var != null) {
            j = sqh.z(j, ni1Var);
        }
        return ni1Var2 != null ? sqh.z(j, ni1Var2) : j;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        bgd bgdVar = this.c;
        int iHashCode2 = (iHashCode + (bgdVar != null ? bgdVar.hashCode() : 0)) * 31;
        xq3 xq3Var = this.d;
        return iHashCode2 + (xq3Var != null ? xq3Var.hashCode() : 0);
    }

    public final long i(long j) {
        cgi cgiVar;
        cgi cgiVar2;
        m14 m14Var = this.e;
        ni1 ni1Var = (m14Var == null || (cgiVar2 = (cgi) m14Var.getValue()) == null) ? null : cgiVar2.b;
        m14 m14Var2 = this.f;
        ni1 ni1Var2 = (m14Var2 == null || (cgiVar = (cgi) m14Var2.getValue()) == null) ? null : cgiVar.b;
        if (ni1Var != null) {
            j = sqh.A(j, ni1Var, null);
        }
        return ni1Var2 != null ? sqh.A(j, ni1Var2, e()) : j;
    }

    public final void j(CharSequence charSequence) {
        uq3 uq3Var = this.b;
        y3h y3hVar = this.a;
        y3hVar.b.a().r();
        q0h q0hVar = y3hVar.b;
        q0hVar.c(0, q0hVar.u.length(), "");
        q0hVar.append(charSequence.toString());
        o(q0hVar);
        y3hVar.b(uq3Var, true, l1h.q);
        y3hVar.f(true);
        y3hVar.e(y3hVar.b.w);
    }

    public final void m(long j) {
        n(h(j));
    }

    public final void n(long j) {
        uq3 uq3Var = this.b;
        y3h y3hVar = this.a;
        y3hVar.b.a().r();
        q0h q0hVar = y3hVar.b;
        int i = h5h.c;
        q6e.S(q0hVar, (int) (j >> 32), (int) (j & 4294967295L));
        y3hVar.b(uq3Var, true, l1h.q);
        y3hVar.f(true);
        y3hVar.e(y3hVar.b.w);
    }

    public final void o(q0h q0hVar) {
        if (((h4a) q0hVar.a().t).u <= 0 || !h5h.d(q0hVar.y)) {
            return;
        }
        g9j g9jVar = g9j.q;
        this.g.setValue(new q7e(g9jVar, g9jVar));
    }

    public final String toString() {
        return "TransformedTextFieldState(textFieldState=" + this.a + ", outputTransformation=" + this.d + ", outputTransformedText=" + this.e + ", codepointTransformation=" + this.c + ", codepointTransformedText=" + this.f + ", outputText=\"" + ((Object) d()) + "\", visualText=\"" + ((Object) f()) + "\")";
    }
}
