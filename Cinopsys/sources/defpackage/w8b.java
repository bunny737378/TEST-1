package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w8b implements sv5 {
    public static final w8b a;
    private static final i9e descriptor;

    static {
        w8b w8bVar = new w8b();
        a = w8bVar;
        zlb zlbVar = new zlb("com.revenuecat.purchases.paywalls.PaywallData.Configuration.Colors", w8bVar, 15);
        zlbVar.l("background", false);
        zlbVar.l("text_1", false);
        zlbVar.l("text_2", true);
        zlbVar.l("text_3", true);
        zlbVar.l("call_to_action_background", false);
        zlbVar.l("call_to_action_foreground", false);
        zlbVar.l("call_to_action_secondary_background", true);
        zlbVar.l("accent_1", true);
        zlbVar.l("accent_2", true);
        zlbVar.l("accent_3", true);
        zlbVar.l("close_button", true);
        zlbVar.l("tier_control_background", true);
        zlbVar.l("tier_control_foreground", true);
        zlbVar.l("tier_control_selected_background", true);
        zlbVar.l("tier_control_selected_foreground", true);
        descriptor = zlbVar;
    }

    @Override // defpackage.sv5
    public final id7[] a() {
        return dtk.B;
    }

    @Override // defpackage.sv5
    public final id7[] b() {
        d8b d8bVar = d8b.a;
        return new id7[]{d8bVar, d8bVar, rn3.C(d8bVar), rn3.C(d8bVar), d8bVar, d8bVar, rn3.C(d8bVar), rn3.C(d8bVar), rn3.C(d8bVar), rn3.C(d8bVar), rn3.C(d8bVar), rn3.C(d8bVar), rn3.C(d8bVar), rn3.C(d8bVar), rn3.C(d8bVar)};
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        e8b e8bVar;
        e8b e8bVar2;
        i9e i9eVar = descriptor;
        h13 h13VarC = jv3Var.c(i9eVar);
        e8b e8bVar3 = null;
        e8b e8bVar4 = null;
        e8b e8bVar5 = null;
        e8b e8bVar6 = null;
        e8b e8bVar7 = null;
        int i = 0;
        e8b e8bVar8 = null;
        e8b e8bVar9 = null;
        e8b e8bVar10 = null;
        e8b e8bVar11 = null;
        e8b e8bVar12 = null;
        e8b e8bVar13 = null;
        e8b e8bVar14 = null;
        e8b e8bVar15 = null;
        boolean z = true;
        e8b e8bVar16 = null;
        e8b e8bVar17 = null;
        while (z) {
            int iK = h13VarC.k(i9eVar);
            switch (iK) {
                case -1:
                    e8bVar = e8bVar16;
                    z = false;
                    e8bVar4 = e8bVar4;
                    e8bVar11 = e8bVar11;
                    e8bVar16 = e8bVar;
                    e8bVar3 = e8bVar3;
                    break;
                case 0:
                    e8bVar = (e8b) h13VarC.s(i9eVar, 0, d8b.a, e8bVar16);
                    i |= 1;
                    e8bVar4 = e8bVar4;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    e8bVar16 = e8bVar;
                    e8bVar3 = e8bVar3;
                    break;
                case 1:
                    e8bVar2 = e8bVar11;
                    e8bVar17 = (e8b) h13VarC.s(i9eVar, 1, d8b.a, e8bVar17);
                    i |= 2;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar2;
                    e8bVar3 = e8bVar3;
                    break;
                case 2:
                    e8bVar2 = e8bVar11;
                    e8bVar10 = (e8b) h13VarC.y(i9eVar, 2, d8b.a, e8bVar10);
                    i |= 4;
                    e8bVar11 = e8bVar2;
                    e8bVar3 = e8bVar3;
                    break;
                case 3:
                    e8bVar3 = e8bVar3;
                    e8bVar11 = (e8b) h13VarC.y(i9eVar, 3, d8b.a, e8bVar11);
                    i |= 8;
                    e8bVar10 = e8bVar10;
                    e8bVar3 = e8bVar3;
                    break;
                case 4:
                    e8bVar12 = (e8b) h13VarC.s(i9eVar, 4, d8b.a, e8bVar12);
                    i |= 16;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    break;
                case 5:
                    e8bVar13 = (e8b) h13VarC.s(i9eVar, 5, d8b.a, e8bVar13);
                    i |= 32;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    break;
                case 6:
                    e8bVar14 = (e8b) h13VarC.y(i9eVar, 6, d8b.a, e8bVar14);
                    i |= 64;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    break;
                case 7:
                    e8bVar15 = (e8b) h13VarC.y(i9eVar, 7, d8b.a, e8bVar15);
                    i |= 128;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    break;
                case 8:
                    e8bVar7 = (e8b) h13VarC.y(i9eVar, 8, d8b.a, e8bVar7);
                    i |= 256;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    break;
                case 9:
                    e8bVar5 = (e8b) h13VarC.y(i9eVar, 9, d8b.a, e8bVar5);
                    i |= 512;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    break;
                case 10:
                    e8bVar4 = (e8b) h13VarC.y(i9eVar, 10, d8b.a, e8bVar4);
                    i |= 1024;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    break;
                case 11:
                    e8bVar3 = (e8b) h13VarC.y(i9eVar, 11, d8b.a, e8bVar3);
                    i |= 2048;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    break;
                case 12:
                    e8bVar6 = (e8b) h13VarC.y(i9eVar, 12, d8b.a, e8bVar6);
                    i |= 4096;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    e8bVar8 = (e8b) h13VarC.y(i9eVar, 13, d8b.a, e8bVar8);
                    i |= 8192;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    break;
                case 14:
                    e8bVar9 = (e8b) h13VarC.y(i9eVar, 14, d8b.a, e8bVar9);
                    i |= 16384;
                    e8bVar10 = e8bVar10;
                    e8bVar11 = e8bVar11;
                    break;
                default:
                    qp3.d(iK);
                    return null;
            }
        }
        e8b e8bVar18 = e8bVar3;
        e8b e8bVar19 = e8bVar11;
        h13VarC.a(i9eVar);
        return new y8b(i, e8bVar16, e8bVar17, e8bVar10, e8bVar19, e8bVar12, e8bVar13, e8bVar14, e8bVar15, e8bVar7, e8bVar5, e8bVar4, e8bVar18, e8bVar6, e8bVar8, e8bVar9);
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        y8b y8bVar = (y8b) obj;
        y8bVar.getClass();
        i9e i9eVar = descriptor;
        i13 i13VarC = yp4Var.c(i9eVar);
        d8b d8bVar = d8b.a;
        e8b e8bVar = y8bVar.a;
        e8b e8bVar2 = y8bVar.o;
        e8b e8bVar3 = y8bVar.n;
        e8b e8bVar4 = y8bVar.m;
        e8b e8bVar5 = y8bVar.l;
        e8b e8bVar6 = y8bVar.k;
        e8b e8bVar7 = y8bVar.j;
        e8b e8bVar8 = y8bVar.i;
        e8b e8bVar9 = y8bVar.h;
        e8b e8bVar10 = y8bVar.g;
        e8b e8bVar11 = y8bVar.d;
        e8b e8bVar12 = y8bVar.c;
        i13VarC.o(i9eVar, 0, d8bVar, e8bVar);
        i13VarC.o(i9eVar, 1, d8bVar, y8bVar.b);
        if (i13VarC.f(i9eVar) || e8bVar12 != null) {
            i13VarC.z(i9eVar, 2, d8bVar, e8bVar12);
        }
        if (i13VarC.f(i9eVar) || e8bVar11 != null) {
            i13VarC.z(i9eVar, 3, d8bVar, e8bVar11);
        }
        i13VarC.o(i9eVar, 4, d8bVar, y8bVar.e);
        i13VarC.o(i9eVar, 5, d8bVar, y8bVar.f);
        if (i13VarC.f(i9eVar) || e8bVar10 != null) {
            i13VarC.z(i9eVar, 6, d8bVar, e8bVar10);
        }
        if (i13VarC.f(i9eVar) || e8bVar9 != null) {
            i13VarC.z(i9eVar, 7, d8bVar, e8bVar9);
        }
        if (i13VarC.f(i9eVar) || e8bVar8 != null) {
            i13VarC.z(i9eVar, 8, d8bVar, e8bVar8);
        }
        if (i13VarC.f(i9eVar) || e8bVar7 != null) {
            i13VarC.z(i9eVar, 9, d8bVar, e8bVar7);
        }
        if (i13VarC.f(i9eVar) || e8bVar6 != null) {
            i13VarC.z(i9eVar, 10, d8bVar, e8bVar6);
        }
        if (i13VarC.f(i9eVar) || e8bVar5 != null) {
            i13VarC.z(i9eVar, 11, d8bVar, e8bVar5);
        }
        if (i13VarC.f(i9eVar) || e8bVar4 != null) {
            i13VarC.z(i9eVar, 12, d8bVar, e8bVar4);
        }
        if (i13VarC.f(i9eVar) || e8bVar3 != null) {
            i13VarC.z(i9eVar, 13, d8bVar, e8bVar3);
        }
        if (i13VarC.f(i9eVar) || e8bVar2 != null) {
            i13VarC.z(i9eVar, 14, d8bVar, e8bVar2);
        }
        i13VarC.a(i9eVar);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return descriptor;
    }
}
