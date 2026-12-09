package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f8e {
    public final ci7 a;
    public final rp4 b;
    public final a3a c;
    public final p3a d = new p3a(2);

    public f8e(ci7 ci7Var, rp4 rp4Var, a3a a3aVar) {
        this.a = ci7Var;
        this.b = rp4Var;
        this.c = a3aVar;
    }

    public final d8e a() {
        return new d8e(this.b, false, this.a, new w7e());
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    public final void b(ci7 ci7Var, w7e w7eVar) {
        cu cuVar;
        cu cuVar2;
        String str;
        String str2;
        poh pohVar;
        poh pohVar2;
        dc5 dc5Var;
        dc5 dc5Var2;
        p3a p3aVar = this.d;
        Object[] objArr = p3aVar.a;
        int i = p3aVar.b;
        for (int i2 = 0; i2 < i; i2++) {
            as asVar = (as) ((x7e) objArr[i2]);
            asVar.getClass();
            w7e w7eVarX = ci7Var.x();
            int i3 = ci7Var.t;
            ajb ajbVar = asVar.q;
            gt gtVar = asVar.u;
            if (w7eVar != null) {
                Object objG = w7eVar.q.g(i8e.s);
                if (objG == null) {
                    objG = null;
                }
                cuVar = (cu) objG;
            } else {
                cuVar = null;
            }
            if (w7eVarX != null) {
                Object objG2 = w7eVarX.q.g(i8e.s);
                if (objG2 == null) {
                    objG2 = null;
                }
                cuVar2 = (cu) objG2;
            } else {
                cuVar2 = null;
            }
            cu cuVar3 = pp6.v;
            if (!e77.i(cuVar2, cuVar3)) {
                if (e77.i(cuVar, cuVar3) && !e77.i(cuVar2, cuVar3)) {
                    ajbVar.f(gtVar, i3, true);
                }
                if (w7eVar != null) {
                    Object objG3 = w7eVar.q.g(i8e.G);
                    if (objG3 == null) {
                        objG3 = null;
                    }
                    b40 b40Var = (b40) objG3;
                    if (b40Var != null) {
                        str = b40Var.t;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (w7eVarX != null) {
                    Object objG4 = w7eVarX.q.g(i8e.G);
                    if (objG4 == null) {
                        objG4 = null;
                    }
                    b40 b40Var2 = (b40) objG4;
                    if (b40Var2 != null) {
                        str2 = b40Var2.t;
                    } else {
                        str2 = null;
                    }
                } else {
                    str2 = null;
                }
                if (str != str2) {
                    if (str == null) {
                        ajbVar.f(gtVar, i3, true);
                    } else if (str2 == null) {
                        ajbVar.f(gtVar, i3, false);
                    } else if (e77.i(cuVar2, pp6.w)) {
                        ajbVar.c(gtVar, i3, bs.m(str2));
                    }
                }
                if (w7eVar != null) {
                    Object objG5 = w7eVar.q.g(i8e.M);
                    if (objG5 == null) {
                        objG5 = null;
                    }
                    pohVar = (poh) objG5;
                } else {
                    pohVar = null;
                }
                if (w7eVarX != null) {
                    Object objG6 = w7eVarX.q.g(i8e.M);
                    if (objG6 == null) {
                        objG6 = null;
                    }
                    pohVar2 = (poh) objG6;
                } else {
                    pohVar2 = null;
                }
                if (pohVar != pohVar2) {
                    if (pohVar == null) {
                        ajbVar.f(gtVar, i3, true);
                    } else if (pohVar2 == null) {
                        ajbVar.f(gtVar, i3, false);
                    } else if (e77.i(cuVar2, pp6.x)) {
                        int iOrdinal = pohVar2.ordinal();
                        Boolean bool = iOrdinal != 0 ? iOrdinal != 1 ? null : Boolean.FALSE : Boolean.TRUE;
                        if (bool != null) {
                            ajbVar.c(gtVar, i3, bs.n(bool.booleanValue()));
                        }
                    }
                }
                if (w7eVar != null) {
                    Object objG7 = w7eVar.q.g(i8e.t);
                    if (objG7 == null) {
                        objG7 = null;
                    }
                    dc5Var = (dc5) objG7;
                } else {
                    dc5Var = null;
                }
                if (w7eVarX != null) {
                    Object objG8 = w7eVarX.q.g(i8e.t);
                    if (objG8 == null) {
                        objG8 = null;
                    }
                    dc5Var2 = (dc5) objG8;
                } else {
                    dc5Var2 = null;
                }
                if (!e77.i(dc5Var, dc5Var2)) {
                    if (dc5Var == null) {
                        ajbVar.f(gtVar, i3, true);
                    } else if (dc5Var2 == null) {
                        ajbVar.f(gtVar, i3, false);
                    } else {
                        ajbVar.c(gtVar, i3, ((yu) dc5Var2).a());
                    }
                }
            } else if (!e77.i(cuVar, cuVar3)) {
                ajbVar.f(gtVar, i3, false);
            }
            boolean z = w7eVar != null && w7eVar.q.b(i8e.r);
            boolean z2 = w7eVarX != null && w7eVarX.q.b(i8e.r);
            if (z != z2) {
                b3a b3aVar = asVar.z;
                if (z2) {
                    b3aVar.a(i3);
                } else {
                    b3aVar.f(i3);
                }
            }
        }
    }
}
