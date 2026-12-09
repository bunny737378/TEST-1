package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hj2 {
    public int a;
    public int b;
    public int c;
    public final Object d;

    public hj2(gj2 gj2Var) {
        this.c = 0;
        byte[] bArr = m67.a;
        if (gj2Var == null) {
            vbd.s("input");
            throw null;
        }
        this.d = gj2Var;
        gj2Var.c = this;
    }

    public static final void V(int i) throws vok {
        if ((i & 3) == 0) {
            return;
        }
        vbd.v("Failed to parse the message.");
    }

    public static final void W(int i) throws vok {
        if ((i & 7) == 0) {
            return;
        }
        vbd.v("Failed to parse the message.");
    }

    public final void A(sok sokVar) throws vok {
        int iJ;
        int iJ2;
        gj2 gj2Var = (gj2) this.d;
        boolean z = sokVar instanceof yok;
        int i = this.a;
        if (z) {
            yok yokVar = (yok) sokVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vbd.u();
                    return;
                }
                int iC = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC) {
                    yokVar.f(gj2Var.P());
                }
                U(iC);
                return;
            }
            do {
                yokVar.f(gj2Var.P());
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ2 = gj2Var.J();
                }
            } while (iJ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vbd.u();
                    return;
                }
                int iC2 = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC2) {
                    sokVar.add(Long.valueOf(gj2Var.P()));
                }
                U(iC2);
                return;
            }
            do {
                sokVar.add(Long.valueOf(gj2Var.P()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
            iJ2 = iJ;
        }
        this.c = iJ2;
    }

    public final void B(sok sokVar) throws vok {
        int iJ;
        int iJ2;
        gj2 gj2Var = (gj2) this.d;
        boolean z = sokVar instanceof hok;
        int i = this.a;
        if (z) {
            hok hokVar = (hok) sokVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vbd.u();
                    return;
                }
                int iC = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC) {
                    hokVar.f(gj2Var.Q());
                }
                U(iC);
                return;
            }
            do {
                hokVar.f(gj2Var.Q());
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ2 = gj2Var.J();
                }
            } while (iJ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vbd.u();
                    return;
                }
                int iC2 = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC2) {
                    sokVar.add(Integer.valueOf(gj2Var.Q()));
                }
                U(iC2);
                return;
            }
            do {
                sokVar.add(Integer.valueOf(gj2Var.Q()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
            iJ2 = iJ;
        }
        this.c = iJ2;
    }

    public final void C(sok sokVar) throws vok {
        int iJ;
        int iJ2;
        gj2 gj2Var = (gj2) this.d;
        boolean z = sokVar instanceof yok;
        int i = this.a;
        if (z) {
            yok yokVar = (yok) sokVar;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    vbd.u();
                    return;
                }
                int iY = gj2Var.Y();
                W(iY);
                int iC = gj2Var.C() + iY;
                while (gj2Var.C() < iC) {
                    yokVar.f(gj2Var.R());
                }
                U(iC);
                return;
            }
            do {
                yokVar.f(gj2Var.R());
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ2 = gj2Var.J();
                }
            } while (iJ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    vbd.u();
                    return;
                }
                int iY2 = gj2Var.Y();
                W(iY2);
                int iC2 = gj2Var.C() + iY2;
                while (gj2Var.C() < iC2) {
                    sokVar.add(Long.valueOf(gj2Var.R()));
                }
                U(iC2);
                return;
            }
            do {
                sokVar.add(Long.valueOf(gj2Var.R()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
            iJ2 = iJ;
        }
        this.c = iJ2;
    }

    public final void D(sok sokVar) throws vok {
        int iJ;
        gj2 gj2Var = (gj2) this.d;
        boolean z = sokVar instanceof hok;
        int i = this.a;
        if (z) {
            hok hokVar = (hok) sokVar;
            int i2 = i & 7;
            if (i2 == 2) {
                int iY = gj2Var.Y();
                V(iY);
                int iC = gj2Var.C() + iY;
                while (gj2Var.C() < iC) {
                    hokVar.f(gj2Var.S());
                }
                U(iC);
                return;
            }
            if (i2 != 5) {
                vbd.u();
                return;
            }
            do {
                hokVar.f(gj2Var.S());
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iY2 = gj2Var.Y();
                V(iY2);
                int iC2 = gj2Var.C() + iY2;
                while (gj2Var.C() < iC2) {
                    sokVar.add(Integer.valueOf(gj2Var.S()));
                }
                U(iC2);
                return;
            }
            if (i3 != 5) {
                vbd.u();
                return;
            }
            do {
                sokVar.add(Integer.valueOf(gj2Var.S()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
        }
        this.c = iJ;
    }

    public final void E(sok sokVar) throws vok {
        int iJ;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                sokVar.add(Boolean.valueOf(gj2Var.T()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
            this.c = iJ;
            return;
        }
        if (i != 2) {
            vbd.u();
            return;
        }
        int iC = gj2Var.C() + gj2Var.Y();
        while (gj2Var.C() < iC) {
            sokVar.add(Boolean.valueOf(gj2Var.T()));
        }
        U(iC);
    }

    public final void F(sok sokVar, boolean z) throws uok {
        String strU;
        int iJ;
        gj2 gj2Var = (gj2) this.d;
        if ((this.a & 7) != 2) {
            vbd.u();
            return;
        }
        do {
            if (z) {
                Q(2);
                strU = gj2Var.V();
            } else {
                Q(2);
                strU = gj2Var.U();
            }
            sokVar.add(strU);
            if (gj2Var.B()) {
                return;
            } else {
                iJ = gj2Var.J();
            }
        } while (iJ == this.a);
        this.c = iJ;
    }

    public final void G(sok sokVar, mpk mpkVar, aok aokVar) throws vok {
        int iJ;
        int i = this.a;
        if ((i & 7) != 2) {
            vbd.u();
            return;
        }
        do {
            gok gokVarA = mpkVar.a();
            R(gokVarA, mpkVar, aokVar);
            mpkVar.c(gokVarA);
            sokVar.add(gokVarA);
            gj2 gj2Var = (gj2) this.d;
            if (gj2Var.B() || this.c != 0) {
                return;
            } else {
                iJ = gj2Var.J();
            }
        } while (iJ == i);
        this.c = iJ;
    }

    public final void H(sok sokVar, mpk mpkVar, aok aokVar) throws uok {
        int iJ;
        int i = this.a;
        if ((i & 7) != 3) {
            vbd.u();
            return;
        }
        do {
            gok gokVarA = mpkVar.a();
            S(gokVarA, mpkVar, aokVar);
            mpkVar.c(gokVarA);
            sokVar.add(gokVarA);
            gj2 gj2Var = (gj2) this.d;
            if (gj2Var.B() || this.c != 0) {
                return;
            } else {
                iJ = gj2Var.J();
            }
        } while (iJ == i);
        this.c = iJ;
    }

    public final void I(sok sokVar) throws uok {
        int iJ;
        if ((this.a & 7) != 2) {
            vbd.u();
            return;
        }
        do {
            sokVar.add(Y());
            gj2 gj2Var = (gj2) this.d;
            if (gj2Var.B()) {
                return;
            } else {
                iJ = gj2Var.J();
            }
        } while (iJ == this.a);
        this.c = iJ;
    }

    public final void J(sok sokVar) throws vok {
        int iJ;
        int iJ2;
        gj2 gj2Var = (gj2) this.d;
        boolean z = sokVar instanceof hok;
        int i = this.a;
        if (z) {
            hok hokVar = (hok) sokVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vbd.u();
                    return;
                }
                int iC = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC) {
                    hokVar.f(gj2Var.Y());
                }
                U(iC);
                return;
            }
            do {
                hokVar.f(gj2Var.Y());
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ2 = gj2Var.J();
                }
            } while (iJ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vbd.u();
                    return;
                }
                int iC2 = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC2) {
                    sokVar.add(Integer.valueOf(gj2Var.Y()));
                }
                U(iC2);
                return;
            }
            do {
                sokVar.add(Integer.valueOf(gj2Var.Y()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
            iJ2 = iJ;
        }
        this.c = iJ2;
    }

    public final void K(sok sokVar) throws vok {
        int iJ;
        int iJ2;
        gj2 gj2Var = (gj2) this.d;
        boolean z = sokVar instanceof hok;
        int i = this.a;
        if (z) {
            hok hokVar = (hok) sokVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vbd.u();
                    return;
                }
                int iC = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC) {
                    hokVar.f(gj2Var.Z());
                }
                U(iC);
                return;
            }
            do {
                hokVar.f(gj2Var.Z());
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ2 = gj2Var.J();
                }
            } while (iJ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vbd.u();
                    return;
                }
                int iC2 = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC2) {
                    sokVar.add(Integer.valueOf(gj2Var.Z()));
                }
                U(iC2);
                return;
            }
            do {
                sokVar.add(Integer.valueOf(gj2Var.Z()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
            iJ2 = iJ;
        }
        this.c = iJ2;
    }

    public final void L(sok sokVar) throws vok {
        int iJ;
        gj2 gj2Var = (gj2) this.d;
        boolean z = sokVar instanceof hok;
        int i = this.a;
        if (z) {
            hok hokVar = (hok) sokVar;
            int i2 = i & 7;
            if (i2 == 2) {
                int iY = gj2Var.Y();
                V(iY);
                int iC = gj2Var.C() + iY;
                while (gj2Var.C() < iC) {
                    hokVar.f(gj2Var.a0());
                }
                U(iC);
                return;
            }
            if (i2 != 5) {
                vbd.u();
                return;
            }
            do {
                hokVar.f(gj2Var.a0());
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iY2 = gj2Var.Y();
                V(iY2);
                int iC2 = gj2Var.C() + iY2;
                while (gj2Var.C() < iC2) {
                    sokVar.add(Integer.valueOf(gj2Var.a0()));
                }
                U(iC2);
                return;
            }
            if (i3 != 5) {
                vbd.u();
                return;
            }
            do {
                sokVar.add(Integer.valueOf(gj2Var.a0()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
        }
        this.c = iJ;
    }

    public final void M(sok sokVar) throws vok {
        int iJ;
        int iJ2;
        gj2 gj2Var = (gj2) this.d;
        boolean z = sokVar instanceof yok;
        int i = this.a;
        if (z) {
            yok yokVar = (yok) sokVar;
            int i2 = i & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    vbd.u();
                    return;
                }
                int iY = gj2Var.Y();
                W(iY);
                int iC = gj2Var.C() + iY;
                while (gj2Var.C() < iC) {
                    yokVar.f(gj2Var.b0());
                }
                U(iC);
                return;
            }
            do {
                yokVar.f(gj2Var.b0());
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ2 = gj2Var.J();
                }
            } while (iJ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 1) {
                if (i3 != 2) {
                    vbd.u();
                    return;
                }
                int iY2 = gj2Var.Y();
                W(iY2);
                int iC2 = gj2Var.C() + iY2;
                while (gj2Var.C() < iC2) {
                    sokVar.add(Long.valueOf(gj2Var.b0()));
                }
                U(iC2);
                return;
            }
            do {
                sokVar.add(Long.valueOf(gj2Var.b0()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
            iJ2 = iJ;
        }
        this.c = iJ2;
    }

    public final void N(sok sokVar) throws vok {
        int iJ;
        int iJ2;
        gj2 gj2Var = (gj2) this.d;
        boolean z = sokVar instanceof hok;
        int i = this.a;
        if (z) {
            hok hokVar = (hok) sokVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vbd.u();
                    return;
                }
                int iC = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC) {
                    hokVar.f(gj2Var.c0());
                }
                U(iC);
                return;
            }
            do {
                hokVar.f(gj2Var.c0());
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ2 = gj2Var.J();
                }
            } while (iJ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vbd.u();
                    return;
                }
                int iC2 = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC2) {
                    sokVar.add(Integer.valueOf(gj2Var.c0()));
                }
                U(iC2);
                return;
            }
            do {
                sokVar.add(Integer.valueOf(gj2Var.c0()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
            iJ2 = iJ;
        }
        this.c = iJ2;
    }

    public final void O(sok sokVar) throws vok {
        int iJ;
        int iJ2;
        gj2 gj2Var = (gj2) this.d;
        boolean z = sokVar instanceof yok;
        int i = this.a;
        if (z) {
            yok yokVar = (yok) sokVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vbd.u();
                    return;
                }
                int iC = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC) {
                    yokVar.f(gj2Var.d0());
                }
                U(iC);
                return;
            }
            do {
                yokVar.f(gj2Var.d0());
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ2 = gj2Var.J();
                }
            } while (iJ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vbd.u();
                    return;
                }
                int iC2 = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC2) {
                    sokVar.add(Long.valueOf(gj2Var.d0()));
                }
                U(iC2);
                return;
            }
            do {
                sokVar.add(Long.valueOf(gj2Var.d0()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
            iJ2 = iJ;
        }
        this.c = iJ2;
    }

    public final void P(apk apkVar, w1 w1Var, aok aokVar) {
        int i;
        int i2;
        Q(2);
        gj2 gj2Var = (gj2) this.d;
        int iG0 = gj2Var.g0(gj2Var.Y());
        w1Var.getClass();
        Object obj = w1Var.v;
        Object objT = "";
        Object objT2 = obj;
        while (true) {
            try {
                int iX = X();
                if (iX == Integer.MAX_VALUE || gj2Var.B()) {
                    break;
                }
                boolean zL = false;
                if (iX == 1) {
                    objT = T((ypk) w1Var.t, null, null);
                } else if (iX != 2) {
                    try {
                        if (!((gj2Var.B() || (i2 = this.a) == this.b) ? false : gj2Var.L(i2))) {
                            throw new vok("Unable to parse map entry.");
                        }
                        continue;
                    } catch (uok e) {
                        if (!gj2Var.B() && (i = this.a) != this.b) {
                            zL = gj2Var.L(i);
                        }
                        if (!zL) {
                            throw new vok("Unable to parse map entry.", e);
                        }
                    }
                } else {
                    objT2 = T((ypk) w1Var.u, obj.getClass(), aokVar);
                }
            } catch (Throwable th) {
                gj2Var.z(iG0);
                throw th;
            }
        }
        apkVar.put(objT, objT2);
        if (gj2Var.A() != 0) {
            throw new vok("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        gj2Var.z(iG0);
    }

    public final void Q(int i) {
        if ((this.a & 7) == i) {
            return;
        }
        vbd.u();
    }

    public final void R(Object obj, mpk mpkVar, aok aokVar) throws vok {
        gj2 gj2Var = (gj2) this.d;
        int iE0 = gj2Var.e0();
        gj2Var.H();
        int iG0 = gj2Var.g0(iE0);
        gj2Var.a++;
        mpkVar.k(obj, this, aokVar);
        gj2Var.K(0);
        gj2Var.a--;
        if (gj2Var.A() == 0) {
            gj2Var.z(iG0);
        } else {
            vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public final void S(Object obj, mpk mpkVar, aok aokVar) {
        gj2 gj2Var = (gj2) this.d;
        gj2Var.H();
        int i = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        gj2Var.b++;
        try {
            mpkVar.k(obj, this, aokVar);
            if (this.a != this.b) {
                throw new vok("Failed to parse the message.");
            }
            gj2Var.b--;
            this.b = i;
        } catch (Throwable th) {
            gj2Var.b--;
            this.b = i;
            throw th;
        }
    }

    public final Object T(ypk ypkVar, Class cls, aok aokVar) throws vok {
        gj2 gj2Var = (gj2) this.d;
        ypk ypkVar2 = ypk.u;
        switch (ypkVar.ordinal()) {
            case 0:
                Q(1);
                return Double.valueOf(gj2Var.M());
            case 1:
                Q(5);
                return Float.valueOf(gj2Var.N());
            case 2:
                Q(0);
                return Long.valueOf(gj2Var.P());
            case 3:
                Q(0);
                return Long.valueOf(gj2Var.O());
            case 4:
                Q(0);
                return Integer.valueOf(gj2Var.Q());
            case 5:
                Q(1);
                return Long.valueOf(gj2Var.R());
            case 6:
                Q(5);
                return Integer.valueOf(gj2Var.S());
            case 7:
                Q(0);
                return Boolean.valueOf(gj2Var.T());
            case 8:
                Q(2);
                return gj2Var.V();
            case 9:
            default:
                ds.i("unsupported field type.");
                return null;
            case 10:
                Q(2);
                mpk mpkVarA = jpk.b.a(cls);
                gok gokVarA = mpkVarA.a();
                R(gokVarA, mpkVarA, aokVar);
                mpkVarA.c(gokVarA);
                return gokVarA;
            case 11:
                return Y();
            case 12:
                Q(0);
                return Integer.valueOf(gj2Var.Y());
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Q(0);
                return Integer.valueOf(gj2Var.Z());
            case 14:
                Q(5);
                return Integer.valueOf(gj2Var.a0());
            case 15:
                Q(1);
                return Long.valueOf(gj2Var.b0());
            case 16:
                Q(0);
                return Integer.valueOf(gj2Var.c0());
            case 17:
                Q(0);
                return Long.valueOf(gj2Var.d0());
        }
    }

    public final void U(int i) throws vok {
        if (((gj2) this.d).C() == i) {
            return;
        }
        vbd.v("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public final int X() {
        int iJ = this.c;
        if (iJ != 0) {
            this.a = iJ;
            this.c = 0;
        } else {
            iJ = ((gj2) this.d).J();
            this.a = iJ;
        }
        if (iJ == 0 || iJ == this.b) {
            return Integer.MAX_VALUE;
        }
        return iJ >>> 3;
    }

    public final onk Y() {
        Q(2);
        return ((gj2) this.d).W();
    }

    public final void Z(sok sokVar) throws vok {
        int iJ;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                sokVar.add(Double.valueOf(gj2Var.M()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
            this.c = iJ;
            return;
        }
        if (i != 2) {
            vbd.u();
            return;
        }
        int iY = gj2Var.Y();
        W(iY);
        int iC = gj2Var.C() + iY;
        while (gj2Var.C() < iC) {
            sokVar.add(Double.valueOf(gj2Var.M()));
        }
        U(iC);
    }

    public final int a() {
        int iU = this.c;
        if (iU != 0) {
            this.a = iU;
            this.c = 0;
        } else {
            iU = ((gj2) this.d).u();
            this.a = iU;
        }
        if (iU == 0 || iU == this.b) {
            return Integer.MAX_VALUE;
        }
        return iU >>> 3;
    }

    public final void a0(sok sokVar) throws vok {
        int iJ;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int iY = gj2Var.Y();
            V(iY);
            int iC = gj2Var.C() + iY;
            while (gj2Var.C() < iC) {
                sokVar.add(Float.valueOf(gj2Var.N()));
            }
            U(iC);
            return;
        }
        if (i != 5) {
            vbd.u();
            return;
        }
        do {
            sokVar.add(Float.valueOf(gj2Var.N()));
            if (gj2Var.B()) {
                return;
            } else {
                iJ = gj2Var.J();
            }
        } while (iJ == this.a);
        this.c = iJ;
    }

    public final int b(int i) {
        return ((mra) this.d).t[this.b + i];
    }

    public final void b0(sok sokVar) throws vok {
        int iJ;
        int iJ2;
        gj2 gj2Var = (gj2) this.d;
        boolean z = sokVar instanceof yok;
        int i = this.a;
        if (z) {
            yok yokVar = (yok) sokVar;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    vbd.u();
                    return;
                }
                int iC = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC) {
                    yokVar.f(gj2Var.O());
                }
                U(iC);
                return;
            }
            do {
                yokVar.f(gj2Var.O());
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ2 = gj2Var.J();
                }
            } while (iJ2 == this.a);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    vbd.u();
                    return;
                }
                int iC2 = gj2Var.C() + gj2Var.Y();
                while (gj2Var.C() < iC2) {
                    sokVar.add(Long.valueOf(gj2Var.O()));
                }
                U(iC2);
                return;
            }
            do {
                sokVar.add(Long.valueOf(gj2Var.O()));
                if (gj2Var.B()) {
                    return;
                } else {
                    iJ = gj2Var.J();
                }
            } while (iJ == this.a);
            iJ2 = iJ;
        }
        this.c = iJ2;
    }

    public final Object c(int i) {
        return ((mra) this.d).v[this.c + i];
    }

    public final void d(Object obj, sod sodVar, i25 i25Var) throws p87 {
        gj2 gj2Var = (gj2) this.d;
        int i = gj2Var.a;
        int i2 = gj2Var.b;
        if (i + i2 >= 100) {
            throw new p87("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i3 = this.b;
        this.b = ((this.a >>> 3) << 3) | 4;
        gj2Var.b = i2 + 1;
        try {
            sodVar.f(obj, this, i25Var);
            if (this.a != this.b) {
                throw new p87("Failed to parse the message.");
            }
            gj2Var.b--;
            this.b = i3;
        } catch (Throwable th) {
            gj2Var.b--;
            this.b = i3;
            throw th;
        }
    }

    public final void e(Object obj, sod sodVar, i25 i25Var) throws p87 {
        gj2 gj2Var = (gj2) this.d;
        int iV = gj2Var.v();
        if (gj2Var.a + gj2Var.b >= 100) {
            throw new p87("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iE = gj2Var.e(iV);
        gj2Var.a++;
        sodVar.f(obj, this, i25Var);
        gj2Var.a(0);
        gj2Var.a--;
        gj2Var.d(iE);
    }

    public final void f(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((agc) j67Var).add(Boolean.valueOf(gj2Var.f()));
                if (gj2Var.c()) {
                    return;
                } else {
                    iU = gj2Var.u();
                }
            } while (iU == this.a);
            this.c = iU;
            return;
        }
        if (i != 2) {
            throw p87.b();
        }
        int iB = gj2Var.b() + gj2Var.v();
        do {
            ((agc) j67Var).add(Boolean.valueOf(gj2Var.f()));
        } while (gj2Var.b() < iB);
        x(iB);
    }

    public final st1 g() {
        y(2);
        return ((gj2) this.d).g();
    }

    public final void h(j67 j67Var) throws m87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        if ((this.a & 7) != 2) {
            throw p87.b();
        }
        do {
            ((agc) j67Var).add(g());
            if (gj2Var.c()) {
                return;
            } else {
                iU = gj2Var.u();
            }
        } while (iU == this.a);
        this.c = iU;
    }

    public final void i(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                ((agc) j67Var).add(Double.valueOf(gj2Var.h()));
                if (gj2Var.c()) {
                    return;
                } else {
                    iU = gj2Var.u();
                }
            } while (iU == this.a);
            this.c = iU;
            return;
        }
        if (i != 2) {
            throw p87.b();
        }
        int iV = gj2Var.v();
        if ((iV & 7) != 0) {
            throw new p87("Failed to parse the message.");
        }
        int iB = gj2Var.b() + iV;
        do {
            ((agc) j67Var).add(Double.valueOf(gj2Var.h()));
        } while (gj2Var.b() < iB);
    }

    public final void j(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((agc) j67Var).add(Integer.valueOf(gj2Var.i()));
                if (gj2Var.c()) {
                    return;
                } else {
                    iU = gj2Var.u();
                }
            } while (iU == this.a);
            this.c = iU;
            return;
        }
        if (i != 2) {
            throw p87.b();
        }
        int iB = gj2Var.b() + gj2Var.v();
        do {
            ((agc) j67Var).add(Integer.valueOf(gj2Var.i()));
        } while (gj2Var.b() < iB);
        x(iB);
    }

    public final Object k(obk obkVar, Class cls, i25 i25Var) throws p87 {
        gj2 gj2Var = (gj2) this.d;
        switch (obkVar.ordinal()) {
            case 0:
                y(1);
                return Double.valueOf(gj2Var.h());
            case 1:
                y(5);
                return Float.valueOf(gj2Var.l());
            case 2:
                y(0);
                return Long.valueOf(gj2Var.n());
            case 3:
                y(0);
                return Long.valueOf(gj2Var.w());
            case 4:
                y(0);
                return Integer.valueOf(gj2Var.m());
            case 5:
                y(1);
                return Long.valueOf(gj2Var.k());
            case 6:
                y(5);
                return Integer.valueOf(gj2Var.j());
            case 7:
                y(0);
                return Boolean.valueOf(gj2Var.f());
            case 8:
                y(2);
                return gj2Var.t();
            case 9:
            default:
                ds.i("unsupported field type.");
                return null;
            case 10:
                y(2);
                sod sodVarA = xfc.b.a(cls);
                rv5 rv5VarD = sodVarA.d();
                e(rv5VarD, sodVarA, i25Var);
                sodVarA.b(rv5VarD);
                return rv5VarD;
            case 11:
                return g();
            case 12:
                y(0);
                return Integer.valueOf(gj2Var.v());
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                y(0);
                return Integer.valueOf(gj2Var.i());
            case 14:
                y(5);
                return Integer.valueOf(gj2Var.o());
            case 15:
                y(1);
                return Long.valueOf(gj2Var.p());
            case 16:
                y(0);
                return Integer.valueOf(gj2Var.q());
            case 17:
                y(0);
                return Long.valueOf(gj2Var.r());
        }
    }

    public final void l(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int iV = gj2Var.v();
            if ((iV & 3) != 0) {
                throw new p87("Failed to parse the message.");
            }
            int iB = gj2Var.b() + iV;
            do {
                ((agc) j67Var).add(Integer.valueOf(gj2Var.j()));
            } while (gj2Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw p87.b();
        }
        do {
            ((agc) j67Var).add(Integer.valueOf(gj2Var.j()));
            if (gj2Var.c()) {
                return;
            } else {
                iU = gj2Var.u();
            }
        } while (iU == this.a);
        this.c = iU;
    }

    public final void m(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                ((agc) j67Var).add(Long.valueOf(gj2Var.k()));
                if (gj2Var.c()) {
                    return;
                } else {
                    iU = gj2Var.u();
                }
            } while (iU == this.a);
            this.c = iU;
            return;
        }
        if (i != 2) {
            throw p87.b();
        }
        int iV = gj2Var.v();
        if ((iV & 7) != 0) {
            throw new p87("Failed to parse the message.");
        }
        int iB = gj2Var.b() + iV;
        do {
            ((agc) j67Var).add(Long.valueOf(gj2Var.k()));
        } while (gj2Var.b() < iB);
    }

    public final void n(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int iV = gj2Var.v();
            if ((iV & 3) != 0) {
                throw new p87("Failed to parse the message.");
            }
            int iB = gj2Var.b() + iV;
            do {
                ((agc) j67Var).add(Float.valueOf(gj2Var.l()));
            } while (gj2Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw p87.b();
        }
        do {
            ((agc) j67Var).add(Float.valueOf(gj2Var.l()));
            if (gj2Var.c()) {
                return;
            } else {
                iU = gj2Var.u();
            }
        } while (iU == this.a);
        this.c = iU;
    }

    public final void o(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((agc) j67Var).add(Integer.valueOf(gj2Var.m()));
                if (gj2Var.c()) {
                    return;
                } else {
                    iU = gj2Var.u();
                }
            } while (iU == this.a);
            this.c = iU;
            return;
        }
        if (i != 2) {
            throw p87.b();
        }
        int iB = gj2Var.b() + gj2Var.v();
        do {
            ((agc) j67Var).add(Integer.valueOf(gj2Var.m()));
        } while (gj2Var.b() < iB);
        x(iB);
    }

    public final void p(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((agc) j67Var).add(Long.valueOf(gj2Var.n()));
                if (gj2Var.c()) {
                    return;
                } else {
                    iU = gj2Var.u();
                }
            } while (iU == this.a);
            this.c = iU;
            return;
        }
        if (i != 2) {
            throw p87.b();
        }
        int iB = gj2Var.b() + gj2Var.v();
        do {
            ((agc) j67Var).add(Long.valueOf(gj2Var.n()));
        } while (gj2Var.b() < iB);
        x(iB);
    }

    public final void q(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 2) {
            int iV = gj2Var.v();
            if ((iV & 3) != 0) {
                throw new p87("Failed to parse the message.");
            }
            int iB = gj2Var.b() + iV;
            do {
                ((agc) j67Var).add(Integer.valueOf(gj2Var.o()));
            } while (gj2Var.b() < iB);
            return;
        }
        if (i != 5) {
            throw p87.b();
        }
        do {
            ((agc) j67Var).add(Integer.valueOf(gj2Var.o()));
            if (gj2Var.c()) {
                return;
            } else {
                iU = gj2Var.u();
            }
        } while (iU == this.a);
        this.c = iU;
    }

    public final void r(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 1) {
            do {
                ((agc) j67Var).add(Long.valueOf(gj2Var.p()));
                if (gj2Var.c()) {
                    return;
                } else {
                    iU = gj2Var.u();
                }
            } while (iU == this.a);
            this.c = iU;
            return;
        }
        if (i != 2) {
            throw p87.b();
        }
        int iV = gj2Var.v();
        if ((iV & 7) != 0) {
            throw new p87("Failed to parse the message.");
        }
        int iB = gj2Var.b() + iV;
        do {
            ((agc) j67Var).add(Long.valueOf(gj2Var.p()));
        } while (gj2Var.b() < iB);
    }

    public final void s(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((agc) j67Var).add(Integer.valueOf(gj2Var.q()));
                if (gj2Var.c()) {
                    return;
                } else {
                    iU = gj2Var.u();
                }
            } while (iU == this.a);
            this.c = iU;
            return;
        }
        if (i != 2) {
            throw p87.b();
        }
        int iB = gj2Var.b() + gj2Var.v();
        do {
            ((agc) j67Var).add(Integer.valueOf(gj2Var.q()));
        } while (gj2Var.b() < iB);
        x(iB);
    }

    public final void t(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((agc) j67Var).add(Long.valueOf(gj2Var.r()));
                if (gj2Var.c()) {
                    return;
                } else {
                    iU = gj2Var.u();
                }
            } while (iU == this.a);
            this.c = iU;
            return;
        }
        if (i != 2) {
            throw p87.b();
        }
        int iB = gj2Var.b() + gj2Var.v();
        do {
            ((agc) j67Var).add(Long.valueOf(gj2Var.r()));
        } while (gj2Var.b() < iB);
        x(iB);
    }

    public final void u(j67 j67Var, boolean z) throws m87 {
        String strS;
        int iU;
        gj2 gj2Var = (gj2) this.d;
        if ((this.a & 7) != 2) {
            throw p87.b();
        }
        do {
            if (z) {
                y(2);
                strS = gj2Var.t();
            } else {
                y(2);
                strS = gj2Var.s();
            }
            ((agc) j67Var).add(strS);
            if (gj2Var.c()) {
                return;
            } else {
                iU = gj2Var.u();
            }
        } while (iU == this.a);
        this.c = iU;
    }

    public final void v(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((agc) j67Var).add(Integer.valueOf(gj2Var.v()));
                if (gj2Var.c()) {
                    return;
                } else {
                    iU = gj2Var.u();
                }
            } while (iU == this.a);
            this.c = iU;
            return;
        }
        if (i != 2) {
            throw p87.b();
        }
        int iB = gj2Var.b() + gj2Var.v();
        do {
            ((agc) j67Var).add(Integer.valueOf(gj2Var.v()));
        } while (gj2Var.b() < iB);
        x(iB);
    }

    public final void w(j67 j67Var) throws p87 {
        int iU;
        gj2 gj2Var = (gj2) this.d;
        int i = this.a & 7;
        if (i == 0) {
            do {
                ((agc) j67Var).add(Long.valueOf(gj2Var.w()));
                if (gj2Var.c()) {
                    return;
                } else {
                    iU = gj2Var.u();
                }
            } while (iU == this.a);
            this.c = iU;
            return;
        }
        if (i != 2) {
            throw p87.b();
        }
        int iB = gj2Var.b() + gj2Var.v();
        do {
            ((agc) j67Var).add(Long.valueOf(gj2Var.w()));
        } while (gj2Var.b() < iB);
        x(iB);
    }

    public final void x(int i) throws p87 {
        if (((gj2) this.d).b() != i) {
            throw p87.e();
        }
    }

    public final void y(int i) {
        if ((this.a & 7) != i) {
            throw p87.b();
        }
    }

    public final boolean z() {
        int i;
        gj2 gj2Var = (gj2) this.d;
        if (gj2Var.c() || (i = this.a) == this.b) {
            return false;
        }
        return gj2Var.x(i);
    }

    public hj2(gj2 gj2Var, boolean z) {
        this.c = 0;
        this.d = gj2Var;
        gj2Var.c = this;
    }

    public hj2(mra mraVar) {
        this.d = mraVar;
    }
}
