package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m9f implements sv5 {
    public static final m9f a;
    private static final i9e descriptor;

    static {
        m9f m9fVar = new m9f();
        a = m9fVar;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.simkl.content.SimklEpisodeDetailDto", m9fVar, 12);
        zlbVar.l("episode", true);
        zlbVar.l("season", true);
        zlbVar.l("type", true);
        zlbVar.l("title", true);
        zlbVar.l("date", true);
        zlbVar.l("runtime", true);
        zlbVar.l("finale_type", true);
        zlbVar.l("overview", true);
        zlbVar.m(new l9f(new String[]{"description"}, (byte) 0));
        zlbVar.l("img", true);
        zlbVar.l("ratings", true);
        zlbVar.l("ids", false);
        zlbVar.l("tvdb", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        y47 y47Var = y47.a;
        id7 id7VarC = rn3.C(y47Var);
        id7 id7VarC2 = rn3.C(y47Var);
        ocg ocgVar = ocg.a;
        return new id7[]{id7VarC, id7VarC2, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(y47Var), rn3.C(y47Var), rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(gqf.a), vaf.a, rn3.C(t9f.a)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        v9f v9fVar = null;
        xaf xafVar = null;
        iqf iqfVar = null;
        boolean z = true;
        String str = null;
        int i = 0;
        Integer num = null;
        Integer num2 = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Integer num3 = null;
        Integer num4 = null;
        String str5 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    v9fVar = v9fVar;
                    break;
                case 0:
                    num = (Integer) h13VarC.y(i9eVar, 0, y47.a, num);
                    i |= 1;
                    z = z;
                    v9fVar = v9fVar;
                    break;
                case 1:
                    num2 = (Integer) h13VarC.y(i9eVar, 1, y47.a, num2);
                    i |= 2;
                    z = z;
                    num = num;
                    break;
                case 2:
                    str2 = (String) h13VarC.y(i9eVar, 2, ocg.a, str2);
                    i |= 4;
                    z = z;
                    num = num;
                    break;
                case 3:
                    str3 = (String) h13VarC.y(i9eVar, 3, ocg.a, str3);
                    i |= 8;
                    z = z;
                    num = num;
                    break;
                case 4:
                    str4 = (String) h13VarC.y(i9eVar, 4, ocg.a, str4);
                    i |= 16;
                    z = z;
                    num = num;
                    break;
                case 5:
                    num3 = (Integer) h13VarC.y(i9eVar, 5, y47.a, num3);
                    i |= 32;
                    z = z;
                    num = num;
                    break;
                case 6:
                    num4 = (Integer) h13VarC.y(i9eVar, 6, y47.a, num4);
                    i |= 64;
                    z = z;
                    num = num;
                    break;
                case 7:
                    str5 = (String) h13VarC.y(i9eVar, 7, ocg.a, str5);
                    i |= 128;
                    z = z;
                    num = num;
                    break;
                case 8:
                    str = (String) h13VarC.y(i9eVar, 8, ocg.a, str);
                    i |= 256;
                    z = z;
                    num = num;
                    break;
                case 9:
                    iqfVar = (iqf) h13VarC.y(i9eVar, 9, gqf.a, iqfVar);
                    i |= 512;
                    z = z;
                    num = num;
                    break;
                case 10:
                    xafVar = (xaf) h13VarC.s(i9eVar, 10, vaf.a, xafVar);
                    i |= 1024;
                    z = z;
                    num = num;
                    break;
                case 11:
                    v9fVar = (v9f) h13VarC.y(i9eVar, 11, t9f.a, v9fVar);
                    i |= 2048;
                    z = z;
                    num = num;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new o9f(i, num, num2, str2, str3, str4, num3, num4, str5, str, iqfVar, xafVar, v9fVar);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        o9f o9fVar = (o9f) obj;
        o9fVar.getClass();
        iqf iqfVar = o9fVar.j;
        String str = o9fVar.i;
        String str2 = o9fVar.h;
        Integer num = o9fVar.g;
        Integer num2 = o9fVar.f;
        String str3 = o9fVar.e;
        String str4 = o9fVar.d;
        String str5 = o9fVar.c;
        Integer num3 = o9fVar.b;
        Integer num4 = o9fVar.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        if (i13VarC.f(i9eVar) || num4 != null) {
            i13VarC.z(i9eVar, 0, y47.a, num4);
        }
        if (i13VarC.f(i9eVar) || num3 != null) {
            i13VarC.z(i9eVar, 1, y47.a, num3);
        }
        if (i13VarC.f(i9eVar) || str5 != null) {
            i13VarC.z(i9eVar, 2, ocg.a, str5);
        }
        if (i13VarC.f(i9eVar) || str4 != null) {
            i13VarC.z(i9eVar, 3, ocg.a, str4);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || num2 != null) {
            i13VarC.z(i9eVar, 5, y47.a, num2);
        }
        if (i13VarC.f(i9eVar) || num != null) {
            i13VarC.z(i9eVar, 6, y47.a, num);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 7, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 8, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || iqfVar != null) {
            i13VarC.z(i9eVar, 9, gqf.a, iqfVar);
        }
        vaf vafVar = vaf.a;
        xaf xafVar = o9fVar.k;
        v9f v9fVar = o9fVar.l;
        i13VarC.o(i9eVar, 10, vafVar, xafVar);
        if (i13VarC.f(i9eVar) || v9fVar != null) {
            i13VarC.z(i9eVar, 11, t9f.a, v9fVar);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
