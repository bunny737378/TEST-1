package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ol1 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q = 4;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ol1(sm1 sm1Var, boolean z, String str, String str2, boolean z2, et5 et5Var, et5 et5Var2, sr9 sr9Var, int i) {
        this.v = sm1Var;
        this.t = z;
        this.w = str;
        this.x = str2;
        this.u = z2;
        this.y = et5Var;
        this.z = et5Var2;
        this.A = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        boolean z = true;
        Object obj3 = this.A;
        Object obj4 = this.z;
        Object obj5 = this.y;
        Object obj6 = this.x;
        Object obj7 = this.w;
        Object obj8 = this.v;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                dm1.b((sm1) obj8, this.t, (String) obj7, (String) obj6, this.u, (et5) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 1:
                n6e n6eVar = (n6e) obj8;
                cz2 cz2Var = (cz2) obj7;
                t5h t5hVar = (t5h) obj6;
                cz2 cz2Var2 = (cz2) obj5;
                da2 da2Var = (da2) obj4;
                s1b s1bVar = (s1b) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    boolean z2 = this.t;
                    boolean z3 = this.u;
                    ra2.a(cz2Var, t5hVar, z2 ? !z3 ? n6eVar.b : n6eVar.k : n6eVar.f, cz2Var2, z2 ? !z3 ? n6eVar.c : n6eVar.l : n6eVar.g, z2 ? !z3 ? n6eVar.d : n6eVar.m : n6eVar.h, da2Var, s1bVar, jn4.i0(5, uu5Var), jn4.i0(4, uu5Var), jn4.i0(1, uu5Var), jn4.i0(3, uu5Var), uu5Var, 0);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                p7b.C((String) obj7, this.t, (i1g) obj8, (et5) obj5, (et5) obj4, (sr9) obj3, this.u, (s1b) obj6, (uu5) obj, nal.K(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                c6e.l((d0e) obj8, (String) obj7, (String) obj6, this.t, (h0e) obj3, this.u, (et5) obj5, (et5) obj4, (uu5) obj, nal.K(1));
                break;
            default:
                ck5 ck5Var = (ck5) obj8;
                ck5 ck5Var2 = (ck5) obj7;
                go goVar = (go) obj6;
                sj5 sj5Var = (sj5) obj5;
                ck5 ck5Var3 = (ck5) obj4;
                ck5 ck5Var4 = (ck5) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                z2a z2aVar = oah.c;
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    int i = z2aVar.b;
                    int i2 = 0;
                    while (i2 < i) {
                        int iC = z2aVar.c(i2);
                        int i3 = i2 + 12;
                        boolean z4 = z;
                        if (i2 != 0) {
                            z = false;
                        }
                        boolean z5 = i2 == z2aVar.b + (-1) ? z4 : false;
                        boolean zE = uu5Var2.e(i3);
                        Object objT = uu5Var2.T();
                        int i4 = i;
                        jy1 jy1Var = a13.a;
                        if (zE || objT == jy1Var) {
                            objT = new r0f(i3, (byte) 5);
                            uu5Var2.t0(objT);
                        }
                        sr9 sr9VarD = pr9.q;
                        sr9 sr9VarK = a8e.b(sr9VarD, false, (gt5) objT).K(z ? d77.d(sr9VarD, ck5Var) : sr9VarD);
                        if (z5) {
                            sr9VarD = d77.d(sr9VarD, ck5Var2);
                        }
                        sr9 sr9VarK2 = sr9VarK.K(sr9VarD);
                        boolean zH = uu5Var2.h(z) | uu5Var2.h(z5);
                        Object objT2 = uu5Var2.T();
                        if (zH || objT2 == jy1Var) {
                            objT2 = new oda(z, ck5Var3, z5, ck5Var4);
                            uu5Var2.t0(objT2);
                        }
                        oah.d(f81.g(sr9VarK2, (gt5) objT2), goVar, iC, this.t, sj5Var, this.u, uu5Var2, 0);
                        i2++;
                        i = i4;
                        z = z4;
                        woiVar = woiVar;
                    }
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ol1(ck5 ck5Var, ck5 ck5Var2, go goVar, boolean z, sj5 sj5Var, boolean z2, ck5 ck5Var3, ck5 ck5Var4) {
        this.v = ck5Var;
        this.w = ck5Var2;
        this.x = goVar;
        this.t = z;
        this.y = sj5Var;
        this.u = z2;
        this.z = ck5Var3;
        this.A = ck5Var4;
    }

    public /* synthetic */ ol1(d0e d0eVar, String str, String str2, boolean z, h0e h0eVar, boolean z2, et5 et5Var, et5 et5Var2, int i) {
        this.v = d0eVar;
        this.w = str;
        this.x = str2;
        this.t = z;
        this.A = h0eVar;
        this.u = z2;
        this.y = et5Var;
        this.z = et5Var2;
    }

    public /* synthetic */ ol1(n6e n6eVar, boolean z, boolean z2, cz2 cz2Var, t5h t5hVar, cz2 cz2Var2, da2 da2Var, s1b s1bVar) {
        this.v = n6eVar;
        this.t = z;
        this.u = z2;
        this.w = cz2Var;
        this.x = t5hVar;
        this.y = cz2Var2;
        this.z = da2Var;
        this.A = s1bVar;
    }

    public /* synthetic */ ol1(String str, boolean z, i1g i1gVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, boolean z2, s1b s1bVar, int i) {
        this.w = str;
        this.t = z;
        this.v = i1gVar;
        this.y = et5Var;
        this.z = et5Var2;
        this.A = sr9Var;
        this.u = z2;
        this.x = s1bVar;
    }
}
