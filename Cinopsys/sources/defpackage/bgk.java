package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bgk {
    public static final List a = bn1.O(Float.valueOf(0.5f), Float.valueOf(0.68f), Float.valueOf(0.84f), Float.valueOf(1.0f));

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final mx6 mx6Var, nz1 nz1Var, final long j, Float f, sr9 sr9Var, final List list, final u47 u47Var, uu5 uu5Var, int i) {
        uu5Var.k0(1358519165);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.e(nz1Var.ordinal()) ? 32 : 16) | (uu5Var.f(j) ? 256 : 128) | (uu5Var.g(f) ? 2048 : 1024) | (uu5Var.g(list) ? 131072 : 65536) | (uu5Var.i(u47Var) ? 1048576 : 524288);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            final long j2 = nz1Var == nz1.q ? 1297036692682702848L : 1513209470501519360L;
            final int iB = (((k0) mx6Var).b() + 6) / 7;
            float fFloatValue = (936.0f - ((iB - 1) * 6.0f)) / iB;
            if (f != null) {
                fFloatValue = f.floatValue();
            }
            final float f2 = fFloatValue;
            float f3 = list.isEmpty() ? 0.0f : 48.0f;
            sr9 sr9VarH = ttf.h(ttf.f(sr9Var, 1.0f), ((((f2 + 6.0f) * 7.0f) + f3) - 6.0f) + 0.0f);
            boolean zE = uu5Var.e(iB) | ((i2 & 458752) == 131072) | ((i2 & 14) == 4) | uu5Var.d(f3) | uu5Var.d(f2) | uu5Var.f(j2) | ((i2 & 896) == 256) | uu5Var.i(u47Var);
            Object objT = uu5Var.T();
            if (zE || objT == a13.a) {
                final float f4 = f3;
                objT = new gt5() { // from class: agk
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        int i3;
                        char c;
                        int i4;
                        ph4 ph4Var = (ph4) obj;
                        ph4Var.getClass();
                        char c2 = ' ';
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32));
                        int i5 = iB;
                        float f5 = 6.0f;
                        float f6 = (fIntBitsToFloat - ((i5 - 1) * 6.0f)) / i5;
                        int i6 = 0;
                        boolean z = ph4Var.getLayoutDirection() == eh7.t;
                        for (k3b k3bVar : list) {
                            int iIntValue = ((Number) k3bVar.q).intValue();
                            u4h u4hVar = (u4h) k3bVar.t;
                            float fIntBitsToFloat2 = (f6 + 6.0f) * (iIntValue / 7);
                            if (z) {
                                fIntBitsToFloat2 = (Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - fIntBitsToFloat2) - ((int) (u4hVar.c >> 32));
                            }
                            nal.k(ph4Var, u4hVar, 0L, ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32, 0.0f, null, 250);
                        }
                        int i7 = 0;
                        for (Object obj2 : mx6Var) {
                            int i8 = i7 + 1;
                            if (i7 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            int iIntValue2 = ((Number) obj2).intValue();
                            float f7 = f6 + f5;
                            float fIntBitsToFloat3 = (i7 / 7) * f7;
                            if (z) {
                                fIntBitsToFloat3 = (Float.intBitsToFloat((int) (ph4Var.i() >> c2)) - fIntBitsToFloat3) - f6;
                            }
                            float f8 = fIntBitsToFloat3;
                            float f9 = f2;
                            float f10 = f9 + f5;
                            float f11 = ((i7 % 7) * f10) + f4;
                            long j3 = j2;
                            long j4 = j;
                            if (iIntValue2 == -1) {
                                i3 = i6;
                                c = c2;
                                i4 = i7;
                                ph4.H(ph4Var, j3, (((long) Float.floatToRawIntBits(f8 + 1.5f)) << c) | (((long) Float.floatToRawIntBits(f11 + 1.5f)) & 4294967295L), (((long) Float.floatToRawIntBits(f6 - 3.0f)) << c) | (((long) Float.floatToRawIntBits(f9 - 3.0f)) & 4294967295L), 4665729215042158592L, new gdg(3.0f, 0.0f, 0, 0, null, 30), 0.0f, 224);
                            } else if (iIntValue2 != 0) {
                                c = c2;
                                i4 = i7;
                                i3 = 0;
                                ph4.H(ph4Var, wl2.c(((Number) bgk.a.get(zsk.u(iIntValue2 - 1, i6, 3))).floatValue(), j4), (((long) Float.floatToRawIntBits(f8)) << c2) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f6)) << c) | (((long) Float.floatToRawIntBits(f9)) & 4294967295L), 4679240013927415808L, null, 0.0f, 240);
                            } else {
                                i3 = i6;
                                c = c2;
                                i4 = i7;
                                ph4.H(ph4Var, j3, (((long) Float.floatToRawIntBits(f8)) << c) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), (((long) Float.floatToRawIntBits(f6)) << c) | (((long) Float.floatToRawIntBits(f9)) & 4294967295L), 4679240013927415808L, null, 0.0f, 240);
                            }
                            u47 u47Var2 = u47Var;
                            if (u47Var2 != null && u47Var2.b(i4)) {
                                ph4.H(ph4Var, j4, (((long) Float.floatToRawIntBits(f11 - 3.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(f8 - 3.0f)) << c), (((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (((long) Float.floatToRawIntBits(f7)) << c), 4695002612626882560L, new gdg(3.0f, 0.0f, 0, 0, null, 30), 0.0f, 224);
                            }
                            i6 = i3;
                            i7 = i8;
                            c2 = c;
                            f5 = 6.0f;
                        }
                        return woi.a;
                    }
                };
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarH, (gt5) objT, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gl1(mx6Var, nz1Var, j, f, sr9Var, list, u47Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(lke lkeVar, fz1 fz1Var, hke hkeVar, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        nz1 nz1Var = lkeVar.b;
        hkeVar.getClass();
        mx6 mx6Var = hkeVar.c;
        uu5Var2.k0(1663581562);
        int i2 = i | (uu5Var2.g(lkeVar) ? 4 : 2) | (uu5Var2.g(fz1Var) ? 32 : 16) | (uu5Var2.g(hkeVar) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            d17 d17VarW = dq4.w(nz1Var);
            vub vubVarP = fke.p(lkeVar, fz1Var);
            kn5 kn5Var = cki.a;
            t5h t5hVarO = fke.o(new t5h(d17VarW.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 45.0f, po5.y);
            int iB = ((k0) mx6Var).b() - 184;
            if (iB < 0) {
                iB = 0;
            }
            List listO = bn1.O(mx6Var.subList(0, iB), mx6Var.subList(iB, ((k0) mx6Var).b()));
            List listO2 = bn1.O(0, Integer.valueOf(iB));
            c5h c5hVarS = zsk.S(0, 1, uu5Var2);
            t5h t5hVarO2 = fke.o(new t5h(d17VarW.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 32.0f, 40.0f, po5.z);
            sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), g9h.n(nz1Var), qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            fke.f(lkeVar, fz1Var, vubVarP, 0L, uu5Var2, i2 & 126, 8);
            g9h.e(vubVarP, null, false, ul8.N(1027981515, new vs5(lkeVar, fz1Var, d17VarW, listO, hkeVar, kn5Var, t5hVarO, listO2, c5hVarS, t5hVarO2), uu5Var2), uu5Var2, 3072, 6);
            uu5Var2 = uu5Var;
            fke.d(lkeVar, vubVarP.c, d17VarW.b, null, uu5Var2, i2 & 14, 8);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ybg(lkeVar, fz1Var, hkeVar, i, (byte) 24);
        }
    }
}
