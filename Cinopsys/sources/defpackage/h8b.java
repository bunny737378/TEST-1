package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h8b implements sv5 {
    public static final h8b a;
    private static final i9e descriptor;

    static {
        h8b h8bVar = new h8b();
        a = h8bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.events.PaywallComponentInteractionData", h8bVar, 19);
        zlbVar.l("componentType", false);
        zlbVar.l("componentName", true);
        zlbVar.l("componentValue", false);
        zlbVar.l("componentUrl", true);
        zlbVar.l("originIndex", true);
        zlbVar.l("destinationIndex", true);
        zlbVar.l("originContextName", true);
        zlbVar.l("destinationContextName", true);
        zlbVar.l("defaultIndex", true);
        zlbVar.l("originPackageIdentifier", true);
        zlbVar.l("destinationPackageIdentifier", true);
        zlbVar.l("defaultPackageIdentifier", true);
        zlbVar.l("originProductIdentifier", true);
        zlbVar.l("destinationProductIdentifier", true);
        zlbVar.l("defaultProductIdentifier", true);
        zlbVar.l("currentPackageIdentifier", true);
        zlbVar.l("resultingPackageIdentifier", true);
        zlbVar.l("currentProductIdentifier", true);
        zlbVar.l("resultingProductIdentifier", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        ocg ocgVar = ocg.a;
        y47 y47Var = y47.a;
        return new id7[]{j8b.t[0].getValue(), rn3.C(ocgVar), ocgVar, rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        m8b m8bVar;
        String str;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = j8b.t;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num = null;
        String str5 = null;
        String str6 = null;
        int i2 = 0;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        boolean z = true;
        String strO = null;
        m8b m8bVar2 = null;
        String str14 = null;
        String str15 = null;
        Integer num2 = null;
        Integer num3 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    m8bVar = m8bVar2;
                    z = false;
                    str3 = str3;
                    str13 = str13;
                    m8bVar2 = m8bVar;
                    str2 = str2;
                    break;
                case 0:
                    m8bVar = (m8b) h13VarC.s(i9eVar, 0, (id7) zj7VarArr[0].getValue(), m8bVar2);
                    i2 |= 1;
                    str3 = str3;
                    str13 = str13;
                    str6 = str6;
                    m8bVar2 = m8bVar;
                    str2 = str2;
                    break;
                case 1:
                    str = str13;
                    str14 = (String) h13VarC.y(i9eVar, 1, ocg.a, str14);
                    i2 |= 2;
                    str15 = str15;
                    str13 = str;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 2:
                    str2 = str2;
                    str6 = str6;
                    strO = h13VarC.o(i9eVar, 2);
                    i2 |= 4;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 3:
                    str = str13;
                    str15 = (String) h13VarC.y(i9eVar, 3, ocg.a, str15);
                    i2 |= 8;
                    str13 = str;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 4:
                    str = str13;
                    num2 = (Integer) h13VarC.y(i9eVar, 4, y47.a, num2);
                    i2 |= 16;
                    str13 = str;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 5:
                    str = str13;
                    num3 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num3);
                    i2 |= 32;
                    str13 = str;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 6:
                    str2 = str2;
                    str6 = str6;
                    str13 = (String) h13VarC.y(i9eVar, 6, ocg.a, str13);
                    i2 |= 64;
                    str6 = str6;
                    str2 = str2;
                    break;
                case 7:
                    str2 = str2;
                    str6 = (String) h13VarC.y(i9eVar, 7, ocg.a, str6);
                    i2 |= 128;
                    str13 = str13;
                    str2 = str2;
                    break;
                case 8:
                    str6 = str6;
                    str13 = str13;
                    num = (Integer) h13VarC.y(i9eVar, 8, y47.a, num);
                    i2 |= 256;
                    str13 = str13;
                    str6 = str6;
                    break;
                case 9:
                    str6 = str6;
                    str13 = str13;
                    str4 = (String) h13VarC.y(i9eVar, 9, ocg.a, str4);
                    i2 |= 512;
                    str13 = str13;
                    str6 = str6;
                    break;
                case 10:
                    str6 = str6;
                    str13 = str13;
                    str3 = (String) h13VarC.y(i9eVar, 10, ocg.a, str3);
                    i2 |= 1024;
                    str13 = str13;
                    str6 = str6;
                    break;
                case 11:
                    str6 = str6;
                    str13 = str13;
                    str2 = (String) h13VarC.y(i9eVar, 11, ocg.a, str2);
                    i2 |= 2048;
                    str13 = str13;
                    str6 = str6;
                    break;
                case 12:
                    str6 = str6;
                    str13 = str13;
                    str5 = (String) h13VarC.y(i9eVar, 12, ocg.a, str5);
                    i2 |= 4096;
                    str13 = str13;
                    str6 = str6;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    str6 = str6;
                    str13 = str13;
                    str9 = (String) h13VarC.y(i9eVar, 13, ocg.a, str9);
                    i2 |= 8192;
                    str13 = str13;
                    str6 = str6;
                    break;
                case 14:
                    str6 = str6;
                    str13 = str13;
                    str7 = (String) h13VarC.y(i9eVar, 14, ocg.a, str7);
                    i2 |= 16384;
                    str13 = str13;
                    str6 = str6;
                    break;
                case 15:
                    str8 = (String) h13VarC.y(i9eVar, 15, ocg.a, str8);
                    i = 32768;
                    i2 |= i;
                    str13 = str13;
                    str6 = str6;
                    break;
                case 16:
                    str10 = (String) h13VarC.y(i9eVar, 16, ocg.a, str10);
                    i = 65536;
                    i2 |= i;
                    str13 = str13;
                    str6 = str6;
                    break;
                case 17:
                    str11 = (String) h13VarC.y(i9eVar, 17, ocg.a, str11);
                    i = 131072;
                    i2 |= i;
                    str13 = str13;
                    str6 = str6;
                    break;
                case 18:
                    str12 = (String) h13VarC.y(i9eVar, 18, ocg.a, str12);
                    i = 262144;
                    i2 |= i;
                    str13 = str13;
                    str6 = str6;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str16 = str2;
        String str17 = str13;
        m8b m8bVar3 = m8bVar2;
        String str18 = str14;
        String str19 = str15;
        h13VarC.a(i9eVar);
        return new j8b(i2, m8bVar3, str18, strO, str19, num2, num3, str17, str6, num, str4, str3, str16, str5, str9, str7, str8, str10, str11, str12);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        j8b j8bVar = (j8b) obj;
        j8bVar.getClass();
        String str = j8bVar.s;
        String str2 = j8bVar.r;
        String str3 = j8bVar.q;
        String str4 = j8bVar.p;
        String str5 = j8bVar.o;
        String str6 = j8bVar.n;
        String str7 = j8bVar.m;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        id7 id7Var = (id7) j8b.t[0].getValue();
        m8b m8bVar = j8bVar.a;
        String str8 = j8bVar.l;
        String str9 = j8bVar.k;
        String str10 = j8bVar.j;
        Integer num = j8bVar.i;
        String str11 = j8bVar.h;
        String str12 = j8bVar.g;
        Integer num2 = j8bVar.f;
        Integer num3 = j8bVar.e;
        String str13 = j8bVar.d;
        String str14 = j8bVar.b;
        i13VarC.o(i9eVar, 0, id7Var, m8bVar);
        if (i13VarC.f(i9eVar) || str14 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str14);
        }
        i13VarC.w(i9eVar, 2, j8bVar.c);
        if (i13VarC.f(i9eVar) || str13 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str13);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 4, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || str12 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str12);
        }
        if (i13VarC.f(i9eVar) || str11 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str11);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 8, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 9, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 12, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 13, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 15, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 16, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 17, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 18, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
