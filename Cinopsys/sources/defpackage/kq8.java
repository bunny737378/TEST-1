package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kq8 implements sv5 {
    public static final kq8 a;
    private static final i9e descriptor;

    static {
        kq8 kq8Var = new kq8();
        a = kq8Var;
        zlb zlbVar = new zlb("com.cinopsys.movieshows.core.network.model.mdblist.MdblistDiscussionComment", kq8Var, 14);
        zlbVar.l("id", true);
        zlbVar.l("user", true);
        zlbVar.l("content", true);
        zlbVar.l("spoiler", true);
        zlbVar.l("created_at", true);
        zlbVar.l("updated_at", true);
        zlbVar.l("user_rating", true);
        zlbVar.l("like_count", true);
        zlbVar.l("reply_count", true);
        zlbVar.l("liked", true);
        zlbVar.l("my_reaction", true);
        zlbVar.l("reactions", true);
        zlbVar.l("is_owner", true);
        zlbVar.l("comment_id", true);
        descriptor = zlbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.sv5
    public final id7[] b() {
        zj7[] zj7VarArr = mq8.o;
        hg8 hg8Var = hg8.a;
        ocg ocgVar = ocg.a;
        al1 al1Var = al1.a;
        y47 y47Var = y47.a;
        return new id7[]{hg8Var, rn3.C(fr8.a), ocgVar, al1Var, rn3.C(ocgVar), rn3.C(ocgVar), rn3.C(te4.a), y47Var, y47Var, al1Var, rn3.C(ocgVar), zj7VarArr[11].getValue(), al1Var, rn3.C(hg8Var)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        zj7[] zj7VarArr;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        zj7[] zj7VarArr2 = mq8.o;
        long jE = 0;
        Long l = null;
        List list = null;
        boolean z = true;
        String str = null;
        String str2 = null;
        Double d = null;
        int i = 0;
        hr8 hr8Var = null;
        String strO = null;
        boolean z2 = false;
        String str3 = null;
        int iT = 0;
        int iT2 = 0;
        boolean z3 = false;
        boolean z4 = false;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    z = false;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 0:
                    zj7VarArr = zj7VarArr2;
                    jE = h13VarC.E(i9eVar, 0);
                    i |= 1;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 1:
                    zj7VarArr = zj7VarArr2;
                    hr8Var = (hr8) h13VarC.y(i9eVar, 1, fr8.a, hr8Var);
                    i |= 2;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 2:
                    strO = h13VarC.o(i9eVar, 2);
                    i |= 4;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 3:
                    z2 = h13VarC.z(i9eVar, 3);
                    i |= 8;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 4:
                    zj7VarArr = zj7VarArr2;
                    str3 = (String) h13VarC.y(i9eVar, 4, ocg.a, str3);
                    i |= 16;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 5:
                    zj7VarArr = zj7VarArr2;
                    str = (String) h13VarC.y(i9eVar, 5, ocg.a, str);
                    i |= 32;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 6:
                    zj7VarArr = zj7VarArr2;
                    d = (Double) h13VarC.y(i9eVar, 6, te4.a, d);
                    i |= 64;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 7:
                    iT = h13VarC.t(i9eVar, 7);
                    i |= 128;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 8:
                    iT2 = h13VarC.t(i9eVar, 8);
                    i |= 256;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 9:
                    z3 = h13VarC.z(i9eVar, 9);
                    i |= 512;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case 10:
                    zj7VarArr = zj7VarArr2;
                    str2 = (String) h13VarC.y(i9eVar, 10, ocg.a, str2);
                    i |= 1024;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 11:
                    zj7VarArr = zj7VarArr2;
                    list = (List) h13VarC.s(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
                    i |= 2048;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                case 12:
                    z4 = h13VarC.z(i9eVar, 12);
                    i |= 4096;
                    zj7VarArr2 = zj7VarArr2;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    zj7VarArr = zj7VarArr2;
                    l = (Long) h13VarC.y(i9eVar, 13, hg8.a, l);
                    i |= 8192;
                    zj7VarArr2 = zj7VarArr;
                    z = z;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        h13VarC.a(i9eVar);
        return new mq8(i, jE, hr8Var, strO, z2, str3, str, d, iT, iT2, z3, str2, list, z4, l);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        mq8 mq8Var = (mq8) obj;
        mq8Var.getClass();
        Long l = mq8Var.n;
        boolean z = mq8Var.m;
        List list = mq8Var.l;
        String str = mq8Var.k;
        boolean z2 = mq8Var.j;
        int i = mq8Var.i;
        int i2 = mq8Var.h;
        Double d = mq8Var.g;
        String str2 = mq8Var.f;
        String str3 = mq8Var.e;
        boolean z3 = mq8Var.d;
        String str4 = mq8Var.c;
        hr8 hr8Var = mq8Var.b;
        long j = mq8Var.a;
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        zj7[] zj7VarArr = mq8.o;
        if (i13VarC.f(i9eVar) || j != 0) {
            i13VarC.j(i9eVar, 0, j);
        }
        if (i13VarC.f(i9eVar) || hr8Var != null) {
            i13VarC.z(i9eVar, 1, fr8.a, hr8Var);
        }
        if (i13VarC.f(i9eVar) || !e77.i(str4, "")) {
            i13VarC.w(i9eVar, 2, str4);
        }
        if (i13VarC.f(i9eVar) || z3) {
            i13VarC.n(i9eVar, 3, z3);
        }
        if (i13VarC.f(i9eVar) || str3 != null) {
            i13VarC.z(i9eVar, 4, ocg.a, str3);
        }
        if (i13VarC.f(i9eVar) || str2 != null) {
            i13VarC.z(i9eVar, 5, ocg.a, str2);
        }
        if (i13VarC.f(i9eVar) || d != null) {
            i13VarC.z(i9eVar, 6, te4.a, d);
        }
        if (i13VarC.f(i9eVar) || i2 != 0) {
            i13VarC.v(7, i2, i9eVar);
        }
        if (i13VarC.f(i9eVar) || i != 0) {
            i13VarC.v(8, i, i9eVar);
        }
        if (i13VarC.f(i9eVar) || z2) {
            i13VarC.n(i9eVar, 9, z2);
        }
        if (i13VarC.f(i9eVar) || str != null) {
            i13VarC.z(i9eVar, 10, ocg.a, str);
        }
        if (i13VarC.f(i9eVar) || !e77.i(list, mp4.q)) {
            i13VarC.o(i9eVar, 11, (id7) zj7VarArr[11].getValue(), list);
        }
        if (i13VarC.f(i9eVar) || z != 0) {
            i13VarC.n(i9eVar, 12, z);
        }
        if (i13VarC.f(i9eVar) || l != null) {
            i13VarC.z(i9eVar, 13, hg8.a, l);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
