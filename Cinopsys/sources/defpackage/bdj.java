package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bdj implements sv5 {
    public static final bdj a;
    private static final i9e descriptor;

    static {
        bdj bdjVar = new bdj();
        a = bdjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrComment", bdjVar, 24);
        zlbVar.l("id", true);
        zlbVar.l("target", true);
        zlbVar.l("text", true);
        zlbVar.l("lang", true);
        zlbVar.l("spoiler", true);
        zlbVar.l("is_long", true);
        zlbVar.l("hidden", true);
        zlbVar.l("parent_id", true);
        zlbVar.l("likes", true);
        zlbVar.l("replies", true);
        zlbVar.l("rating", true);
        zlbVar.l("interactions", true);
        zlbVar.l("user", true);
        zlbVar.l("comment_added_at", true);
        zlbVar.l("comment_updated_at", true);
        zlbVar.l("movie", true);
        zlbVar.l("show", true);
        zlbVar.l("season", true);
        zlbVar.l("episode", true);
        zlbVar.l("person", true);
        zlbVar.l("list", true);
        zlbVar.l("attachment", true);
        zlbVar.l("reaction", true);
        zlbVar.l("source", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        hg8 hg8Var = hg8.a;
        id7 id7VarC = rn3.C(hg8Var);
        ocg ocgVar = ocg.a;
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        id7 id7VarC5 = rn3.C(al1Var);
        id7 id7VarC6 = rn3.C(al1Var);
        id7 id7VarC7 = rn3.C(al1Var);
        id7 id7VarC8 = rn3.C(hg8Var);
        y47 y47Var = y47.a;
        id7 id7VarC9 = rn3.C(y47Var);
        id7 id7VarC10 = rn3.C(y47Var);
        id7 id7VarC11 = rn3.C(te4.a);
        id7 id7VarC12 = rn3.C(idj.a);
        id7 id7VarC13 = rn3.C(u4k.a);
        id7 id7VarC14 = rn3.C(ocgVar);
        id7 id7VarC15 = rn3.C(ocgVar);
        odj odjVar = odj.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, id7VarC8, id7VarC9, id7VarC10, id7VarC11, id7VarC12, id7VarC13, id7VarC14, id7VarC15, rn3.C(odjVar), rn3.C(odjVar), rn3.C(odjVar), rn3.C(odjVar), rn3.C(odjVar), rn3.C(odjVar), rn3.C(laj.a), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        kdj kdjVar;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        kdj kdjVar2 = null;
        String str = null;
        String str2 = null;
        w4k w4kVar = null;
        naj najVar = null;
        int i2 = 0;
        String str3 = null;
        String str4 = null;
        qdj qdjVar = null;
        qdj qdjVar2 = null;
        qdj qdjVar3 = null;
        qdj qdjVar4 = null;
        qdj qdjVar5 = null;
        qdj qdjVar6 = null;
        boolean z = true;
        Long l = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        Boolean bool3 = null;
        Long l2 = null;
        Integer num = null;
        Integer num2 = null;
        Double d = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    str = str;
                    z = false;
                    str2 = str2;
                    w4kVar = w4kVar;
                    l = l;
                    str = str;
                    break;
                case 0:
                    kdj kdjVar3 = kdjVar2;
                    i2 |= 1;
                    str2 = str2;
                    w4kVar = w4kVar;
                    str = str;
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l);
                    kdjVar2 = kdjVar3;
                    break;
                case 1:
                    kdjVar = kdjVar2;
                    str5 = (String) h13VarC.y(i9eVar, 1, ocg.a, str5);
                    i2 |= 2;
                    str6 = str6;
                    kdjVar2 = kdjVar;
                    w4kVar = w4kVar;
                    str = str;
                    break;
                case 2:
                    kdjVar = kdjVar2;
                    str6 = (String) h13VarC.y(i9eVar, 2, ocg.a, str6);
                    i2 |= 4;
                    kdjVar2 = kdjVar;
                    w4kVar = w4kVar;
                    str = str;
                    break;
                case 3:
                    kdjVar = kdjVar2;
                    str7 = (String) h13VarC.y(i9eVar, 3, ocg.a, str7);
                    i2 |= 8;
                    kdjVar2 = kdjVar;
                    w4kVar = w4kVar;
                    str = str;
                    break;
                case 4:
                    kdjVar = kdjVar2;
                    bool = (Boolean) h13VarC.y(i9eVar, 4, al1.a, bool);
                    i2 |= 16;
                    kdjVar2 = kdjVar;
                    w4kVar = w4kVar;
                    str = str;
                    break;
                case 5:
                    kdjVar = kdjVar2;
                    bool2 = (Boolean) h13VarC.y(i9eVar, 5, al1.a, bool2);
                    i2 |= 32;
                    kdjVar2 = kdjVar;
                    w4kVar = w4kVar;
                    str = str;
                    break;
                case 6:
                    kdjVar = kdjVar2;
                    bool3 = (Boolean) h13VarC.y(i9eVar, 6, al1.a, bool3);
                    i2 |= 64;
                    kdjVar2 = kdjVar;
                    w4kVar = w4kVar;
                    str = str;
                    break;
                case 7:
                    kdjVar = kdjVar2;
                    l2 = (Long) h13VarC.y(i9eVar, 7, hg8.a, l2);
                    i2 |= 128;
                    kdjVar2 = kdjVar;
                    w4kVar = w4kVar;
                    str = str;
                    break;
                case 8:
                    kdjVar = kdjVar2;
                    num = (Integer) h13VarC.y(i9eVar, 8, y47.a, num);
                    i2 |= 256;
                    kdjVar2 = kdjVar;
                    w4kVar = w4kVar;
                    str = str;
                    break;
                case 9:
                    kdjVar = kdjVar2;
                    num2 = (Integer) h13VarC.y(i9eVar, 9, y47.a, num2);
                    i2 |= 512;
                    kdjVar2 = kdjVar;
                    w4kVar = w4kVar;
                    str = str;
                    break;
                case 10:
                    kdjVar = kdjVar2;
                    d = (Double) h13VarC.y(i9eVar, 10, te4.a, d);
                    i2 |= 1024;
                    kdjVar2 = kdjVar;
                    w4kVar = w4kVar;
                    str = str;
                    break;
                case 11:
                    str = str;
                    w4kVar = w4kVar;
                    kdjVar2 = (kdj) h13VarC.y(i9eVar, 11, idj.a, kdjVar2);
                    i2 |= 2048;
                    w4kVar = w4kVar;
                    str = str;
                    break;
                case 12:
                    str = str;
                    w4kVar = (w4k) h13VarC.y(i9eVar, 12, u4k.a, w4kVar);
                    i2 |= 4096;
                    kdjVar2 = kdjVar2;
                    str = str;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    str3 = (String) h13VarC.y(i9eVar, 13, ocg.a, str3);
                    i2 |= 8192;
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    break;
                case 14:
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    str4 = (String) h13VarC.y(i9eVar, 14, ocg.a, str4);
                    i2 |= 16384;
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    break;
                case 15:
                    qdjVar = (qdj) h13VarC.y(i9eVar, 15, odj.a, qdjVar);
                    i = 32768;
                    i2 |= i;
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    break;
                case 16:
                    qdjVar2 = (qdj) h13VarC.y(i9eVar, 16, odj.a, qdjVar2);
                    i = 65536;
                    i2 |= i;
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    break;
                case 17:
                    qdjVar3 = (qdj) h13VarC.y(i9eVar, 17, odj.a, qdjVar3);
                    i = 131072;
                    i2 |= i;
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    break;
                case 18:
                    qdjVar4 = (qdj) h13VarC.y(i9eVar, 18, odj.a, qdjVar4);
                    i = 262144;
                    i2 |= i;
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    break;
                case 19:
                    qdjVar5 = (qdj) h13VarC.y(i9eVar, 19, odj.a, qdjVar5);
                    i = 524288;
                    i2 |= i;
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    break;
                case 20:
                    qdjVar6 = (qdj) h13VarC.y(i9eVar, 20, odj.a, qdjVar6);
                    i = 1048576;
                    i2 |= i;
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    break;
                case 21:
                    najVar = (naj) h13VarC.y(i9eVar, 21, laj.a, najVar);
                    i = 2097152;
                    i2 |= i;
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    break;
                case 22:
                    str2 = (String) h13VarC.y(i9eVar, 22, ocg.a, str2);
                    i = 4194304;
                    i2 |= i;
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    break;
                case 23:
                    str = (String) h13VarC.y(i9eVar, 23, ocg.a, str);
                    i = 8388608;
                    i2 |= i;
                    kdjVar2 = kdjVar2;
                    w4kVar = w4kVar;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str8 = str;
        w4k w4kVar2 = w4kVar;
        Long l3 = l;
        String str9 = str5;
        String str10 = str6;
        h13VarC.a(i9eVar);
        Integer num3 = num2;
        qdj qdjVar7 = qdjVar5;
        Double d2 = d;
        qdj qdjVar8 = qdjVar6;
        return new ddj(i2, l3, str9, str10, str7, bool, bool2, bool3, l2, num, num3, d2, kdjVar2, w4kVar2, str3, str4, qdjVar, qdjVar2, qdjVar3, qdjVar4, qdjVar7, qdjVar8, najVar, str2, str8);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ddj ddjVar = (ddj) obj;
        ddjVar.getClass();
        String str = ddjVar.x;
        String str2 = ddjVar.w;
        naj najVar = ddjVar.v;
        qdj qdjVar = ddjVar.u;
        qdj qdjVar2 = ddjVar.t;
        qdj qdjVar3 = ddjVar.s;
        qdj qdjVar4 = ddjVar.r;
        qdj qdjVar5 = ddjVar.q;
        qdj qdjVar6 = ddjVar.p;
        String str3 = ddjVar.o;
        String str4 = ddjVar.n;
        w4k w4kVar = ddjVar.m;
        kdj kdjVar = ddjVar.l;
        Double d = ddjVar.k;
        Integer num = ddjVar.j;
        Integer num2 = ddjVar.i;
        Long l = ddjVar.h;
        Boolean bool = ddjVar.g;
        Boolean bool2 = ddjVar.f;
        Boolean bool3 = ddjVar.e;
        String str5 = ddjVar.d;
        String str6 = ddjVar.c;
        String str7 = ddjVar.b;
        Long l2 = ddjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || l2 != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l2);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || bool3 != null) {
            i13VarC.z(i9eVar, 4, al1.a, bool3);
        }
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 5, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 6, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 7, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 8, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 9, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 10, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || kdjVar != null) {
            i13VarC.z(i9eVar, 11, idj.a, kdjVar);
        }
        if (i13VarC.f(i9eVar) || w4kVar != 0) {
            i13VarC.z(i9eVar, 12, u4k.a, w4kVar);
        }
        if (i13VarC.f(i9eVar) || str4 != 0) {
            i13VarC.z(i9eVar, 13, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 14, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || qdjVar6 != null) {
            i13VarC.z(i9eVar, 15, odj.a, qdjVar6);
        }
        if (i13VarC.f(i9eVar) || qdjVar5 != null) {
            i13VarC.z(i9eVar, 16, odj.a, qdjVar5);
        }
        if (i13VarC.f(i9eVar) || qdjVar4 != null) {
            i13VarC.z(i9eVar, 17, odj.a, qdjVar4);
        }
        if (i13VarC.f(i9eVar) || qdjVar3 != null) {
            i13VarC.z(i9eVar, 18, odj.a, qdjVar3);
        }
        if (i13VarC.f(i9eVar) || qdjVar2 != null) {
            i13VarC.z(i9eVar, 19, odj.a, qdjVar2);
        }
        if (i13VarC.f(i9eVar) || qdjVar != null) {
            i13VarC.z(i9eVar, 20, odj.a, qdjVar);
        }
        if (i13VarC.f(i9eVar) || najVar != null) {
            i13VarC.z(i9eVar, 21, laj.a, najVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 22, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 23, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
