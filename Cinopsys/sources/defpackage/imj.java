package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class imj implements sv5 {
    public static final imj a;
    private static final i9e descriptor;

    static {
        imj imjVar = new imj();
        a = imjVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.wetrakr.WetrakrList", imjVar, 21);
        zlbVar.l("id", true);
        zlbVar.l("name", true);
        zlbVar.l("description", true);
        zlbVar.l("privacy", true);
        zlbVar.l("allow_comments", true);
        zlbVar.l("sort_by", true);
        zlbVar.l("sort_how", true);
        zlbVar.l("items_count", true);
        zlbVar.l("total_items", true);
        zlbVar.l("preview", true);
        zlbVar.l("locked", true);
        zlbVar.l("locked_reason", true);
        zlbVar.l("kind", true);
        zlbVar.l("dynamic", true);
        zlbVar.l("new_items", true);
        zlbVar.l("owner_username", true);
        zlbVar.l("permissions", true);
        zlbVar.l("owner", true);
        zlbVar.l("interactions", true);
        zlbVar.l("list_created_at", true);
        zlbVar.l("list_updated_at", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = kmj.v;
        id7 id7VarC = rn3.C(hg8.a);
        ocg ocgVar = ocg.a;
        id7 id7VarC2 = rn3.C(ocgVar);
        id7 id7VarC3 = rn3.C(ocgVar);
        id7 id7VarC4 = rn3.C(ocgVar);
        al1 al1Var = al1.a;
        id7 id7VarC5 = rn3.C(al1Var);
        id7 id7VarC6 = rn3.C(ocgVar);
        id7 id7VarC7 = rn3.C(ocgVar);
        y47 y47Var = y47.a;
        return new id7[]{id7VarC, id7VarC2, id7VarC3, id7VarC4, id7VarC5, id7VarC6, id7VarC7, rn3.C(y47Var), rn3.C(y47Var), rn3.C((id7) zj7VarArr[9].getValue()), rn3.C(al1Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(uhj.a), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(zoj.a), rn3.C(qoj.a), rn3.C(rmj.a), rn3.C(ocgVar), rn3.C(ocgVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        int i;
        Long l;
        Integer num;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr = kmj.v;
        String str = null;
        Boolean bool = null;
        List list = null;
        Integer num2 = null;
        String str2 = null;
        String str3 = null;
        int i2 = 0;
        whj whjVar = null;
        Integer num3 = null;
        String str4 = null;
        bpj bpjVar = null;
        soj sojVar = null;
        tmj tmjVar = null;
        String str5 = null;
        boolean z = true;
        Long l2 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        Boolean bool2 = null;
        String str9 = null;
        String str10 = null;
        Integer num4 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    l = l2;
                    z = false;
                    bool = bool;
                    num2 = num2;
                    l2 = l;
                    str = str;
                    break;
                case 0:
                    l = (Long) h13VarC.y(i9eVar, 0, hg8.a, l2);
                    i2 |= 1;
                    bool = bool;
                    num2 = num2;
                    list = list;
                    l2 = l;
                    str = str;
                    break;
                case 1:
                    num = num2;
                    str6 = (String) h13VarC.y(i9eVar, 1, ocg.a, str6);
                    i2 |= 2;
                    str7 = str7;
                    num2 = num;
                    list = list;
                    str = str;
                    break;
                case 2:
                    num = num2;
                    str7 = (String) h13VarC.y(i9eVar, 2, ocg.a, str7);
                    i2 |= 4;
                    num2 = num;
                    list = list;
                    str = str;
                    break;
                case 3:
                    num = num2;
                    str8 = (String) h13VarC.y(i9eVar, 3, ocg.a, str8);
                    i2 |= 8;
                    num2 = num;
                    list = list;
                    str = str;
                    break;
                case 4:
                    num = num2;
                    bool2 = (Boolean) h13VarC.y(i9eVar, 4, al1.a, bool2);
                    i2 |= 16;
                    num2 = num;
                    list = list;
                    str = str;
                    break;
                case 5:
                    num = num2;
                    str9 = (String) h13VarC.y(i9eVar, 5, ocg.a, str9);
                    i2 |= 32;
                    num2 = num;
                    list = list;
                    str = str;
                    break;
                case 6:
                    num = num2;
                    str10 = (String) h13VarC.y(i9eVar, 6, ocg.a, str10);
                    i2 |= 64;
                    num2 = num;
                    list = list;
                    str = str;
                    break;
                case 7:
                    num = num2;
                    num4 = (Integer) h13VarC.y(i9eVar, 7, y47.a, num4);
                    i2 |= 128;
                    num2 = num;
                    list = list;
                    str = str;
                    break;
                case 8:
                    str = str;
                    list = list;
                    num2 = (Integer) h13VarC.y(i9eVar, 8, y47.a, num2);
                    i2 |= 256;
                    list = list;
                    str = str;
                    break;
                case 9:
                    str = str;
                    list = (List) h13VarC.y(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
                    i2 |= 512;
                    num2 = num2;
                    str = str;
                    break;
                case 10:
                    list = list;
                    num2 = num2;
                    bool = (Boolean) h13VarC.y(i9eVar, 10, al1.a, bool);
                    i2 |= 1024;
                    num2 = num2;
                    list = list;
                    break;
                case 11:
                    list = list;
                    num2 = num2;
                    str = (String) h13VarC.y(i9eVar, 11, ocg.a, str);
                    i2 |= 2048;
                    num2 = num2;
                    list = list;
                    break;
                case 12:
                    list = list;
                    num2 = num2;
                    str2 = (String) h13VarC.y(i9eVar, 12, ocg.a, str2);
                    i2 |= 4096;
                    num2 = num2;
                    list = list;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    list = list;
                    num2 = num2;
                    whjVar = (whj) h13VarC.y(i9eVar, 13, uhj.a, whjVar);
                    i2 |= 8192;
                    num2 = num2;
                    list = list;
                    break;
                case 14:
                    list = list;
                    num2 = num2;
                    num3 = (Integer) h13VarC.y(i9eVar, 14, y47.a, num3);
                    i2 |= 16384;
                    num2 = num2;
                    list = list;
                    break;
                case 15:
                    str4 = (String) h13VarC.y(i9eVar, 15, ocg.a, str4);
                    i = 32768;
                    i2 |= i;
                    num2 = num2;
                    list = list;
                    break;
                case 16:
                    bpjVar = (bpj) h13VarC.y(i9eVar, 16, zoj.a, bpjVar);
                    i = 65536;
                    i2 |= i;
                    num2 = num2;
                    list = list;
                    break;
                case 17:
                    sojVar = (soj) h13VarC.y(i9eVar, 17, qoj.a, sojVar);
                    i = 131072;
                    i2 |= i;
                    num2 = num2;
                    list = list;
                    break;
                case 18:
                    tmjVar = (tmj) h13VarC.y(i9eVar, 18, rmj.a, tmjVar);
                    i = 262144;
                    i2 |= i;
                    num2 = num2;
                    list = list;
                    break;
                case 19:
                    str5 = (String) h13VarC.y(i9eVar, 19, ocg.a, str5);
                    i = 524288;
                    i2 |= i;
                    num2 = num2;
                    list = list;
                    break;
                case 20:
                    str3 = (String) h13VarC.y(i9eVar, 20, ocg.a, str3);
                    i = 1048576;
                    i2 |= i;
                    num2 = num2;
                    list = list;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        String str11 = str;
        Integer num5 = num2;
        Long l3 = l2;
        String str12 = str6;
        String str13 = str7;
        h13VarC.a(i9eVar);
        String str14 = str5;
        return new kmj(i2, l3, str12, str13, str8, bool2, str9, str10, num4, num5, list, bool, str11, str2, whjVar, num3, str4, bpjVar, sojVar, tmjVar, str14, str3);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        kmj kmjVar = (kmj) obj;
        kmjVar.getClass();
        String str = kmjVar.u;
        String str2 = kmjVar.t;
        tmj tmjVar = kmjVar.s;
        soj sojVar = kmjVar.r;
        bpj bpjVar = kmjVar.q;
        String str3 = kmjVar.p;
        Integer num = kmjVar.o;
        whj whjVar = kmjVar.n;
        String str4 = kmjVar.m;
        String str5 = kmjVar.l;
        Boolean bool = kmjVar.k;
        List list = kmjVar.j;
        Integer num2 = kmjVar.i;
        Integer num3 = kmjVar.h;
        String str6 = kmjVar.g;
        String str7 = kmjVar.f;
        Boolean bool2 = kmjVar.e;
        String str8 = kmjVar.d;
        String str9 = kmjVar.c;
        String str10 = kmjVar.b;
        Long l = kmjVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = kmj.v;
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 0, hg8.a, l);
        }
        if (i13VarC.f(i9eVar) || str10 != null) {
            i13VarC.z(i9eVar, 1, ocg.a, str10);
        }
        if (i13VarC.f(i9eVar) || str9 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str9);
        }
        if (i13VarC.f(i9eVar) || str8 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str8);
        }
        if (i13VarC.f(i9eVar) || bool2 != null) {
            i13VarC.z(i9eVar, 4, al1.a, bool2);
        }
        if (i13VarC.f(i9eVar) || str7 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str7);
        }
        if (i13VarC.f(i9eVar) || str6 != null) {
            i13VarC.z(i9eVar, 6, ocg.a, str6);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 7, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 8, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || list != null) {
            i13VarC.z(i9eVar, 9, (id7) zj7VarArr[9].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || bool != null) {
            i13VarC.z(i9eVar, 10, al1.a, bool);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 11, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != 0) {
            i13VarC.z(i9eVar, 12, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || whjVar != 0) {
            i13VarC.z(i9eVar, 13, uhj.a, whjVar);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 14, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 15, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || bpjVar != null) {
            i13VarC.z(i9eVar, 16, zoj.a, bpjVar);
        }
        if (i13VarC.f(i9eVar) || sojVar != null) {
            i13VarC.z(i9eVar, 17, qoj.a, sojVar);
        }
        if (i13VarC.f(i9eVar) || tmjVar != null) {
            i13VarC.z(i9eVar, 18, rmj.a, tmjVar);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 19, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 20, ocg.a, str);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
