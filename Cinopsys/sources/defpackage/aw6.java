package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class aw6 implements vt5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ pw7 t;
    public final /* synthetic */ bw6 u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ aw6(bw6 bw6Var, pw7 pw7Var, gt5 gt5Var) {
        this.u = bw6Var;
        this.t = pw7Var;
        this.v = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        k3b k3bVar;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        String str;
        boolean z5;
        byte b = this.q;
        woi woiVar = woi.a;
        bw6 bw6Var = bw6.t;
        float f = 20.0f;
        gt5 gt5Var = this.v;
        bw6 bw6Var2 = this.u;
        pw7 pw7Var = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    qf2.d(0, 30, null, uu5Var, null, ual.d0(bw6Var2 == bw6Var ? R.string.edit_profile_change_cover : R.string.edit_profile_photo_title, uu5Var), null, false);
                    p7e.a(null, ul8.N(393684068, new aw6(pw7Var, bw6Var2, gt5Var), uu5Var), uu5Var, 48, 1);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ListIterator listIterator = pw7Var.listIterator(0);
                    while (true) {
                        ow7 ow7Var = (ow7) listIterator;
                        if (ow7Var.hasNext()) {
                            yv6 yv6Var = (yv6) ow7Var.next();
                            boolean zI = e77.i(yv6Var, xv6.a);
                            vv6 vv6Var = vv6.a;
                            if (zI) {
                                uu5Var2.i0(2090050952);
                                jw6 jw6VarB = rpe.g;
                                if (jw6VarB != null) {
                                    z5 = false;
                                } else {
                                    iw6 iw6Var = new iw6("Outlined.AddPhotoAlternate", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    h1g h1gVar = new h1g(-72057594037927936L);
                                    q6b q6bVarE = cg5.e(18.0f, f, 4.0f, f);
                                    q6bVarE.h(4.0f, 6.0f);
                                    q6bVarE.g(9.0f);
                                    q6bVarE.h(13.0f, 4.0f);
                                    q6bVarE.h(4.0f, 4.0f);
                                    q6bVarE.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                                    q6bVarE.o(14.0f);
                                    q6bVarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                    q6bVarE.g(14.0f);
                                    q6bVarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                                    q6bVarE.o(-9.0f);
                                    q6bVarE.g(-2.0f);
                                    q6bVarE.o(9.0f);
                                    q6bVarE.c();
                                    q6bVarE.j(10.21f, 16.83f);
                                    q6bVarE.i(-1.96f, -2.36f);
                                    q6bVarE.h(5.5f, 18.0f);
                                    q6bVarE.g(11.0f);
                                    q6bVarE.i(-3.54f, -4.71f);
                                    q6bVarE.c();
                                    q6bVarE.j(f, 4.0f);
                                    q6bVarE.h(f, 1.0f);
                                    q6bVarE.g(-2.0f);
                                    q6bVarE.o(3.0f);
                                    q6bVarE.g(-3.0f);
                                    q6bVarE.e(0.01f, 0.01f, 0.0f, 2.0f, 0.0f, 2.0f);
                                    q6bVarE.g(3.0f);
                                    q6bVarE.o(2.99f);
                                    q6bVarE.e(0.01f, 0.01f, 2.0f, 0.0f, 2.0f, 0.0f);
                                    q6bVarE.h(f, 6.0f);
                                    q6bVarE.g(3.0f);
                                    q6bVarE.h(23.0f, 4.0f);
                                    q6bVarE.g(-3.0f);
                                    q6bVarE.c();
                                    ArrayList arrayList = q6bVarE.a;
                                    z5 = false;
                                    iw6.a(iw6Var, arrayList, 0, h1gVar);
                                    jw6VarB = iw6Var.b();
                                    rpe.g = jw6VarB;
                                }
                                k3bVar = new k3b(jw6VarB, ual.d0(R.string.image_source_upload, uu5Var2));
                                uu5Var2.r(z5);
                            } else if (e77.i(yv6Var, sv6.a)) {
                                uu5Var2.i0(2090054363);
                                jw6 jw6VarB2 = gq4.d;
                                if (jw6VarB2 != null) {
                                    z4 = false;
                                } else {
                                    iw6 iw6Var2 = new iw6("Outlined.Face", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    h1g h1gVar2 = new h1g(-72057594037927936L);
                                    q6b q6bVarI = tb2.i(10.25f, 13.0f);
                                    q6bVarI.e(0.0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f);
                                    q6bVarI.l(7.75f, 13.69f, 7.75f, 13.0f);
                                    q6bVarI.m(0.56f, -1.25f, 1.25f, -1.25f);
                                    q6bVarI.m(1.25f, 0.56f, 1.25f, 1.25f);
                                    q6bVarI.c();
                                    q6bVarI.j(15.0f, 11.75f);
                                    q6bVarI.e(-0.69f, 0.0f, -1.25f, 0.56f, -1.25f, 1.25f);
                                    q6bVarI.m(0.56f, 1.25f, 1.25f, 1.25f);
                                    q6bVarI.m(1.25f, -0.56f, 1.25f, -1.25f);
                                    q6bVarI.m(-0.56f, -1.25f, -1.25f, -1.25f);
                                    q6bVarI.c();
                                    q6bVarI.j(22.0f, 12.0f);
                                    q6bVarI.e(0.0f, 5.52f, -4.48f, 10.0f, -10.0f, 10.0f);
                                    q6bVarI.l(2.0f, 17.52f, 2.0f, 12.0f);
                                    q6bVarI.l(6.48f, 2.0f, 12.0f, 2.0f);
                                    q6bVarI.m(10.0f, 4.48f, 10.0f, 10.0f);
                                    q6bVarI.c();
                                    q6bVarI.j(10.66f, 4.12f);
                                    q6bVarI.d(12.06f, 6.44f, 14.6f, 8.0f, 17.5f, 8.0f);
                                    q6bVarI.e(0.46f, 0.0f, 0.91f, -0.05f, 1.34f, -0.12f);
                                    q6bVarI.d(17.44f, 5.56f, 14.9f, 4.0f, 12.0f, 4.0f);
                                    q6bVarI.e(-0.46f, 0.0f, -0.91f, 0.05f, -1.34f, 0.12f);
                                    q6bVarI.c();
                                    q6bVarI.j(4.42f, 9.47f);
                                    q6bVarI.e(1.71f, -0.97f, 3.03f, -2.55f, 3.66f, -4.44f);
                                    q6bVarI.d(6.37f, 6.0f, 5.05f, 7.58f, 4.42f, 9.47f);
                                    q6bVarI.c();
                                    q6bVarI.j(20.0f, 12.0f);
                                    q6bVarI.e(0.0f, -0.78f, -0.12f, -1.53f, -0.33f, -2.24f);
                                    q6bVarI.e(-0.7f, 0.15f, -1.42f, 0.24f, -2.17f, 0.24f);
                                    q6bVarI.e(-3.13f, 0.0f, -5.92f, -1.44f, -7.76f, -3.69f);
                                    q6bVarI.d(8.69f, 8.87f, 6.6f, 10.88f, 4.0f, 11.86f);
                                    q6bVarI.e(0.01f, 0.04f, 0.0f, 0.09f, 0.0f, 0.14f);
                                    q6bVarI.e(0.0f, 4.41f, 3.59f, 8.0f, 8.0f, 8.0f);
                                    q6bVarI.m(8.0f, -3.59f, 8.0f, -8.0f);
                                    q6bVarI.c();
                                    z4 = false;
                                    iw6.a(iw6Var2, q6bVarI.a, 0, h1gVar2);
                                    jw6VarB2 = iw6Var2.b();
                                    gq4.d = jw6VarB2;
                                }
                                k3bVar = new k3b(jw6VarB2, ual.d0(R.string.image_source_avatar, uu5Var2));
                                uu5Var2.r(z4);
                            } else if (e77.i(yv6Var, tv6.a)) {
                                uu5Var2.i0(2090057271);
                                jw6 jw6VarB3 = dq4.f;
                                if (jw6VarB3 != null) {
                                    z3 = false;
                                } else {
                                    iw6 iw6Var3 = new iw6("Outlined.Gif", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    h1g h1gVar3 = new h1g(-72057594037927936L);
                                    q6b q6bVar = new q6b();
                                    q6bVar.j(11.5f, 9.0f);
                                    q6bVar.h(13.0f, 9.0f);
                                    q6bVar.o(6.0f);
                                    q6bVar.g(-1.5f);
                                    q6bVar.h(11.5f, 9.0f);
                                    q6bVar.c();
                                    q6bVar.j(9.0f, 9.0f);
                                    q6bVar.h(6.0f, 9.0f);
                                    q6bVar.e(-0.6f, 0.0f, -1.0f, 0.5f, -1.0f, 1.0f);
                                    q6bVar.o(4.0f);
                                    q6bVar.e(0.0f, 0.5f, 0.4f, 1.0f, 1.0f, 1.0f);
                                    q6bVar.g(3.0f);
                                    q6bVar.e(0.6f, 0.0f, 1.0f, -0.5f, 1.0f, -1.0f);
                                    q6bVar.o(-2.0f);
                                    q6bVar.h(8.5f, 12.0f);
                                    q6bVar.o(1.5f);
                                    q6bVar.g(-2.0f);
                                    q6bVar.o(-3.0f);
                                    q6bVar.h(10.0f, 10.5f);
                                    q6bVar.h(10.0f, 10.0f);
                                    q6bVar.e(0.0f, -0.5f, -0.4f, -1.0f, -1.0f, -1.0f);
                                    lra.y(q6bVar, 19.0f, 10.5f, 19.0f, 9.0f);
                                    q6bVar.g(-4.5f);
                                    q6bVar.o(6.0f);
                                    q6bVar.h(16.0f, 15.0f);
                                    q6bVar.o(-2.0f);
                                    q6bVar.g(2.0f);
                                    q6bVar.o(-1.5f);
                                    q6bVar.g(-2.0f);
                                    q6bVar.o(-1.0f);
                                    q6bVar.g(3.0f);
                                    q6bVar.c();
                                    ArrayList arrayList2 = q6bVar.a;
                                    z3 = false;
                                    iw6.a(iw6Var3, arrayList2, 0, h1gVar3);
                                    jw6VarB3 = iw6Var3.b();
                                    dq4.f = jw6VarB3;
                                }
                                k3bVar = new k3b(jw6VarB3, ual.d0(R.string.image_source_gif, uu5Var2));
                                uu5Var2.r(z3);
                            } else if (e77.i(yv6Var, qv6.a)) {
                                uu5Var2.i0(2090060155);
                                jw6 jw6VarB4 = ry1.d;
                                if (jw6VarB4 != null) {
                                    z2 = false;
                                } else {
                                    iw6 iw6Var4 = new iw6("Outlined.Crop", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    h1g h1gVar4 = new h1g(-72057594037927936L);
                                    q6b q6bVar2 = new q6b();
                                    q6bVar2.j(17.0f, 15.0f);
                                    q6bVar2.g(2.0f);
                                    q6bVar2.n(7.0f);
                                    q6bVar2.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                                    q6bVar2.f(9.0f);
                                    q6bVar2.o(2.0f);
                                    q6bVar2.g(8.0f);
                                    q6bVar2.o(8.0f);
                                    q6bVar2.c();
                                    q6bVar2.j(7.0f, 17.0f);
                                    q6bVar2.n(1.0f);
                                    q6bVar2.f(5.0f);
                                    q6bVar2.o(4.0f);
                                    q6bVar2.f(1.0f);
                                    q6bVar2.o(2.0f);
                                    q6bVar2.g(4.0f);
                                    q6bVar2.o(10.0f);
                                    q6bVar2.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                    q6bVar2.g(10.0f);
                                    q6bVar2.o(4.0f);
                                    q6bVar2.g(2.0f);
                                    q6bVar2.o(-4.0f);
                                    q6bVar2.g(4.0f);
                                    q6bVar2.o(-2.0f);
                                    q6bVar2.f(7.0f);
                                    q6bVar2.c();
                                    ArrayList arrayList3 = q6bVar2.a;
                                    z2 = false;
                                    iw6.a(iw6Var4, arrayList3, 0, h1gVar4);
                                    jw6VarB4 = iw6Var4.b();
                                    ry1.d = jw6VarB4;
                                }
                                k3bVar = new k3b(jw6VarB4, ual.d0(R.string.image_source_adjust, uu5Var2));
                                uu5Var2.r(z2);
                            } else if (e77.i(yv6Var, uv6.a)) {
                                uu5Var2.i0(2090063208);
                                jw6 jw6VarB5 = n7b.b;
                                if (jw6VarB5 != null) {
                                    z = false;
                                } else {
                                    iw6 iw6Var5 = new iw6("Outlined.PhotoLibrary", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    h1g h1gVar5 = new h1g(-72057594037927936L);
                                    q6b q6bVar3 = new q6b();
                                    q6bVar3.j(20.0f, 4.0f);
                                    q6bVar3.o(12.0f);
                                    q6bVar3.h(8.0f, 16.0f);
                                    q6bVar3.h(8.0f, 4.0f);
                                    q6bVar3.g(12.0f);
                                    q6bVar3.k(0.0f, -2.0f);
                                    q6bVar3.h(8.0f, 2.0f);
                                    q6bVar3.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                                    q6bVar3.o(12.0f);
                                    q6bVar3.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                    q6bVar3.g(12.0f);
                                    q6bVar3.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                                    q6bVar3.h(22.0f, 4.0f);
                                    q6bVar3.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                                    q6bVar3.c();
                                    q6bVar3.j(11.5f, 11.67f);
                                    q6bVar3.i(1.69f, 2.26f);
                                    q6bVar3.i(2.48f, -3.1f);
                                    cg5.x(q6bVar3, 19.0f, 15.0f, 9.0f, 15.0f);
                                    q6bVar3.j(2.0f, 6.0f);
                                    q6bVar3.o(14.0f);
                                    q6bVar3.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                    q6bVar3.g(14.0f);
                                    q6bVar3.o(-2.0f);
                                    q6bVar3.h(4.0f, 20.0f);
                                    cg5.x(q6bVar3, 4.0f, 6.0f, 2.0f, 6.0f);
                                    z = false;
                                    iw6.a(iw6Var5, q6bVar3.a, 0, h1gVar5);
                                    jw6VarB5 = iw6Var5.b();
                                    n7b.b = jw6VarB5;
                                }
                                k3bVar = new k3b(jw6VarB5, ual.d0(R.string.profile_backdrop_library, uu5Var2));
                                uu5Var2.r(z);
                            } else if (yv6Var instanceof rv6) {
                                uu5Var2.i0(2090066821);
                                k3bVar = new k3b(o7g.d0(), ual.d0(R.string.image_source_automatic, uu5Var2));
                                uu5Var2.r(false);
                            } else if (yv6Var instanceof wv6) {
                                uu5Var2.i0(2090070448);
                                k3bVar = new k3b(ez1.v(), ual.e0(R.string.image_source_service_cover, new Object[]{((wv6) yv6Var).a}, uu5Var2));
                                uu5Var2.r(false);
                            } else {
                                if (!e77.i(yv6Var, vv6Var)) {
                                    throw q8k.g(2090050574, uu5Var2, false);
                                }
                                uu5Var2.i0(2090076736);
                                jw6 jw6VarB6 = ry1.f;
                                if (jw6VarB6 == null) {
                                    iw6 iw6Var6 = new iw6("Outlined.DeleteOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                                    h1g h1gVar6 = new h1g(-72057594037927936L);
                                    q6b q6bVarI2 = tb2.i(6.0f, 19.0f);
                                    q6bVarI2.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                                    q6bVarI2.g(8.0f);
                                    q6bVarI2.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                                    q6bVarI2.h(18.0f, 7.0f);
                                    ee6.o(q6bVarI2, 6.0f, 7.0f, 12.0f);
                                    cg5.B(q6bVarI2, 8.0f, 9.0f, 8.0f, 10.0f);
                                    cg5.x(q6bVarI2, 8.0f, 19.0f, 8.0f, 9.0f);
                                    q6bVarI2.j(15.5f, 4.0f);
                                    q6bVarI2.i(-1.0f, -1.0f);
                                    q6bVarI2.g(-5.0f);
                                    q6bVarI2.i(-1.0f, 1.0f);
                                    q6bVarI2.h(5.0f, 4.0f);
                                    q6bVarI2.o(2.0f);
                                    q6bVarI2.g(14.0f);
                                    q6bVarI2.h(19.0f, 4.0f);
                                    q6bVarI2.g(-3.5f);
                                    q6bVarI2.c();
                                    iw6.a(iw6Var6, q6bVarI2.a, 0, h1gVar6);
                                    jw6VarB6 = iw6Var6.b();
                                    ry1.f = jw6VarB6;
                                }
                                k3bVar = new k3b(jw6VarB6, ual.d0(bw6Var2 == bw6Var ? R.string.remove : R.string.edit_profile_remove_photo, uu5Var2));
                                uu5Var2.r(false);
                            }
                            jw6 jw6Var = (jw6) k3bVar.q;
                            String str2 = (String) k3bVar.t;
                            boolean zI2 = e77.i(yv6Var, vv6Var);
                            rv6 rv6Var = yv6Var instanceof rv6 ? (rv6) yv6Var : null;
                            qub qubVar = rv6Var != null ? rv6Var.a : null;
                            if (qubVar == null) {
                                uu5Var2.i0(-1612923851);
                                uu5Var2.r(false);
                                str = null;
                            } else {
                                uu5Var2.i0(1749085516);
                                String strQ = hoe.Q(qubVar, uu5Var2);
                                uu5Var2.r(false);
                                str = strQ;
                            }
                            boolean zG = uu5Var2.g(gt5Var) | uu5Var2.i(yv6Var);
                            Object objT = uu5Var2.T();
                            if (zG || objT == a13.a) {
                                objT = new ik5(gt5Var, yv6Var, (byte) 11);
                                uu5Var2.t0(objT);
                            }
                            cs4.v(0, (et5) objT, uu5Var2, jw6Var, str2, str, zI2);
                            f = 20.0f;
                        }
                    }
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ aw6(pw7 pw7Var, bw6 bw6Var, gt5 gt5Var) {
        this.t = pw7Var;
        this.u = bw6Var;
        this.v = gt5Var;
    }
}
